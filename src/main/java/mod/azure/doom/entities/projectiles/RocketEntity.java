package mod.azure.doom.entities.projectiles;

import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.entities.tierboss.IconofsinEntity;
import mod.azure.doom.helper.CommonUtils;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AreaEffectCloud;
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

public class RocketEntity extends AbstractArrow implements GeoEntity {
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    private LivingEntity shooter;
    private float projectiledamage;
    private int idleTicks = 0;

    public RocketEntity(EntityType<? extends RocketEntity> entityType, Level world) {
        super(entityType, world);
        this.pickup = Pickup.DISALLOWED;
    }

    public RocketEntity(Level world, LivingEntity owner, float damage) {
        super(DoomMobs.ROCKET.get(), world);
        // start at the shooter like vanilla projectiles; otherwise the spawn packet places it at 0,0,0
        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        shooter = owner;
        projectiledamage = damage;
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, event -> PlayState.CONTINUE));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void addAdditionalSaveData(ValueOutput compound) {
        compound.putShort("life", (short)this.tickCount);
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        this.tickCount = compound.getShortOr("life", (short) 0);
    }

    @Override
    protected void doPostHurtEffects(@NotNull LivingEntity living) {
        super.doPostHurtEffects(living);
        if (!(living instanceof Player) && !(living instanceof IconofsinEntity)) {
            living.setDeltaMovement(0, 0, 0);
            living.setInvulnerableTime(0);
        }
    }

    @Override
    protected void tickDespawn() {
        if (tickCount >= 40) remove(RemovalReason.KILLED);
    }

    @Override
    public void shoot(double x, double y, double z, float velocity, float inaccuracy) {
        super.shoot(x, y, z, velocity, inaccuracy);
    }

    @Override
    public void tick() {
        final var idleOpt = 100;
        if (getDeltaMovement().lengthSqr() < 0.01) idleTicks++;
        else idleTicks = 0;
        if (idleOpt <= 0 || idleTicks < idleOpt) super.tick();
        if (this.tickCount >= 80) remove(RemovalReason.DISCARDED);
        final var isInsideWaterBlock = level().isWaterAt(blockPosition());
        CommonUtils.spawnLightSource(this, isInsideWaterBlock);
        if (level().isClientSide())
            level().addParticle(ParticleTypes.SMOKE, true, false, this.getX() + random.nextDouble() * getBbWidth() * 0.5D,
                    this.getY(0.5), this.getZ() + random.nextDouble() * getBbWidth() * 0.5D, 0, 0, 0);
    }

    @Override
    public boolean isNoGravity() {
        return !isInWater();
    }

    @Override
    public void setSoundEvent(@NotNull SoundEvent soundIn) {
        this.getDefaultHitGroundSoundEvent();
    }

    @Override
    protected @NotNull SoundEvent getDefaultHitGroundSoundEvent() {
        return DoomSounds.ROCKET_HIT.get();
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        final var areaeffectcloudentity = new AreaEffectCloud(level(), this.getX(), this.getY(), this.getZ());
        areaeffectcloudentity.setCustomParticle(ParticleTypes.LAVA);
        areaeffectcloudentity.setRadius(6);
        areaeffectcloudentity.setDuration(1);
        areaeffectcloudentity.setPos(this.getX(), this.getY(), this.getZ());
        level().addFreshEntity(areaeffectcloudentity);
        level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE,
                SoundSource.PLAYERS, 1.0F, 1.5F);
        super.remove(reason);
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (!level().isClientSide()) {
            doDamage();
            remove(RemovalReason.DISCARDED);
        }
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        if (!level().isClientSide()) {
            doDamage();
            remove(RemovalReason.DISCARDED);
        }
    }

    @Override
    public @NotNull ItemStack getPickupItem() {
        return Items.AIR.getDefaultInstance();
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return Items.AIR.getDefaultInstance();
    }

    public void doDamage() {
        level().getEntities(this, new AABB(blockPosition().above()).inflate(4)).forEach(e -> {
            if (e instanceof LivingEntity) {
                e.hurtOrSimulate(damageSources().playerAttack((Player) shooter), projectiledamage);
                if (this.isOnFire())
                    e.setRemainingFireTicks(50);
            }
            level().explode(this, this.getX(), this.getY(0.0625D), this.getZ(), 0.0F, Level.ExplosionInteraction.NONE);
        });

    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

}