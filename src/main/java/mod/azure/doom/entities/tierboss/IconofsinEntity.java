package mod.azure.doom.entities.tierboss;

import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.server.level.ServerLevel;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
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
import mod.azure.doom.entities.projectiles.entity.DoomFireEntity;
import mod.azure.doom.entities.task.DemonMeleeAttack;
import mod.azure.doom.entities.task.DemonProjectileAttack;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.LookAtTargetSink;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

public class IconofsinEntity extends DemonEntity implements SmartBrainOwner<IconofsinEntity>, DoomBoss {

    public static final EntityDataAccessor<Integer> DEATH_STATE = SynchedEntityData.defineId(IconofsinEntity.class,
            EntityDataSerializers.INT);
    private final ServerBossEvent bossInfo = (ServerBossEvent) new ServerBossEvent(java.util.UUID.randomUUID(), getDisplayName(),
            BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS).setDarkenScreen(true).setCreateWorldFog(
            true);
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    private int summonTime = -1;

    public IconofsinEntity(EntityType<IconofsinEntity> entityType, Level worldIn) {
        super(entityType, worldIn);
    }

    public static AttributeSupplier.@NotNull Builder createMobAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.FOLLOW_RANGE, 40.0D).add(Attributes.MAX_HEALTH,
                MCDoom.config.icon_health).add(Attributes.ATTACK_DAMAGE, MCDoom.config.icon_melee_damage).add(
                Attributes.MOVEMENT_SPEED, 0.25D).add(Attributes.ATTACK_KNOCKBACK, 0.0D).add(
                Attributes.KNOCKBACK_RESISTANCE, 1000.0D);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        var isDead = this.dead || this.getHealth() < 0.01 || this.isDeadOrDying();
        controllers.add(new AnimationController<>(this, "livingController", 0, event -> {
            if (event.isMoving() && event.getAnimatable().getDeathState() == 0)
                return event.setAndContinue(DoomAnimationsDefault.WALKING);
            if (isDead && event.getAnimatable().getDeathState() == 0)
                return event.setAndContinue(DoomAnimationsDefault.DEATH_PHASEONE);
            if (isDead && event.getAnimatable().getDeathState() == 1)
                return event.setAndContinue(DoomAnimationsDefault.DEATH);
            if (event.isMoving() && event.getAnimatable().getDeathState() == 1)
                return event.setAndContinue(DoomAnimationsDefault.WALKING_NOHELMET);
            if ((event.getAnimatable().getDeathState() == 1) || (!event.isMoving() && hurtTime > 0 && event.getAnimatable().getDeathState() == 1))
                return event.setAndContinue(DoomAnimationsDefault.IDLE_NOHELMET);
            return event.setAndContinue(DoomAnimationsDefault.IDLE);
        }).triggerableAnim("death", DoomAnimationsDefault.DEATH).setSoundKeyframeHandler(event -> {
            if (event.getKeyframeData().getSound().matches("walk") && (level().isClientSide()))
                level().playLocalSound(this.getX(), this.getY(), this.getZ(),
                        DoomSounds.CYBERDEMON_STEP.get(), SoundSource.HOSTILE, 0.25F,
                        1.0F, false);
        })).add(new AnimationController<>(this, "attackController", 0, event -> PlayState.STOP).triggerableAnim(
                "phaseoneranged", DoomAnimationsDefault.SUMMONED).triggerableAnim("phasetworanged",
                DoomAnimationsDefault.SUMMONED_NOHELMET).triggerableAnim("phaseonestomp",
                DoomAnimationsDefault.STOMP).triggerableAnim("phasetwostomp", DoomAnimationsDefault.STOMP_NOHELMET));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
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

    public int getDeathState() {
        return entityData.get(DEATH_STATE);
    }

    public void setDeathState(int state) {
        entityData.set(DEATH_STATE, state);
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
                goalSelector.getAvailableGoals().forEach(WrappedGoal::stop);
                level().broadcastEntityEvent(this, (byte) 3);
            }
            if (this.getDeathState() == 1) super.die(source);
            this.triggerAnim("livingController", "death");
        }
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float damageMultiplier, @NotNull DamageSource damageSource) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void pushEntities() {
    }

    @Override
    protected boolean canRide(@NotNull Entity entity) {
        return false;
    }

    @Override
    public void knockback(double x, double y, double z, net.minecraft.world.damagesource.DamageSource source, float damage, boolean comesFromEffect) {
        super.knockback(0, 0, 0, source, damage, comesFromEffect);
    }

    @Override
    public List<? extends ExtendedSensor<?>> getSensors(IconofsinEntity brainOwner) {
        return ObjectArrayList.of(new NearbyLivingEntitySensor<IconofsinEntity>().setRadius(32).setPredicate(
                        (target, entity) -> target.isAlive() && !(target instanceof DemonEntity)), new HurtBySensor<>(),
                new UnreachableTargetSensor<>());
    }

    @Override
    public List<? extends BehaviorControl<?>> getAlwaysRunningBehaviours(IconofsinEntity brainOwner) {
        return List.of(new LookAtTarget<>(), new LookAtTargetSink(40, 300),
                new FloatToSurfaceOfFluid<>(), new MoveToWalkTarget<>());
    }

    @Override
    public List<? extends BehaviorControl<?>> getIdleBehaviours(IconofsinEntity brainOwner) {
        return List.of(new FirstApplicableBehaviour<IconofsinEntity>(
                        new TargetOrRetaliate<>().alertAlliesIf((mob, entity) -> this.isAggressive()),
                        new SetPlayerLookTarget<>().stopIf(
                                target -> !target.isAlive() || target instanceof Player player && player.isCreative()),
                        new SetRandomLookTarget<>()),
                new OneRandomBehaviour<>(new SetRandomWalkTarget<>().setRadius(20).speedModifier(1.0f),
                        new Idle<>().runFor(entity -> entity.getRandom().nextInt(300, 600))));
    }

    @Override
    public List<? extends BehaviorControl<?>> getFightingBehaviours(IconofsinEntity brainOwner) {
        return List.of(
                new InvalidateAttackTarget<>().invalidateIf((target, entity) -> !target.isAlive()),
                new SetWalkTargetToAttackTarget<>().speedModifier((owner, target) -> 1.05F),
                new DemonProjectileAttack<>(5).attackInterval(mob -> 240), new DemonMeleeAttack<>(5));
    }

    public void spawnWave(int waveAmount, LivingEntity entity) {
        final var rand = getRandom();
        final var waveEntries = Arrays.asList(MCDoom.config.icon_wave_entries);
        for (var k = 1; k < waveAmount; ++k) {
            final var r = this.getRandom().nextInt(-3, 3);
            for (var i = 0; i < 1; ++i) {
                final var randomIndex = rand.nextInt(waveEntries.size());
                final var randomElement1 = Identifier.parse(waveEntries.get(randomIndex));
                final var randomElement = BuiltInRegistries.ENTITY_TYPE.getValue(randomElement1);
                final var waveentity = randomElement.create(level(), EntitySpawnReason.MOB_SUMMONED);
                assert waveentity != null;
                waveentity.setPos(entity.getX() + r, entity.getY() + 0.5D, entity.getZ() + r);
                level().addFreshEntity(waveentity);
            }
        }
    }

    public void spawnFlames(double x, double z, double maxY, double y) {
        var blockpos = BlockPos.containing(x, y, z);
        var flag = false;
        var d0 = 0.0D;
        do {
            final var blockpos1 = blockpos.below();
            final var blockstate = level().getBlockState(blockpos1);
            if (blockstate.isFaceSturdy(level(), blockpos1, Direction.UP)) {
                if (!level().isEmptyBlock(blockpos)) {
                    final var blockstate1 = level().getBlockState(blockpos);
                    final var voxelshape = blockstate1.getCollisionShape(level(), blockpos);
                    if (!voxelshape.isEmpty()) d0 = voxelshape.max(Direction.Axis.Y);
                }
                flag = true;
                break;
            }
            blockpos = blockpos.below();
        } while (blockpos.getY() >= Mth.floor(maxY) - 1);

        if (flag) {
            final var fang = new DoomFireEntity(level(), x, blockpos.getY() + d0, z, 1, this,
                    MCDoom.config.icon_melee_damage + (this.getDeathState() == 1 ? MCDoom.config.icon_phaseone_damage_boos : 0));
            fang.setRemainingFireTicks(tickCount);
            fang.setInvisible(false);
            level().addFreshEntity(fang);
        }
    }

    @Override
    public double getEyeY() {
        return 18.70;
    }

    protected boolean shouldDrown() {
        return false;
    }

    protected boolean shouldBurnInDay() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return DoomSounds.ICON_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        return DoomSounds.ICON_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return DoomSounds.ICON_DEATH.get();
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
    public int getMaxSpawnClusterSize() {
        return 1;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DEATH_STATE, 0);
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        if (hasCustomName()) bossInfo.setName(getDisplayName());
        setDeathState(compound.getIntOr("Phase", 0));
    }

    @Override
    public void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Phase", getDeathState());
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
    public int getArmorValue() {
        return this.getDeathState() == 1 ? 0 : (int) (getHealth() / getMaxHealth() * 100);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        ++tickCount;
        if (!level().isClientSide()) {
            if (this.getDeathState() == 0) this.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 1000000, 1));
            else if (this.getDeathState() == 1) {
                removeEffect(MobEffects.STRENGTH);
                this.addEffect(new MobEffectInstance(MobEffects.SPEED, 10000000, 2));
                this.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 10000000, 1));
            }
            if (!level().environmentAttributes().getValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, position())) {
                this.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 10000000, 3));
                if (tickCount % 2400 == 0) heal(40F);
            }
        }
    }

    @Override
    public void baseTick() {
        super.baseTick();
        final var aabb = new AABB(blockPosition().above()).inflate(64D, 64D, 64D);
        level().getEntities(this, aabb).forEach(e -> {
            if (e instanceof IconofsinEntity && e.tickCount < 1) e.remove(RemovalReason.KILLED);
            if (e instanceof Player player && (!player.isCreative() && (!player.isSpectator())))
                setTarget((LivingEntity) e);
        });
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getAttckingState() > 1)
            this.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20, 100, false, false));
        this.summonTime++;
        if (this.summonTime >= 0 && this.getTarget() != null) {
            this.spawnWave(random.nextInt(0, 11), this.getTarget()); // Summons roughly every 2 minutes
            this.summonTime = -2400;
        }
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        return source != damageSources().inWall() && source != damageSources().onFire() && source != damageSources().inFire() && super.hurtServer(serverLevel, source, amount);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        level().broadcastEntityEvent(this, (byte) 4);
        final var bl = target.hurtOrSimulate(damageSources().mobAttack(this),
                MCDoom.config.icon_melee_damage + (this.getDeathState() == 1 ? MCDoom.config.icon_phaseone_damage_boos : 0));
        if (bl) {
            level().explode(this, target.getX(), target.getY(), target.getZ(), 3.0F, false,
                    Level.ExplosionInteraction.BLOCK);
            target.setInvulnerableTime(0);
        }
        return bl;
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Override
    public void checkDespawn() {
    }

    @Override
    public boolean ignoreExplosion(@NotNull Explosion explosion) {
        return true;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
}