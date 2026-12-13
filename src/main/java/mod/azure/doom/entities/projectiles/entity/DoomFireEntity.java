package mod.azure.doom.entities.projectiles.entity;

import net.minecraft.core.UUIDUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.registry.DoomMobs;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class DoomFireEntity extends Entity implements GeoEntity {

    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    private int warmupDelayTicks;
    private boolean sentSpikeEvent;
    private int lifeTicks;
    private UUID casterUuid;
    private float damage;

    public DoomFireEntity(EntityType<DoomFireEntity> entityType, Level world) {
        super(entityType, world);
        lifeTicks = 75;
    }

    public DoomFireEntity(Level worldIn, double x, double y, double z, int warmup, LivingEntity casterIn, float damage) {
        this(DoomMobs.DOOMFIRE.get(), worldIn);
        warmupDelayTicks = warmup;
        setCaster(casterIn);
        this.setPos(x, y, z);
        this.damage = damage;
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, event -> PlayState.CONTINUE));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    public void setCaster(@Nullable LivingEntity owner) {
        casterUuid = owner == null ? null : owner.getUUID();
    }

    @Override
    protected void readAdditionalSaveData(ValueInput compound) {
        warmupDelayTicks = compound.getIntOr("Warmup", 0);
        compound.read("Owner", UUIDUtil.CODEC).ifPresent(uuid -> casterUuid = uuid);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput compound) {
        compound.putInt("Warmup", warmupDelayTicks);
        if (casterUuid != null)
            compound.store("Owner", UUIDUtil.CODEC, casterUuid);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        explode();
        super.remove(reason);
    }

    protected void explode() {
        level().getEntities(this, new AABB(blockPosition().above()).inflate(8)).forEach(this::doDamage);
    }

    private void doDamage(Entity target) {
        if (target instanceof LivingEntity) {
            if (target instanceof DemonEntity)
                return;

            target.setInvulnerableTime(0);
            target.hurtOrSimulate(damageSources().lava(), damage);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (--warmupDelayTicks < 0) {
            if (!sentSpikeEvent) {
                level().broadcastEntityEvent(this, (byte) 4);
                sentSpikeEvent = true;
            }

            if (--lifeTicks < 0)
                remove(RemovalReason.KILLED);
        }
        if (isAlive() && level().getBlockState(blockPosition().above()).isAir())
            level().setBlockAndUpdate(blockPosition().above(),
                    BaseFireBlock.getState(level(), blockPosition().above()));
        level().getEntities(this, new AABB(blockPosition().above()).inflate(1)).forEach(e -> {
            if (e.isAlive() && !(e instanceof DemonEntity)) {
                e.setRemainingFireTicks(60);
            }
        });
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource source, float amount) {
        if (source == damageSources().inWall() || source == damageSources().onFire() || source == damageSources().inFire())
            return false;
        return false;
    }

    @Override
    public boolean displayFireAnimation() {
        return false;
    }

}