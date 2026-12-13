package mod.azure.doom.entities.projectiles.entity;

import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.platform.Services;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;

public class EnergyCellMobEntity extends AbstractHurtingProjectile implements GeoEntity {

    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    private float directHitDamage = 3F;
    private LivingEntity shooter;

    public EnergyCellMobEntity(EntityType<? extends EnergyCellMobEntity> type, Level level) {
        super(type, level);
    }

    public EnergyCellMobEntity(Level worldIn, LivingEntity shooter, double accelX, double accelY, double accelZ, float directHitDamage) {
        super(DoomMobs.ENGERYCELLMOB.get(), accelX, accelY, accelZ, worldIn);
        this.shooter = shooter;
        moveDist = 3.0F;
        this.directHitDamage = directHitDamage;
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
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    public boolean isNoGravity() {
        return !isInWater();
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        super.onHitBlock(result);
        if (!level().isClientSide()) {
            explode();
            remove(RemovalReason.DISCARDED);
        }
        this.playSound(DoomSounds.PLASMA_HIT.get(), 1.0F, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        if (!level().isClientSide()) {
            final var entity = entityHitResult.getEntity();
            final var entity2 = getOwner();
            if (entity instanceof LivingEntity livingEntity && (!(entity instanceof DemonEntity))) {
                livingEntity.hurtOrSimulate(damageSources().mobProjectile(this, livingEntity), directHitDamage);
            }
            if (entity2 instanceof LivingEntity) {
                remove(RemovalReason.DISCARDED);
            }
        }
        this.playSound(DoomSounds.PLASMA_HIT.get(), 1.0F, 1.2F / (random.nextFloat() * 0.2F + 0.9F));
    }

    protected void explode() {
        level().getEntities(this, new AABB(blockPosition().above()).inflate(8)).forEach(this::doDamage);
    }

    private void doDamage(Entity target) {
        if (target instanceof LivingEntity) {
            target.setInvulnerableTime(0);
            target.hurtOrSimulate(damageSources().indirectMagic(this, target), directHitDamage);
        }
    }

    public LivingEntity getShooter() {
        return shooter;
    }

    public void setShooter(LivingEntity shooter) {
        this.shooter = shooter;
    }

    @Override
    public void tick() {
        super.tick();
        if (tickCount >= 80) remove(RemovalReason.DISCARDED);
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }
}