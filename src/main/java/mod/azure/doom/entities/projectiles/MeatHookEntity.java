package mod.azure.doom.entities.projectiles;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import mod.azure.doom.azcompat.GeoEntity;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager.ControllerRegistrar;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.DoomBoss;
import mod.azure.doom.helper.PlayerProperties;
import mod.azure.doom.items.enums.GunTypeEnum;
import mod.azure.doom.items.weapons.DoomBaseItem;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class MeatHookEntity extends AbstractArrow implements GeoEntity {
    public static final EntityDataAccessor<Float> FORCED_YAW = SynchedEntityData.defineId(MeatHookEntity.class,
            EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> HOOKED_ENTITY_ID = SynchedEntityData.defineId(MeatHookEntity.class,
            EntityDataSerializers.INT);
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);
    private double maxRange = 0D;
    private double maxSpeed = 0D;
    private boolean isPulling = false;
    private Entity hookedEntity;
    private ItemStack stack;
    private int attachTimer = 0;

    public static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(MeatHookEntity.class,
            EntityDataSerializers.INT);

    public MeatHookEntity(EntityType<? extends AbstractArrow> type, Player owner, Level world) {
        super(type, world);
        setNoGravity(true);
        setBaseDamage(0);
    }

    public MeatHookEntity(Level world, LivingEntity owner) {
        super(DoomMobs.MEATHOOOK_ENTITY.get(), world);
        // start at the shooter like vanilla projectiles; otherwise the spawn packet places it at 0,0,0
        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        setNoGravity(true);
        setBaseDamage(0);
    }

    public MeatHookEntity(Level world, double x, double y, double z) {
        super(DoomMobs.MEATHOOOK_ENTITY.get(),world);
        setNoGravity(true);
        setBaseDamage(0);
    }

    public MeatHookEntity(Level world) {
        super(DoomMobs.MEATHOOOK_ENTITY.get(), world);
        setNoGravity(true);
        setBaseDamage(0);
    }

    public MeatHookEntity(EntityType<? extends AbstractArrow> entityType, Level world) {
        super(entityType, world);
        pickup = Pickup.DISALLOWED;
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
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HOOKED_ENTITY_ID, 0);
        builder.define(FORCED_YAW, 0f);
        builder.define(VARIANT, 0);
    }

    public Integer getVariant() {
        return this.entityData.get(VARIANT);
    }

    public void setVariant(Integer variant) {
        this.entityData.set(VARIANT, variant);
    }

    @Override
    public void tick() {
        super.tick();
        this.setNoGravity(true);
        if (this.tickCount >= 40 && !this.isPassenger()) if (this.level() instanceof ServerLevel killLevel) this.kill(killLevel);
        if (!this.level().isClientSide()) this.attachTimer++;
        if (this.getVariant() == 0) {
            this.doMeatHook();
        }
        if (this.getVariant() == 1 && getOwner() instanceof final Player owner) {
            this.doMicrowaveBeam(owner);
            if (this.level().isClientSide() && this.getOwner() instanceof Player) this.renderParticles();
        }
    }

    private long lastUpdateTime = 0L;

    private void renderParticles() {
        var bodyYawToRads = Math.toRadians(Objects.requireNonNull((LivingEntity) getOwner()).yBodyRot);
        var radius = MCDoom.config.enable_noncenter ? -0.15D : 0.0D + 5;
        var playerX = getOwner().getX() + radius * Math.cos(bodyYawToRads);
        var playerY = getOwner().getY(0.8);
        var playerZ = getOwner().getZ() + radius * Math.sin(bodyYawToRads);

        // Calculate arrow direction
        var lookVector = getOwner().getLookAngle();
        double arrowX = playerX + lookVector.x * 10; // Adjust distance as needed
        double arrowY = playerY + lookVector.y * 10; // Adjust distance as needed
        double arrowZ = playerZ + lookVector.z * 10; // Adjust distance as needed

        // Calculate direction vector between player and arrow
        double directionX = arrowX - playerX;
        double directionY = arrowY - playerY;
        double directionZ = arrowZ - playerZ;

        // Calculate step values for particle interpolation
        double stepX = directionX / 15; // 10 particles between player and arrow
        double stepY = directionY / 15;
        double stepZ = directionZ / 15;

        // Spawn custom particles between player and arrow position
        for (int i = 0; i < 20; i++) {
            double offsetX = this.level().getRandom().nextDouble() * 0.2 - 0.1; // Randomize X offset
            double offsetY = this.level().getRandom().nextDouble() * 0.2 - 0.1; // Randomize Y offset
            double offsetZ = this.level().getRandom().nextDouble() * 0.2 - 0.1; // Randomize Z offset

            double particleX = playerX + stepX * i + offsetX;
            double particleY = playerY + stepY * i + offsetY;
            double particleZ = playerZ + stepZ * i + offsetZ;

            this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, particleX, particleY, particleZ, 0, 0, 0);
            this.level().addParticle(ParticleTypes.DOLPHIN, particleX, particleY, particleZ, 0, 0, 0);
        }
    }

    private void doMeatHook() {
        if (this.tickCount % 16 == 2)
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.CHAIN_PLACE,
                    SoundSource.PLAYERS, 0.5F, 1.0F);
        if (getOwner() instanceof final Player owner) {
            setYRot(entityData.get(FORCED_YAW));

            if (isPulling && tickCount % 2 == 0)
                level().playSound(null, getOwner().blockPosition(), SoundEvents.CHAIN_PLACE, SoundSource.PLAYERS, 1F,
                        1F);

            if (!level().isClientSide()) {
                if (owner.isDeadOrDying() || !((PlayerProperties) owner).hasMeatHook() || owner.distanceTo(
                        this) > maxRange) if (level() instanceof ServerLevel killLevel) kill(killLevel);

                if (hookedEntity != null) {
                    if (hookedEntity.isRemoved()) {
                        hookedEntity = null;
                        onClientRemoval();
                    } else this.setPos(hookedEntity.getX(), hookedEntity.getY(0.8D), hookedEntity.getZ());
                }

                if (owner.getMainHandItem() == stack && isPulling) {
                    Entity target = owner;
                    Entity origin = this;

                    if (owner.isScoping() && hookedEntity != null) {
                        target = hookedEntity;
                        origin = owner;
                    }
                    final var pullSpeed = 0.75D;
                    final var distance = origin.position().subtract(
                            target.position().add(0, target.getBbHeight() / 2, 0));
                    var motion = distance.normalize().scale(pullSpeed * distance.length() / 6D);

                    if (Math.abs(distance.y) < 0.01D) {
                        motion = new Vec3(motion.x, 0, motion.z);
                        if (level() instanceof ServerLevel killLevel) kill(killLevel);
                    }
                    if (new Vec3(distance.x, 0, distance.z).length() < new Vec3(target.getBbWidth() / 2, 0,
                            target.getBbWidth() / 2).length() / 1.4) {
                        motion = new Vec3(motion.x, motion.y, motion.z);
                        if (level() instanceof ServerLevel killLevel) kill(killLevel);
                    }
                    target.fallDistance = 0;
                    target.setDeltaMovement(motion);
                    target.needsSync = true;
                }
            }
        }
    }

    private void doMicrowaveBeam(Player owner) {
        var currentTime = System.currentTimeMillis();
        // Check if enough time has elapsed since the last update
        if (currentTime - lastUpdateTime >= 300L) {
            lastUpdateTime = currentTime;
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                    DoomSounds.MICROWAVE_BEAM.get(), SoundSource.PLAYERS, 0.5F, 1.0F);
        }
        setYRot(entityData.get(FORCED_YAW));
        if (!(hookedEntity instanceof LivingEntity)) return;
        if (!level().isClientSide()) {
            if (owner.isDeadOrDying() || !((PlayerProperties) owner).hasMeatHook() || owner.distanceTo(this) > maxRange)
                if (level() instanceof ServerLevel killLevel) kill(killLevel);

            if (hookedEntity != null) {
                if (hookedEntity.isRemoved()) {
                    hookedEntity = null;
                    onClientRemoval();
                } else if (!(hookedEntity instanceof Player) && !(hookedEntity instanceof DoomBoss)) {
                    this.attachTimer++;
                    this.startRiding(hookedEntity);
                    for (var i = 0; i < 2; ++i) {
                        hookedEntity.level().addParticle(ParticleTypes.ELECTRIC_SPARK, hookedEntity.getRandomX(0.5D),
                                hookedEntity.getRandomY() - 0.25D, hookedEntity.getRandomZ(0.5D),
                                (((LivingEntity) hookedEntity).getRandom().nextDouble() - 0.5D) * 2.0D,
                                -((LivingEntity) hookedEntity).getRandom().nextDouble(),
                                (((LivingEntity) hookedEntity).getRandom().nextDouble() - 0.5D) * 2.0D);
                    }
                    hookedEntity.setGlowingTag(true);
                    hookedEntity.setDeltaMovement(0, 0, 0);
                    hookedEntity.setIsInPowderSnow(true);
                }
            }
        }
        if (hookedEntity != null && this.attachTimer >= (((LivingEntity) hookedEntity).getHealth()) && this.getVariant() == 1) {
            this.explode(hookedEntity);
            if (owner.getUseItem().getItem() instanceof DoomBaseItem gun && gun.getGunTypeEnum() == GunTypeEnum.PLAMSA)
                owner.getMainHandItem().hurtAndBreak((int) (((LivingEntity) hookedEntity).getMaxHealth() * 0.5), owner, owner.getEquipmentSlotForItem(owner.getMainHandItem()));
            if (!level().isClientSide()) {
                ((PlayerProperties) owner).setHasMeatHook(false);
            }
            this.remove(RemovalReason.DISCARDED);
        }
    }

    protected void explode(Entity entity) {
        if (entity instanceof LivingEntity livingEntity)
            livingEntity.hurtOrSimulate(damageSources().playerAttack((Player) this.getOwner()), Float.MAX_VALUE);
        var areaeffectcloudentity = new AreaEffectCloud(this.level(), this.getX(), this.getY(), this.getZ());
        areaeffectcloudentity.setCustomParticle(ParticleTypes.ELECTRIC_SPARK);
        areaeffectcloudentity.setRadius(3);
        areaeffectcloudentity.setDuration(1);
        areaeffectcloudentity.setPos(this.getX(), this.getY(), this.getZ());
        this.level().addFreshEntity(areaeffectcloudentity);
        level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS,
                1.0F, 1.5F);
    }

    @Override
    public void kill(ServerLevel level) {
        if (!level().isClientSide() && getOwner() instanceof final Player owner) {
            ((PlayerProperties) owner).setHasMeatHook(false);
            owner.setNoGravity(false);
        }

        super.kill(level);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        return true;
    }

    @Override
    public boolean canTeleport(@NotNull Level oldLevel, @NotNull Level newLevel) {
        return false;
    }

    @Override
    protected @NotNull ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        isPulling = true;
        if (this.getVariant() == 1) if (this.level() instanceof ServerLevel killLevel) this.kill(killLevel);
        if (!level().isClientSide() && getOwner() instanceof final Player owner && hookedEntity == null && this.getVariant() == 0) {
            owner.setNoGravity(true);
        }
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        if (!level().isClientSide() && getOwner() instanceof final Player owner && entityHitResult.getEntity() != owner && (entityHitResult.getEntity() instanceof LivingEntity || entityHitResult.getEntity() instanceof EnderDragonPart) && hookedEntity == null) {
            hookedEntity = entityHitResult.getEntity();
            entityData.set(HOOKED_ENTITY_ID, hookedEntity.getId() + 1);
            isPulling = true;
        }
    }

    @Override
    public void readAdditionalSaveData(ValueInput tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(FORCED_YAW, tag.getFloatOr("ForcedYaw", 0F));

        maxRange = tag.getDoubleOr("maxRange", 0D);
        maxSpeed = tag.getDoubleOr("maxSpeed", 0D);
        isPulling = tag.getBooleanOr("isPulling", false);
        stack = tag.read("hookshotItem", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);

        if (level().getEntity(tag.getIntOr("owner", 0)) instanceof final Player owner) setOwner(owner);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("ForcedYaw", entityData.get(FORCED_YAW));
        tag.putDouble("maxRange", maxRange);
        tag.putDouble("maxSpeed", maxSpeed);
        tag.putBoolean("isPulling", isPulling);
        tag.store("hookshotItem", ItemStack.OPTIONAL_CODEC, stack);

        if (getOwner() instanceof final Player owner) tag.putInt("owner", owner.getId());
    }

    public void setProperties(ItemStack stack, double maxRange, double maxVelocity, float pitch, float yaw, float roll, float modifierZ) {
        final var f = 0.017453292F;
        final var x = -Mth.sin(yaw * f) * Mth.cos(pitch * f);
        final var y = -Mth.sin((pitch + roll) * f);
        final var z = Mth.cos(yaw * f) * Mth.cos(pitch * f);
        shoot(x, y, z, modifierZ, 0);

        this.stack = stack;
        this.maxRange = maxRange;
        maxSpeed = maxVelocity;
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return Items.AIR.getDefaultInstance();
    }
}