package mod.azure.doom.entities.projectiles;

import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.RawAnimation;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.CacodemonEntity;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;

public class GrenadeEntity extends AbstractArrow implements GeoEntity {

    private static final EntityDataAccessor<Boolean> SPINNING = SynchedEntityData.defineId(GrenadeEntity.class,
            EntityDataSerializers.BOOLEAN);
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    protected String type;
    private LivingEntity shooter;

    public GrenadeEntity(EntityType<? extends GrenadeEntity> entityType, Level world) {
        super(entityType, world);
        pickup = Pickup.DISALLOWED;
    }

    public GrenadeEntity(Level world, LivingEntity owner) {
        super(DoomMobs.GRENADE.get(), world);
        // start at the shooter like vanilla projectiles; otherwise the spawn packet places it at 0,0,0
        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        shooter = owner;
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, event -> {
            if (inGroundTime == 0) return event.setAndContinue(RawAnimation.begin().thenLoop("spin"));
            return PlayState.STOP;
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SPINNING, false);
    }

    public boolean isSpinning() {
        return entityData.get(SPINNING);
    }

    public void setSpinning(boolean spin) {
        entityData.set(SPINNING, spin);
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        final var areaeffectcloudentity = new AreaEffectCloud(level(), this.getX(), this.getY(), this.getZ());
        areaeffectcloudentity.setCustomParticle(ParticleTypes.FLAME);
        areaeffectcloudentity.setRadius(6);
        areaeffectcloudentity.setDuration(1);
        areaeffectcloudentity.setPos(this.getX(), this.getY(), this.getZ());
        level().addFreshEntity(areaeffectcloudentity);
        explode();
        level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE,
                SoundSource.PLAYERS, 1.0F, 1.5F);
        super.remove(reason);
    }

    @Override
    protected void tickDespawn() {
        if (tickCount >= 40) this.remove(RemovalReason.DISCARDED);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput compound) {
        compound.putShort("life", (short)this.tickCount);
        compound.putBoolean("State", isSpinning());
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        this.tickCount = compound.getShortOr("life", (short) 0);
        setSpinning(compound.getBooleanOr("State", false));
    }

    @Override
    public void tick() {
        super.tick();
        if (getDeltaMovement().x == 0) setSpinning(false);
        if (!onGround()) setSpinning(true);
        if (tickCount >= 46 && !this.level().isClientSide()) this.remove(RemovalReason.DISCARDED);
    }

    @Override
    public void setSoundEvent(@NotNull SoundEvent soundIn) {
        this.getDefaultHitGroundSoundEvent();
    }

    @Override
    protected @NotNull SoundEvent getDefaultHitGroundSoundEvent() {
        return DoomSounds.BEEP.get();
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (!level().isClientSide() && tickCount >= 46) remove(RemovalReason.DISCARDED);
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        final var entity = entityHitResult.getEntity();
        if (!level().isClientSide()) {
            if (entity instanceof CacodemonEntity) {
                entity.hurtOrSimulate(damageSources().playerAttack((Player) shooter), ((LivingEntity) entity).getMaxHealth());
                remove(RemovalReason.DISCARDED);
            } else {
                super.onHitEntity(entityHitResult);
                explode();
                remove(RemovalReason.DISCARDED);
            }
        }
    }

    protected void explode() {
        level().getEntities(this, new AABB(blockPosition().above()).inflate(8)).forEach(this::doDamage);
    }

    private void doDamage(Entity target) {
        if (target instanceof LivingEntity) {
            target.setInvulnerableTime(0);
            if (this.isOnFire())
                target.setRemainingFireTicks(50);
            target.hurtOrSimulate(damageSources().indirectMagic(this, shooter != null ? shooter : target), MCDoom.config.grenade_damage);
            target.setDeltaMovement(target.getDeltaMovement().add(1.0, 0.6, 1.0));
        }
    }

    @Override
    public @NotNull ItemStack getPickupItem() {
        return new ItemStack(Items.AIR);
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return Items.AIR.getDefaultInstance();
    }

}