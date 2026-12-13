package mod.azure.doom.entities.tiersuperheavy;

import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.Animation.LoopType;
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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MarauderEntity extends DemonEntity implements SmartBrainOwner<MarauderEntity> {

    public static final EntityDataAccessor<Boolean> SPAWN = SynchedEntityData.defineId(MarauderEntity.class,
            EntityDataSerializers.BOOLEAN);
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);

    public MarauderEntity(EntityType<MarauderEntity> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    public static AttributeSupplier.@NotNull Builder createMobAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.FOLLOW_RANGE, 40.0D).add(Attributes.MAX_HEALTH,
                MCDoom.config.marauder_health).add(Attributes.ATTACK_DAMAGE, MCDoom.config.marauder_axe_damage).add(
                Attributes.KNOCKBACK_RESISTANCE, 0.6f).add(Attributes.MOVEMENT_SPEED, 0.25D).add(
                Attributes.ATTACK_KNOCKBACK, 0.0D);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "livingController", 0, event -> {
            if (event.getAnimatable().isSpawn()) return event.setAndContinue(DoomAnimationsDefault.SPAWN);
            if (event.isMoving() && this.walkAnimation.speed() <= 0.35F)
                return event.setAndContinue(DoomAnimationsDefault.WALK);
            if (this.walkAnimation.speed() > 0.35F) return event.setAndContinue(DoomAnimationsDefault.RUN);
            if (dead || getHealth() < 0.01 || isDeadOrDying()) return event.setAndContinue(DoomAnimationsDefault.DEATH);
            return event.setAndContinue(DoomAnimationsDefault.IDLE);
        }).setSoundKeyframeHandler(event -> {
            if (level().isClientSide()) {
                if (event.getKeyframeData().getSound().matches("walk"))
                    level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                            DoomSounds.PINKY_STEP.get(), SoundSource.HOSTILE, 0.25F,
                            1.0F, false);
                if (event.getKeyframeData().getSound().matches("axe"))
                    level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                            DoomSounds.CRUCIBLE_AXE_RIGHT.get(), SoundSource.HOSTILE,
                            0.25F, 1.0F, false);
                if (event.getKeyframeData().getSound().matches("portal"))
                    level().playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.PORTAL_AMBIENT,
                            SoundSource.AMBIENT, 0.5F, 1.0F, false);
            }
        }).triggerableAnim("death", DoomAnimationsDefault.DEATH)).add(
                new AnimationController<>(this, "attackController", 0, event -> PlayState.STOP).setSoundKeyframeHandler(
                        event -> {
                            if (level().isClientSide()) {
                                if (event.getKeyframeData().getSound().matches("attack"))
                                    level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                                            DoomSounds.SHOTGUN_SHOOT.get(),
                                            SoundSource.HOSTILE, 0.25F, 1.0F, false);
                                if (event.getKeyframeData().getSound().matches("axe_hit"))
                                    level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                                            DoomSounds.CRUCIBLE_STAB.get(),
                                            SoundSource.HOSTILE, 0.25F, 1.0F, false);
                                if (event.getKeyframeData().getSound().matches("slash"))
                                    level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                                            DoomSounds.CRUCIBLE_AXE_LEFT.get(),
                                            SoundSource.HOSTILE, 0.25F, 1.0F, false);
                            }
                        }).triggerableAnim("ranged",
                        RawAnimation.begin().then("shoot", LoopType.PLAY_ONCE)).triggerableAnim("death",
                        DoomAnimationsDefault.DEATH).triggerableAnim("slash",
                        RawAnimation.begin().then("energy_slash", LoopType.PLAY_ONCE)).triggerableAnim("cut",
                        RawAnimation.begin().then("axe_cut", LoopType.PLAY_ONCE)).triggerableAnim("hook",
                        RawAnimation.begin().then("hook", LoopType.PLAY_ONCE)).triggerableAnim("melee",
                        RawAnimation.begin().then("axe_attack", LoopType.PLAY_ONCE)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public List<? extends ExtendedSensor<?>> getSensors(MarauderEntity brainOwner) {
        return ObjectArrayList.of(new NearbyLivingEntitySensor<MarauderEntity>().setPredicate(
                        (target, entity) -> target.isAlive() && entity.hasLineOfSight(
                                target) && !(target instanceof DemonEntity)), new HurtBySensor<>(),
                new UnreachableTargetSensor<>());
    }

    @Override
    public List<? extends BehaviorControl<?>> getAlwaysRunningBehaviours(MarauderEntity brainOwner) {
        return List.of(new LookAtTarget<>().startCondition(entity -> !this.isSpawn()),
                new LookAtTargetSink(40, 300), new FloatToSurfaceOfFluid<>(),
                new MoveToWalkTarget<>().startCondition(entity -> !this.isSpawn()));
    }

    @Override
    public List<? extends BehaviorControl<?>> getIdleBehaviours(MarauderEntity brainOwner) {
        return List.of(new FirstApplicableBehaviour<>(
                new TargetOrRetaliate<>().alertAlliesIf((mob, entity) -> this.isAggressive()),
                new SetPlayerLookTarget<>().startCondition(
                        target -> !this.isSpawn() && !target.isAlive() || target instanceof Player player && player.isCreative()),
                new SetRandomLookTarget<>().startCondition(entity -> !this.isSpawn())), new OneRandomBehaviour<>(
                new SetRandomWalkTarget<>().setRadius(20).speedModifier(0.5f).startCondition(entity -> !this.isSpawn()),
                new Idle<>().runFor(entity -> entity.getRandom().nextInt(30, 60))));
    }

    @Override
    public List<? extends BehaviorControl<?>> getFightingBehaviours(MarauderEntity brainOwner) {
        return List.of(new InvalidateAttackTarget<>().invalidateIf(
                        (target, entity) -> !target.isAlive() || !entity.hasLineOfSight(target)),
                new SetWalkTargetToAttackTarget<>().speedModifier((owner, target) -> 1.5F).startCondition(
                        entity -> !this.isSpawn()),
                new DemonProjectileAttack<>(10).attackInterval(mob -> 90).attackDamage(
                        MCDoom.config.marauder_ssgdamage), new DemonMeleeAttack<>(10));
    }

    public boolean isSpawn() {
        return this.entityData.get(SPAWN);
    }

    public void setSpawnState(boolean state) {
        this.entityData.set(SPAWN, state);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SPAWN, false);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putBoolean("isSpawn", this.isSpawn());
    }

    @Override
    public void readAdditionalSaveData(ValueInput nbt) {
        super.readAdditionalSaveData(nbt);
        setSpawnState(nbt.getBooleanOr("isSpawn", false));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount <= 1) this.setSpawnState(true);
        if (this.isSpawn() && this.tickCount > 280) {
            this.setSpawnState(false);
            this.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 100, false, false));
        }
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        return (!isSpawn() || source == damageSources().genericKill()) && super.hurtServer(serverLevel, source, amount);
    }

    @Override
    public void aiStep() {
        if (level().isClientSide() && (!this.isSpawn())) {
            for (var i = 0; i < 2; ++i) {
                level().addParticle(ParticleTypes.PORTAL, getRandomX(0.5D), getRandomY() - 0.25D, getRandomZ(0.5D),
                        (random.nextDouble() - 0.5D) * 2.0D, -random.nextDouble(), (random.nextDouble() - 0.5D) * 2.0D);
            }
        }
        jumping = false;
        if (!level().isClientSide()) updatePersistentAnger((ServerLevel) level(), true);
        super.aiStep();
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        if (level().isBrightOutside() && tickCount >= targetChangeTime + 600) {
            final var f = getLightLevelDependentMagicValue();
            if (f > 0.5F && level().canSeeSky(blockPosition()) && random.nextFloat() * 30.0F < (f - 0.4F) * 2.0F) {
                teleportRandomly();
            }
        }
        super.customServerAiStep(level);
    }

    public void teleportRandomly() {
        if (!level().isClientSide() && isAlive()) {
            final double d0 = this.getX() + (random.nextDouble() - 0.5D) * 10.0D;
            final double d1 = this.getY() + (random.nextInt(64) - 10);
            final double d2 = this.getZ() + (random.nextDouble() - 0.5D) * 10.0D;
            teleport(d0, d1, d2);
        }
    }

    private void teleport(double x, double y, double z) {
        final var mutableBlockPos = new BlockPos.MutableBlockPos(x, y, z);

        while (mutableBlockPos.getY() > level().getMinY() && !level().getBlockState(
                mutableBlockPos).isSolid()) mutableBlockPos.move(Direction.DOWN);

        final var blockstate = level().getBlockState(mutableBlockPos);
        if (blockstate.isSolid() && !blockstate.getFluidState().is(FluidTags.WATER)) {
            randomTeleport(x, y, z, true, net.minecraft.tags.BlockTags.ENDERMAN_DOES_NOT_TELEPORT_TO);
        }
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        return DoomSounds.ZOMBIEMAN_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return DoomSounds.ZOMBIEMAN_DEATH.get();
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 1;
    }
}