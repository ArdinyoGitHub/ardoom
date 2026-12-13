package mod.azure.doom.entities;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.entities.projectiles.entity.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public abstract class DemonEntity extends Monster implements NeutralMob, Enemy, GeoEntity {
    protected int flameTimer;
    private long persistentAngerEndTime;
    private @Nullable EntityReference<LivingEntity> persistentAngerTarget;
    protected int targetChangeTime;
    private static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);
    public static final EntityDataAccessor<Boolean> SCREAM = SynchedEntityData.defineId(DemonEntity.class,
            EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Integer> STATE = SynchedEntityData.defineId(DemonEntity.class,
            EntityDataSerializers.INT);

    protected DemonEntity(EntityType<? extends Monster> type, Level worldIn) {
        super(type, worldIn);
        xpReward = (int) getMaxHealth();
    }

    @Override
    public float maxUpStep() {
        return 1.5f;
    }

    public static boolean canSpawnInDark(EntityType<? extends DemonEntity> ignoredType, LevelAccessor serverWorldAccess, EntitySpawnReason ignoredSpawnReason, BlockPos pos, RandomSource ignoredRandom) {
        if (serverWorldAccess.getDifficulty() == Difficulty.PEACEFUL) return false;
        return !serverWorldAccess.getBlockState(pos.below()).is(Blocks.NETHER_WART_BLOCK);
    }

    @Override
    public boolean canStandOnFluid(FluidState fluidState) {
        return fluidState.is(FluidTags.LAVA);
    }

    public int getAttckingState() {
        return entityData.get(STATE);
    }

    public void setAttackingState(int time) {
        entityData.set(STATE, time);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STATE, 0);
        builder.define(SCREAM, false);
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        setAttackingState(compound.getIntOr("state", 0));
    }

    @Override
    public void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("state", getAttckingState());
    }

    @Override
    public long getPersistentAngerEndTime() {
        return persistentAngerEndTime;
    }

    @Override
    public void setPersistentAngerEndTime(long endTime) {
        persistentAngerEndTime = endTime;
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> target) {
        persistentAngerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        setTimeToRemainAngry(ANGER_TIME_RANGE.sample(random));
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime == 80) {
            remove(RemovalReason.KILLED);
        }
    }

    @Override
    public void die(@NotNull DamageSource damageSource) {
        super.die(damageSource);
        this.triggerAnim("livingController", "death");
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F;
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level world) {
        return new GroundPathNavigation(this, world);
    }

    @Override
    public void playAmbientSound() {
        var soundEvent = getAmbientSound();
        if (soundEvent != null) this.playSound(soundEvent, 0.25F, getVoicePitch());
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        if (source == damageSources().inWall() || source == damageSources().onFire() || source == damageSources().inFire())
            return false;
        return super.hurtServer(serverLevel, source, amount);
    }

    public void shootBloodBolt(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new BloodBoltEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootBolt(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new DroneBoltEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootEnergyCell(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new EnergyCellMobEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootMancubus(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new FireProjectile(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootRocket(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new RocketMobEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootFireball(float damage, int offset) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new CustomFireballEntity(level(), this,
                    new Vec3(this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2)), damage);
            projectile.setPos((this.getX() + this.getViewVector(1.0F).x) + offset, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootBaron(float damage, double offsetx, double offsety, double offsetz) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new BarenBlastEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2) + offsetx,
                    this.getTarget().getY(0.5) - (this.getY(0.5)) + offsety,
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2) + offsetz, damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x + offsetx, this.getY(0.5) + offsety,
                    this.getZ() + this.getViewVector(1.0F).z + offsetz);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootSmallFireball(float damage) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new CustomSmallFireballEntity(level(), this,
                    new Vec3(this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2)), damage);
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void shootMace() {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            var projectile = new GladiatorMaceEntity(level(), this,
                    this.getTarget().getX() - (this.getX() + this.getViewVector(1.0F).x * 2),
                    this.getTarget().getY(0.5) - (this.getY(0.5)),
                    this.getTarget().getZ() - (this.getZ() + this.getViewVector(1.0F).z * 2));
            projectile.setPos(this.getX() + this.getViewVector(1.0F).x, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z);
            this.level().addFreshEntity(projectile);
        }
    }

    public void throwPotion(LivingEntity target) {
        if (!this.level().isClientSide() && this.getTarget() != null) {
            final var d0 = target.getX() + target.getDeltaMovement().x - this.getX();
            final var d1 = target.getEyeY() - 1.1F - this.getY();
            final var d2 = target.getZ() + target.getDeltaMovement().z - this.getZ();
            final var thrownpotion = new ThrownSplashPotion(level(), this,
                    PotionContents.createItemStack(Items.SPLASH_POTION, Potions.POISON));
            thrownpotion.setXRot(thrownpotion.getXRot() + 20.0F);
            thrownpotion.shoot(d0, d1 + Math.sqrt(d0 * d0 + d2 * d2) * 0.2D, d2, 0.75F, 8.0F);
            thrownpotion.setPos(this.getX() + this.getViewVector(1.0F).x * 2, this.getY(0.5),
                    this.getZ() + this.getViewVector(1.0F).z * 2);
            level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.WITCH_THROW, getSoundSource(),
                    1.0F, 0.8F + random.nextFloat() * 0.4F);
            this.level().addFreshEntity(thrownpotion);
            this.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 10, 10, false, false));
        }
    }

}