package mod.azure.doom.entities.tierboss;

import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.server.level.ServerLevel;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.RawAnimation;
import mod.azure.doom.azcompat.PlayState;
import net.tslat.smartbrainlib.api.SmartBrainOwner;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.tslat.smartbrainlib.api.core.behaviour.base.FirstApplicableBehaviour;
import net.tslat.smartbrainlib.api.core.behaviour.base.OneRandomBehaviour;
import net.tslat.smartbrainlib.api.core.behaviour.custom.look.LookAtTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.misc.Idle;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.FloatToSurfaceOfFluid;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.MoveToWalkTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.StrafeTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.path.SetRandomWalkTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.path.SetWalkTargetToAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.InvalidateAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetPlayerLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetRandomLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.TargetOrRetaliate;
import net.tslat.smartbrainlib.api.core.sensor.ExtendedSensor;
import net.tslat.smartbrainlib.api.core.sensor.custom.UnreachableTargetSensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.HurtBySensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.NearbyLivingEntitySensor;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.entities.DoomAnimationsDefault;
import mod.azure.doom.entities.task.DemonMeleeAttack;
import mod.azure.doom.entities.task.DemonProjectileAttack;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class GladiatorEntity extends DemonEntity implements SmartBrainOwner<GladiatorEntity>, DoomBoss {

    public static final EntityDataAccessor<Integer> DEATH_STATE = SynchedEntityData.defineId(GladiatorEntity.class,
            EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> TEXTURE = SynchedEntityData.defineId(GladiatorEntity.class,
            EntityDataSerializers.INT);
    private final ServerBossEvent bossInfo = (ServerBossEvent) new ServerBossEvent(java.util.UUID.randomUUID(), getDisplayName(),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_20).setDarkenScreen(false).setCreateWorldFog(
            false);
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);

    public GladiatorEntity(EntityType<? extends DemonEntity> type, Level worldIn) {
        super(type, worldIn);
    }

    public static AttributeSupplier.@NotNull Builder createMobAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.FOLLOW_RANGE, 40.0D).add(Attributes.MOVEMENT_SPEED,
                0.25D).add(Attributes.MAX_HEALTH, MCDoom.config.gladiator_health).add(Attributes.ATTACK_DAMAGE,
                MCDoom.config.gladiator_melee_damage).add(Attributes.KNOCKBACK_RESISTANCE, 0.9f).add(
                Attributes.ATTACK_KNOCKBACK, 1.0D);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "livingController", 0, event -> {
            if (event.getAnimatable().getDeathState() == 0 && event.isMoving() && event.getAnimatable().getAttckingState() < 1) {
                event.getController().setAnimationSpeed(1.5);
                return event.setAndContinue(RawAnimation.begin().thenLoop("walking_phaseone"));
            }
            if (event.getAnimatable().getDeathState() == 0 && (dead || getHealth() < 0.01 || isDeadOrDying()))
                return event.setAndContinue(RawAnimation.begin().thenPlayAndHold("death_phaseone"));
            if (event.getAnimatable().getDeathState() == 1 && (dead || getHealth() < 0.01 || isDeadOrDying()))
                return event.setAndContinue(RawAnimation.begin().thenPlayAndHold("death_phasetwo"));
            if (event.getAnimatable().getDeathState() == 1 && event.isMoving()) {
                event.getController().setAnimationSpeed(1.5);
                return event.setAndContinue(RawAnimation.begin().thenLoop("walking_phasetwo"));
            }
            return event.setAndContinue(RawAnimation.begin().thenLoop(
                    event.getAnimatable().getDeathState() == 0 ? "idle_phaseone" : "idle_phasetwo"));
        }).triggerableAnim("death", RawAnimation.begin().thenLoop(
                this.getDeathState() == 0 ? "idle_phaseone" : "idle_phasetwo")).setSoundKeyframeHandler(event -> {
            if (event.getKeyframeData().getSound().matches("walk") && level().isClientSide())
                level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                        DoomSounds.PINKY_STEP.get(), SoundSource.HOSTILE, 0.25F,
                        1.0F, false);
        })).add(new AnimationController<>(this, "attackController", 0, event -> PlayState.STOP).triggerableAnim(
                "ranged", DoomAnimationsDefault.SHIELD).triggerableAnim("mace",
                DoomAnimationsDefault.MELEE_PHASETWOTHREE).triggerableAnim("meleeone",
                DoomAnimationsDefault.MELEE_PHASEONE).triggerableAnim("meleetwo",
                DoomAnimationsDefault.MELEE_PHASEONETWO).triggerableAnim("melee2one",
                DoomAnimationsDefault.MELEE_PHASETWOONE).triggerableAnim("melee2two",
                DoomAnimationsDefault.MELEE_PHASETWOTWO));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!level().isClientSide()) {
            if (source == damageSources().fellOutOfWorld()) setDeathState(1);
            if (this.getDeathState() == 0) {
                final var areaeffectcloudentity = new AreaEffectCloud(level(), this.getX(), this.getY(), this.getZ());
                areaeffectcloudentity.setCustomParticle(ParticleTypes.EXPLOSION);
                areaeffectcloudentity.setRadius(3.0F);
                areaeffectcloudentity.setDuration(55);
                areaeffectcloudentity.setPos(this.getX(), this.getY(), this.getZ());
                level().addFreshEntity(areaeffectcloudentity);
                level().broadcastEntityEvent(this, (byte) 3);
            }
            if (this.getDeathState() == 1) super.die(source);
            this.triggerAnim("livingController", "death");
        }
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime == 80 && this.getDeathState() == 0) {
            setHealth(getMaxHealth());
            setDeathState(1);
            deathTime = 0;
        }
        if (deathTime == 40 && this.getDeathState() == 1) {
            remove(Entity.RemovalReason.KILLED);
            if (level() instanceof ServerLevel xpLevel) dropExperience(xpLevel, this);
        }
    }

    @Override
    protected boolean shouldDropLoot(ServerLevel level) {
        return true;
    }

    public int getDeathState() {
        return entityData.get(DEATH_STATE);
    }

    public void setDeathState(int state) {
        entityData.set(DEATH_STATE, state);
    }

    public int getTextureState() {
        return entityData.get(TEXTURE);
    }

    public void setTextureState(int state) {
        entityData.set(TEXTURE, state);
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        if (hasCustomName()) bossInfo.setName(getDisplayName());
        setTextureState(compound.getIntOr("Texture", 0));
        setDeathState(compound.getIntOr("Phase", 0));
    }

    @Override
    public void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Phase", getDeathState());
        tag.putInt("Texture", getTextureState());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DEATH_STATE, 0);
        builder.define(TEXTURE, 0);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide()) {
            if (this.getDeathState() == 0)
                this.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 1000000, 0, false, false));
            else removeEffect(MobEffects.RESISTANCE);
        }
    }

    @Override
    public List<? extends ExtendedSensor<?>> getSensors(GladiatorEntity brainOwner) {
        return ObjectArrayList.of(new NearbyLivingEntitySensor<GladiatorEntity>().setPredicate(
                        (target, entity) -> target.isAlive() && entity.hasLineOfSight(
                                target) && !(target instanceof DemonEntity)), new HurtBySensor<>(),
                new UnreachableTargetSensor<GladiatorEntity>());
    }

    @Override
    public List<? extends BehaviorControl<?>> getAlwaysRunningBehaviours(GladiatorEntity brainOwner) {
        return List.of(new LookAtTarget<>(), new LookAtTargetSink(40, 300),
                new FloatToSurfaceOfFluid<>(), new StrafeTarget<>().speedModifier(0.25F), new MoveToWalkTarget<>());
    }

    @Override
    public List<? extends BehaviorControl<?>> getIdleBehaviours(GladiatorEntity brainOwner) {
        return List.of(new FirstApplicableBehaviour<>(
                        new TargetOrRetaliate<>().alertAlliesIf((mob, entity) -> this.isAggressive()),
                        new SetPlayerLookTarget<>().stopIf(
                                target -> !target.isAlive() || target instanceof Player player && player.isCreative()),
                        new SetRandomLookTarget<>()),
                new OneRandomBehaviour<>(new SetRandomWalkTarget<>().setRadius(20).speedModifier(0.75f),
                        new Idle<>().runFor(entity -> entity.getRandom().nextInt(300, 600))));
    }

    @Override
    public List<? extends BehaviorControl<?>> getFightingBehaviours(GladiatorEntity brainOwner) {
        return List.of(new InvalidateAttackTarget<>().invalidateIf(
                        (target, entity) -> !target.isAlive() || !entity.hasLineOfSight(target)),
                new SetWalkTargetToAttackTarget<>().speedModifier((owner, target) -> 0.85F),
                new DemonProjectileAttack<>(30).attackInterval(mob -> 80).attackDamage(
                        MCDoom.config.cyberdemon_ranged_damage), new DemonMeleeAttack<>(5));
    }

    @Override
    protected void registerGoals() {
    }

    @Override
    public boolean ignoreExplosion(@NotNull Explosion explosion) {
        return true;
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        level().broadcastEntityEvent(this, (byte) 4);
        final var bl = target.hurtOrSimulate(damageSources().mobAttack(this),
                (float) MCDoom.config.gladiator_melee_damage + (this.getDeathState() == 1 ? MCDoom.config.gladiator_phaseone_damage_boost : 0));
        if (bl) {
            target.setDeltaMovement(target.getDeltaMovement().multiply(1.4f, 1.4f, 1.4f));
            level().explode(this, this.getX(), this.getY() + 5D, this.getZ(), 3.0F, false,
                    Level.ExplosionInteraction.BLOCK);
            target.setInvulnerableTime(0);
        }
        return true;
    }

    public boolean tryAttack1(Entity target) {
        level().broadcastEntityEvent(this, (byte) 4);
        final var bl = target.hurtOrSimulate(damageSources().mobAttack(this),
                (float) MCDoom.config.gladiator_melee_damage + (this.getDeathState() == 1 ? MCDoom.config.gladiator_phaseone_damage_boost : 0));
        if (bl) {
            target.setDeltaMovement(target.getDeltaMovement().multiply(1.4f, 1.4f, 1.4f));
            level().explode(this, this.getX(), this.getY() + 5D, this.getZ(), 3.0F, false,
                    Level.ExplosionInteraction.BLOCK);
            target.setInvulnerableTime(0);
        }
        return true;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        return DoomSounds.BARON_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return DoomSounds.BARON_DEATH.get();
    }

    public ServerBossEvent getBossInfo() {
        return bossInfo;
    }

    @Override
    public void startSeenByPlayer(@NotNull ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(@NotNull ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossInfo.removePlayer(player);
    }

    @Override
    public void setCustomName(Component name) {
        super.setCustomName(name);
        bossInfo.setName(getDisplayName());
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        bossInfo.setProgress(getHealth() / getMaxHealth());
    }

    @Override
    public void baseTick() {
        super.baseTick();
        final AABB aabb = new AABB(blockPosition().above()).inflate(64D, 64D, 64D);
        level().getEntities(this, aabb).forEach(e -> {
            if (e instanceof GladiatorEntity && e.tickCount < 1) {
                e.remove(RemovalReason.KILLED);
            }
            if (e instanceof Player player && (!player.isCreative() && (!player.isSpectator()))) {
                setTarget((LivingEntity) e);
            }
        });
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Override
    public void checkDespawn() {
    }

    @Override
    public void knockback(double x, double y, double z, net.minecraft.world.damagesource.DamageSource source, float damage, boolean comesFromEffect) {
        super.knockback(0, 0, 0, source, damage, comesFromEffect);
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        return getAttckingState() != 1 && getAttckingState() != 4 && super.hurtServer(serverLevel, source, amount);
    }

}
