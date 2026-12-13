package mod.azure.doom.entities.projectiles;

import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.IconofsinEntity;
import mod.azure.doom.entities.tierfodder.PossessedSoldierEntity;
import mod.azure.doom.helper.CommonUtils;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomParticles;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import org.jetbrains.annotations.NotNull;

public class BulletEntity extends AbstractArrow {
    private int idleTicks = 0;
    private int attachTimer = 0;
    private float projectiledamage;

    public static final EntityDataAccessor<Integer> PARTICLE = SynchedEntityData.defineId(BulletEntity.class,
            EntityDataSerializers.INT);

    public BulletEntity(EntityType<? extends BulletEntity> entityType, Level world) {
        super(entityType, world);
        this.pickup = Pickup.DISALLOWED;
    }

    public BulletEntity(Level world, LivingEntity owner, float damage) {
        super(DoomMobs.BULLETS.get(), world);
        // start at the shooter like vanilla projectiles; otherwise the spawn packet places it at 0,0,0
        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        this.pickup = Pickup.DISALLOWED;
        this.setOwner(owner);
        this.projectiledamage = damage;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PARTICLE, 0);
    }

    public Integer useParticle() {
        return this.entityData.get(PARTICLE);
    }

    public void setParticle(Integer spin) {
        this.entityData.set(PARTICLE, spin);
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
    protected boolean tryPickup(@NotNull Player player) {
        return false;
    }

    @Override
    public void tick() {
        if (this.useParticle() >= 3) {
            final var idleOpt = 100;
            if (getDeltaMovement().lengthSqr() < 0.01) idleTicks++;
            else idleTicks = 0;
            if (idleOpt <= 0 || idleTicks < idleOpt) super.tick();
        } else {
            super.tick();
        }
        if (this.useParticle() >= 3 && this.useParticle() != 7)
            CommonUtils.spawnLightSource(this, this.level().isWaterAt(this.blockPosition()));
        if (this.tickCount >= 80) this.remove(RemovalReason.DISCARDED);
        if (this.inGroundTime > 1 && this.useParticle() != 7) {
            if (this.level() instanceof ServerLevel killLevel) this.kill(killLevel);
        }
        this.pickup = Pickup.DISALLOWED;
        CommonUtils.setOnFire(this);
        if (this.level().isClientSide()) {
            var x = this.getX() + (this.random.nextDouble()) * this.getBbWidth() * 0.5D;
            var z = this.getZ() + (this.random.nextDouble()) * this.getBbWidth() * 0.5D;
            if (this.useParticle() == 1) {
                this.level().addParticle(DoomParticles.PISTOL.get(), true, false, x, this.getY(1), z, 0, 0, 0);
            }
            if (this.useParticle() == 2) {
                this.level().addParticle(ParticleTypes.SMOKE, true, false, x, this.getY(1), z, 0, 0, 0);
            }
            if (this.useParticle() == 3 || this.useParticle() == 7 || this.useParticle() == 8) {
                this.level().addParticle(ParticleTypes.ANGRY_VILLAGER, true, false, x, this.getY(1), z, 0, 0, 0);
            }
            if (this.useParticle() == 4) {
                this.level().addParticle(ColorParticleOption.create(ParticleTypes.FLASH, -1), true, false, x, this.getY(1), z, 0, 0, 0);
            }
            if (this.useParticle() == 5) {
                level().addParticle(DoomParticles.UNMAYKR.get(), true, false, x, this.getY(1), z, 0, 0, 0);
            }
            if (this.useParticle() == 6) {
                this.level().addParticle(DoomParticles.PLASMA.get(), true, false, x, this.getY(1), z, 0, 0, 0);
            }
        }
        if (!this.level().isClientSide()) this.attachTimer++;
        if (!this.isPassenger() && this.attachTimer >= 20 && this.useParticle() == 7) {
            this.explode(10f);
            this.remove(RemovalReason.DISCARDED);
        }
        if (this.isPassenger() && this.attachTimer >= 20 && this.useParticle() == 7) {
            this.explode(10f);
            this.remove(RemovalReason.DISCARDED);
        }
        if (this.attachTimer >= 20 && this.useParticle() != 7) this.remove(RemovalReason.DISCARDED);
        if (this.isPassenger()) this.setDeltaMovement(0, 0, 0);
        if (this.useParticle() == 8) {
            var livingEntities = level().getEntitiesOfClass(Monster.class,
                    new AABB(this.getX() - 6.0, this.getY() - 6.0, this.getZ() - 6.0, this.getX() + 6.0,
                            this.getY() + 6.0, this.getZ() + 6.0), entity1 -> entity1 != this.getOwner());
            if (!livingEntities.isEmpty()) {
                var first = livingEntities.get(0);
                var entityPos = new Vec3(first.getX(), first.getY() + first.getEyeHeight(), first.getZ());
                var newPath = entityPos.subtract(this.getX(), this.getY() + this.getEyeHeight(),
                        this.getZ()).normalize().add(
                        this.getDeltaMovement().normalize().multiply(4.0, 4.0, 4.0)).normalize();
                var speed = this.getDeltaMovement().length();
                this.setDeltaMovement(newPath.multiply(speed, speed, speed));
            }
        }
    }

    @Override
    public @NotNull ItemStack getPickupItem() {
        return new ItemStack(Items.AIR);
    }

    @Override
    public boolean isNoGravity() {
        return !this.isInWater();
    }

    @Override
    public void setSoundEvent(@NotNull SoundEvent soundIn) {
        this.getDefaultHitGroundSoundEvent();
    }

    @Override
    protected @NotNull SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.ARMOR_EQUIP_IRON.value();
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (this.useParticle() != 7 && !this.level().isClientSide()) this.remove(RemovalReason.DISCARDED);
        this.setSoundEvent(SoundEvents.ARMOR_EQUIP_IRON.value());
        if (this.useParticle() == 6) setSoundEvent(DoomSounds.PLASMA_HIT.get());
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        var entity = entityHitResult.getEntity();
        if (entityHitResult.getType() != HitResult.Type.ENTITY || !(entityHitResult).getEntity().is(
                entity) && !this.level().isClientSide()) this.remove(RemovalReason.KILLED);
        var entity1 = this.getOwner();
        if (this.useParticle() != 7) {
            if (entity.hurtOrSimulate(damageSources().thrown(entity, this.getOwner()),
                    projectiledamage) && (entity instanceof LivingEntity livingEntity)) {
                if (!this.level().isClientSide() && entity1 instanceof LivingEntity) {
                    if (this.isOnFire()) livingEntity.setRemainingFireTicks(50);
                    if (this.useParticle() == 3 || this.useParticle() == 4)
                        this.explode(MCDoom.config.argent_bolt_damage);
                    if (this.useParticle() == 6 && livingEntity instanceof PossessedSoldierEntity possessedSoldier && possessedSoldier.getVariant() == 3)
                        possessedSoldier.setPlasmaHits(1);
                    if (this.useParticle() != 7) this.remove(RemovalReason.KILLED);
                    if (this.useParticle() == 7) this.attachTimer++;
                    if (this.useParticle() == 8) this.explode(20f);
                }
                this.doPostHurtEffects(livingEntity);
                if (livingEntity != entity1 && livingEntity instanceof Player && entity1 instanceof ServerPlayer serverPlayer && !this.isSilent())
                    serverPlayer.connection.send(
                            new ClientboundGameEventPacket(ClientboundGameEventPacket.PLAY_ARROW_HIT_SOUND, 0.0F));

            }
        } else {
            this.startRiding(entity);
        }
    }

    protected void explode(float damage) {
        this.level().getEntitiesOfClass(LivingEntity.class,
                new AABB(this.blockPosition().above()).inflate(3D, 3D, 3D)).forEach(e -> {
            if (e != this.getOwner()) {
                if (this.isOnFire()) e.setRemainingFireTicks(50);
                e.hurtOrSimulate(damageSources().playerAttack((Player) this.getOwner()), damage);
            }
        });
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        if (this.useParticle() == 3 || this.useParticle() == 4 || this.useParticle() == 7) {
            var areaeffectcloudentity = new AreaEffectCloud(this.level(), this.getX(), this.getY(), this.getZ());
            areaeffectcloudentity.setCustomParticle(ParticleTypes.LAVA);
            areaeffectcloudentity.setRadius(6);
            areaeffectcloudentity.setDuration(1);
            areaeffectcloudentity.setPos(this.getX(), this.getY(), this.getZ());
            this.level().addFreshEntity(areaeffectcloudentity);
            level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE,
                    SoundSource.PLAYERS, 1.0F, 1.5F);
            super.remove(reason);
        } else {
            super.remove(reason);
        }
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