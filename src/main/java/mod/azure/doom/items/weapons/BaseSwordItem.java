package mod.azure.doom.items.weapons;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import java.util.WeakHashMap;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.component.TooltipDisplay;
import mod.azure.doom.registry.DoomIds;
import commonnetwork.api.Network;
import mod.azure.azurelib.util.client.ClientUtils;
import mod.azure.doom.azcompat.GeoItem;
import mod.azure.doom.azcompat.AzureLibUtil;
import mod.azure.doom.azcompat.AnimatableInstanceCache;
import mod.azure.doom.azcompat.AnimatableManager;
import mod.azure.doom.azcompat.Animation;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.RawAnimation;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.client.render.weapons.MeleeRender;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.entities.tierboss.*;
import mod.azure.doom.helper.CommonUtils;
import mod.azure.doom.items.enums.MeleeWeaponEnum;
import mod.azure.doom.network.ReloadMeleePacket;
import mod.azure.doom.registry.DoomItems;
import mod.azure.doom.registry.DoomSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public abstract class BaseSwordItem extends Item implements GeoItem {
    private final Map<UUID, String> lastAnimation = new WeakHashMap<>();
    private static final String controller = "controller";
    protected final MeleeWeaponEnum meleeWeaponEnum;
    private final AnimatableInstanceCache cache = AzureLibUtil.createInstanceCache(this);

    protected BaseSwordItem(MeleeWeaponEnum meleeWeaponEnum, int maxUses) {
        super(DoomIds.itemProps().sword(ToolMaterial.NETHERITE, 3.0F, -2.4F).durability(maxUses + 1));
        this.meleeWeaponEnum = meleeWeaponEnum;
    }

    public static void reload(Player user, InteractionHand hand) {
        if (user.getItemInHand(hand).getItem() instanceof BaseSwordItem swordItem) {
            while (!user.isCreative() && user.getItemInHand(
                    hand).getDamageValue() != 0 && user.getInventory().countItem(swordItem.getAmmoType()) > 0) {
                CommonUtils.removeAmmo(swordItem.getAmmoType(), user);
                user.getCooldowns().addCooldown(user.getItemInHand(hand), 5);
                user.getItemInHand(hand).hurtAndBreak(-5, user, user.getEquipmentSlotForItem(user.getItemInHand(hand)));
                user.getItemInHand(hand).setPopTime(3);
            }
        }
    }

    public MeleeWeaponEnum getmeleeWeaponEnum() {
        return this.meleeWeaponEnum;
    }

    public Item getAmmoType() {
        switch (this.getmeleeWeaponEnum()) {
            case CHAINSAW, CHAINSAW_64, ETERNAL_CHAINSAW -> {
                return DoomItems.GAS_BARREL.get();
            }
            case MARAUDER_AXE, DARK_CRUCIBLE, CRUCIBLE -> {
                return DoomItems.ARGENT_BLOCK.get();
            }
            default -> {
                return DoomItems.ARGENT_ENERGY.get();
            }
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
        final boolean selected = entity instanceof LivingEntity holder && holder.getMainHandItem() == stack;
        if (!(entity instanceof Player playerentity))
            return;
        // AzureLib 4 restarts an animation every time it is sent, so only send when the wanted one changes
        String wanted = null;
        if (this.meleeWeaponEnum == MeleeWeaponEnum.CRUCIBLE || this.meleeWeaponEnum == MeleeWeaponEnum.DARK_CRUCIBLE)
            wanted = playerentity.getMainHandItem().is(this) && selected ? "open" : "close";
        if (this.meleeWeaponEnum == MeleeWeaponEnum.ETERNAL_CHAINSAW)
            wanted = "running";
        if (wanted != null && !wanted.equals(lastAnimation.put(playerentity.getUUID(), wanted)))
            triggerAnim(playerentity, stack, controller, wanted);
    }

    @Override
    public void hurtEnemy(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity livingEntity) {
        if (livingEntity instanceof Player playerentity && stack.getDamageValue() < stack.getMaxDamage() - 1 && playerentity.getMainHandItem().getItem() instanceof BaseSwordItem swordItem) {
            final var aabb = new AABB(playerentity.blockPosition().above()).inflate(5D, 5D, 5D);
            playerentity.level().getEntities(playerentity, aabb).forEach(e -> doDamage(stack, playerentity, e));
            if (swordItem.getmeleeWeaponEnum() == MeleeWeaponEnum.CHAINSAW || swordItem.getmeleeWeaponEnum() == MeleeWeaponEnum.CHAINSAW_64 || swordItem.getmeleeWeaponEnum() == MeleeWeaponEnum.ETERNAL_CHAINSAW) {
                playerentity.level().getEntities(playerentity, aabb).forEach(e -> doDeathCheck(playerentity, e, stack));
                playerentity.level().getEntities(playerentity, aabb).forEach(this::addParticle);
            }
            // MCDoom bug: -5 refilled the weapon on every hit, so it never ran out. Argent weapons now spend charge
            // (vanilla: 1 per hit) and are refilled with Filled Argent Tubes (silly_doom_mod ArgentTubes).
            if (!net.ardao.sillydoommod.ArgentTubes.isCrucible(stack))
                stack.hurtAndBreak(-5, playerentity, playerentity.getEquipmentSlotForItem(stack));
            if (swordItem.getmeleeWeaponEnum() == MeleeWeaponEnum.SENTINEL_HAMMER) {
                final var aoeEntity = new AreaEffectCloud(playerentity.level(), playerentity.getX(),
                        playerentity.getY(), playerentity.getZ());
                aoeEntity.setCustomParticle(ParticleTypes.CRIT);
                aoeEntity.setRadius(5.0F);
                aoeEntity.setDuration(20);
                aoeEntity.setPos(playerentity.getX(), playerentity.getY(), playerentity.getZ());
                playerentity.level().addFreshEntity(aoeEntity);
            }
        }
    }

    private void doDamage(ItemStack stack, LivingEntity user, Entity target) {
        if (target instanceof LivingEntity livingEntity) {
            target.setInvulnerableTime(0);
            switch (getmeleeWeaponEnum()) {
                case CHAINSAW, CHAINSAW_64, ETERNAL_CHAINSAW -> {
                    target.hurtOrSimulate(user.damageSources().playerAttack((Player) user), MCDoom.config.chainsaw_damage);
                    user.level().playSound(null, user.getX(), user.getY(), user.getZ(),
                            DoomSounds.CHAINSAW_ATTACKING.get(), SoundSource.PLAYERS, 0.3F,
                            1.0F / (user.level().getRandom().nextFloat() * 0.4F + 1.2F) + 0.25F * 0.5F);
                }
                case MARAUDER_AXE -> target.hurtOrSimulate(user.damageSources().playerAttack((Player) user),
                        target instanceof ArchMakyrEntity || target instanceof GladiatorEntity || target instanceof IconofsinEntity || target instanceof MotherDemonEntity || target instanceof SpiderMastermindEntity ? MCDoom.config.marauder_axe_item_damage / 10F : MCDoom.config.marauder_axe_item_damage);
                case DARK_CRUCIBLE -> target.hurtOrSimulate(user.damageSources().playerAttack((Player) user),
                        target instanceof ArchMakyrEntity || target instanceof GladiatorEntity || target instanceof IconofsinEntity || target instanceof MotherDemonEntity || target instanceof SpiderMastermindEntity ? MCDoom.config.darkcrucible_damage / 10F : MCDoom.config.darkcrucible_damage);
                case SENTINEL_HAMMER -> {
                    livingEntity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 1000, 2));
                    target.hurtOrSimulate(user.damageSources().playerAttack((Player) user), MCDoom.config.sentinelhammer_damage);
                }
                case CRUCIBLE -> target.hurtOrSimulate(user.damageSources().playerAttack((Player) user),
                        target instanceof ArchMakyrEntity || target instanceof GladiatorEntity || target instanceof IconofsinEntity || target instanceof MotherDemonEntity || target instanceof SpiderMastermindEntity ? MCDoom.config.crucible_damage / 10F : MCDoom.config.crucible_damage);
            }
        }
    }

    private void doDeathCheck(LivingEntity user, Entity target, ItemStack stack) {
        final var givenList = Arrays.asList(DoomItems.CHAINGUN_BULLETS.get(),
                DoomItems.SHOTGUN_SHELLS.get(), DoomItems.ARGENT_BOLT.get(),
                DoomItems.ENERGY_CELLS.get(), DoomItems.ROCKET.get());
        if (target instanceof DemonEntity && ((LivingEntity) target).isDeadOrDying() && user instanceof Player playerentity && stack.getDamageValue() < stack.getMaxDamage() - 1 && !playerentity.getCooldowns().isOnCooldown(
                stack)) for (@SuppressWarnings("unused") final var i = 0; i < 5; ) {
            final var randomIndex = user.getRandom().nextInt(givenList.size());
            final var randomElement = givenList.get(randomIndex);
            if (target.level() instanceof ServerLevel serverLevel)
                target.spawnAtLocation(serverLevel, randomElement);
            break;
        }
    }

    private void addParticle(Entity target) {
        if (target instanceof LivingEntity)
            target.level().addParticle(ParticleTypes.CRIMSON_SPORE, target.getRandomX(0.5D), target.getRandomY(),
                    target.getRandomZ(0.5D), 0.0D, 0D, 0D);
    }

    @Override
    public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity entity) {
        return 72000;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        if (this.getmeleeWeaponEnum() == MeleeWeaponEnum.CHAINSAW || this.getmeleeWeaponEnum() == MeleeWeaponEnum.CHAINSAW_64 || this.getmeleeWeaponEnum() == MeleeWeaponEnum.ETERNAL_CHAINSAW) {
            list.accept(Component.translatable(
                    "Fuel: " + (itemStack.getMaxDamage() - itemStack.getDamageValue() - 1) + " / " + (itemStack.getMaxDamage() - 1)).withStyle(
                    ChatFormatting.ITALIC));
        }
        if (this.getmeleeWeaponEnum() == MeleeWeaponEnum.DARK_CRUCIBLE || this.getmeleeWeaponEnum() == MeleeWeaponEnum.CRUCIBLE)
            list.accept(Component.translatable("doom.crucible_sword.text").withStyle(ChatFormatting.RED).withStyle(
                    ChatFormatting.ITALIC));
        if (this.getmeleeWeaponEnum() == MeleeWeaponEnum.MARAUDER_AXE) {
            list.accept(Component.translatable("doom.marauder_axe1.text").withStyle(ChatFormatting.RED).withStyle(
                    ChatFormatting.ITALIC));
            list.accept(Component.translatable("doom.marauder_axe2.text").withStyle(ChatFormatting.RED).withStyle(
                    ChatFormatting.ITALIC));
            list.accept(Component.translatable("doom.marauder_axe3.text").withStyle(ChatFormatting.RED).withStyle(
                    ChatFormatting.ITALIC));
        }
        // argent weapons show "Argent charge" from silly_doom_mod ArgentTubes instead of "Ammo"
        if ((this.getmeleeWeaponEnum() == MeleeWeaponEnum.SENTINEL_HAMMER || this.getmeleeWeaponEnum() == MeleeWeaponEnum.DARK_CRUCIBLE || this.getmeleeWeaponEnum() == MeleeWeaponEnum.CRUCIBLE || this.getmeleeWeaponEnum() == MeleeWeaponEnum.MARAUDER_AXE)
                && !net.ardao.sillydoommod.ArgentTubes.isCrucible(itemStack)) {
            list.accept(Component.translatable(
                    "Ammo: " + (itemStack.getMaxDamage() - itemStack.getDamageValue() - 1) + " / " + (itemStack.getMaxDamage() - 1)).withStyle(
                    ChatFormatting.ITALIC));
        }
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(
                new AnimationController<>(this, BaseSwordItem.controller, event -> PlayState.CONTINUE).triggerableAnim(
                        "open", RawAnimation.begin().thenPlay("opening").thenLoop("open")).triggerableAnim("close",
                        RawAnimation.begin().thenPlayAndHold("closed")).triggerableAnim("running",
                        RawAnimation.begin().then("running", Animation.LoopType.LOOP)));
    }

}
