package net.ardao.sillydoommod;

import mod.azure.doom.entities.DemonEntity;

import net.mcreator.sillydoommod.init.SillyDoomModModItems;
import net.mcreator.sillydoommod.init.SillyDoomModModSounds;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/**
 * Argent Tubes (hand-written, the two tube items themselves are MCreator elements ArgentTube / ArgentTubeFull).
 * <ul>
 * <li>An empty Argent Tube anywhere in a player's inventory fills when that player kills a demon. Energy = the demon's
 * max health, a tube holds {@link #CAPACITY}. A full tube turns into a Filled Argent Tube.</li>
 * <li>Energy is stored as item damage: the tube gets MAX_DAMAGE = CAPACITY + 1 and starts at DAMAGE = CAPACITY, so the
 * vanilla durability bar shows the fill level and the client model can switch textures by damage.</li>
 * <li>Crucibles (the user's MCreator crucibles, see {@link CrucibleSounds#CRUCIBLE_WEAPONS}, plus MCDoom's crucible,
 * dark lord crucible, marauder axe and sentinel hammer) use their durability as
 * argent charge. They never break (mixin CrucibleNoBreakMixin caps damage at max-1); at max-1 they are empty and only
 * deal 1 damage / mine slowly. Pressing the reload key (R) with a crucible in hand uses a Filled Argent Tube and gives
 * back an empty tube. Anvil repair with lava/obsidian is removed, Mending is ignored (CrucibleNoMendingMixin) and the
 * anvil refuses Mending books on crucibles.</li>
 * </ul>
 */
@EventBusSubscriber(modid = "silly_doom_mod")
public final class ArgentTubes {
	private ArgentTubes() {
	}

	/** Argent a tube holds. */
	public static final int CAPACITY = 1000;
	/** Energy per point of the demon's max health. */
	private static final float ENERGY_PER_HEALTH = 1.0F;

	/** MCreator mobs (and anything else) that count as demons besides MCDoom's DemonEntity subclasses. */
	public static final TagKey<EntityType<?>> DEMONS = TagKey.create(Registries.ENTITY_TYPE,
			Identifier.fromNamespaceAndPath("silly_doom_mod", "argent_demons"));

	// ---------------------------------------------------------------- helpers

	public static boolean isCrucible(ItemStack stack) {
		return !stack.isEmpty() && isCrucible(stack.getItem());
	}

	/** MCDoom's argent melee weapons (BaseSwordItem). They used to reload with Argent Energy / Argent Blocks. */
	private static final Set<String> MCDOOM_CRUCIBLES = Set.of("doom_cruciblesword", "darklordcrucible", "axe_marauder_open", "sentinelhammer");

	public static boolean isCrucible(Item item) {
		Identifier key = BuiltInRegistries.ITEM.getKey(item);
		return "silly_doom_mod".equals(key.getNamespace())
				&& (CrucibleSounds.CRUCIBLE_WEAPONS.contains(key.getPath()) || MCDOOM_CRUCIBLES.contains(key.getPath()));
	}

	/** Remaining argent charge of a crucible (0 = empty). */
	public static int charge(ItemStack crucible) {
		return Math.max(0, maxCharge(crucible) - crucible.getDamageValue());
	}

	public static int maxCharge(ItemStack crucible) {
		return crucible.getMaxDamage() - 1;
	}

	public static boolean isEmptyCrucible(ItemStack stack) {
		return isCrucible(stack) && stack.isDamageableItem() && charge(stack) <= 0;
	}

	private static boolean isTube(ItemStack stack) {
		return stack.is(SillyDoomModModItems.ARGENT_TUBE.get());
	}

	public static int tubeEnergy(ItemStack tube) {
		return Math.clamp(CAPACITY - tube.getDamageValue(), 0, CAPACITY);
	}

	private static void setTubeEnergy(ItemStack tube, int energy) {
		tube.setDamageValue(CAPACITY - Math.clamp(energy, 0, CAPACITY));
	}

	private static boolean isDemon(LivingEntity entity) {
		return entity instanceof DemonEntity || entity.getType().builtInRegistryHolder().is(DEMONS);
	}

	private static Component reloadKey() {
		return Component.keybind("key.doom.reload").withStyle(ChatFormatting.GOLD);
	}

	// ---------------------------------------------------------------- default components

	@SubscribeEvent
	public static void modifyComponents(ModifyDefaultComponentsEvent event) {
		// tube: durability bar = fill level, new tubes start empty
		event.modify(SillyDoomModModItems.ARGENT_TUBE.get(),
				(builder, context, item) -> builder.set(DataComponents.MAX_DAMAGE, CAPACITY + 1).set(DataComponents.DAMAGE, CAPACITY));
		// crucibles are refilled with tubes, not repaired with lava/obsidian in an anvil
		event.modifyMatching((item, components) -> isCrucible(item), (builder, context, item) -> builder.set(DataComponents.REPAIRABLE, null));
	}

	// ---------------------------------------------------------------- filling tubes

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onDemonDeath(LivingDeathEvent event) {
		LivingEntity victim = event.getEntity();
		if (victim.level().isClientSide() || !isDemon(victim))
			return;
		// Kill credit: the direct killer, or else the player who last hurt the demon (deaths from fire, fall,
		// grenades/explosions or other sources without an attacker used to give nothing).
		ServerPlayer player;
		if (event.getSource().getEntity() instanceof ServerPlayer killer)
			player = killer;
		else if (victim.getLastHurtByPlayer() instanceof ServerPlayer lastAttacker)
			player = lastAttacker;
		else
			return;
		int energy = Math.max(1, Math.round(victim.getMaxHealth() * ENERGY_PER_HEALTH));
		fillTubes(player, energy);
	}

	/** Pours argent into the player's tubes, the fullest tube first so tubes complete one by one. */
	public static void fillTubes(ServerPlayer player, int amount) {
		Inventory inventory = player.getInventory();
		List<Integer> slots = new ArrayList<>();
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			if (isTube(inventory.getItem(i)))
				slots.add(i);
		}
		if (slots.isEmpty())
			return;
		slots.sort(Comparator.comparingInt((Integer i) -> tubeEnergy(inventory.getItem(i))).reversed());

		int remaining = amount;
		int gained = 0;
		boolean completed = false;
		for (int slot : slots) {
			ItemStack tube = inventory.getItem(slot);
			int energy = tubeEnergy(tube);
			int add = Math.min(CAPACITY - energy, remaining);
			if (add <= 0)
				continue;
			energy += add;
			remaining -= add;
			gained += add;
			if (energy >= CAPACITY) {
				inventory.setItem(slot, new ItemStack(SillyDoomModModItems.ARGENT_TUBE_FULL.get()));
				completed = true;
			} else {
				setTubeEnergy(tube, energy);
			}
			if (remaining <= 0)
				break;
		}
		if (gained <= 0)
			return;
		if (completed) {
			player.sendOverlayMessage(Component.translatable("message.silly_doom_mod.argent_tube_filled").withStyle(ChatFormatting.GOLD));
			player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 0.6F, 1.6F);
		} else {
			player.sendOverlayMessage(Component.translatable("message.silly_doom_mod.argent_gain", gained).withStyle(ChatFormatting.GOLD));
			player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.8F, 0.7F);
		}
	}

	// ---------------------------------------------------------------- refilling crucibles

	/** Called from the reload packet (R) when the player holds a crucible. */
	public static void refillCrucible(ServerPlayer player) {
		ItemStack crucible = player.getMainHandItem();
		if (!isCrucible(crucible))
			return;
		if (crucible.getDamageValue() <= 0) {
			player.sendOverlayMessage(Component.translatable("message.silly_doom_mod.crucible.full").withStyle(ChatFormatting.GRAY));
			return;
		}
		if (!player.hasInfiniteMaterials()) {
			Inventory inventory = player.getInventory();
			int slot = -1;
			for (int i = 0; i < inventory.getContainerSize(); i++) {
				if (inventory.getItem(i).is(SillyDoomModModItems.ARGENT_TUBE_FULL.get())) {
					slot = i;
					break;
				}
			}
			if (slot < 0) {
				player.sendOverlayMessage(Component.translatable("message.silly_doom_mod.crucible.no_tube").withStyle(ChatFormatting.RED));
				return;
			}
			inventory.getItem(slot).shrink(1);
			inventory.placeItemBackInInventory(new ItemStack(SillyDoomModModItems.ARGENT_TUBE.get()), Prediction.SERVER_ONLY);
		}
		crucible.setDamageValue(0);
		player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SillyDoomModModSounds.CRUCIBLE_OPENING.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
		player.sendOverlayMessage(Component.translatable("message.silly_doom_mod.crucible.refilled").withStyle(ChatFormatting.GOLD));
	}

	// ---------------------------------------------------------------- empty crucibles

	@SubscribeEvent
	public static void onIncomingDamage(LivingIncomingDamageEvent event) {
		if (!(event.getSource().getDirectEntity() instanceof Player player) || event.getSource().getEntity() != player)
			return;
		if (!isEmptyCrucible(player.getMainHandItem()))
			return;
		event.setAmount(Math.min(event.getAmount(), 1.0F));
		if (player instanceof ServerPlayer serverPlayer)
			serverPlayer.sendOverlayMessage(Component.translatable("message.silly_doom_mod.crucible.empty", reloadKey()).withStyle(ChatFormatting.RED));
	}

	@SubscribeEvent
	public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (isEmptyCrucible(event.getEntity().getMainHandItem()))
			event.setNewSpeed(Math.min(event.getNewSpeed(), 1.0F));
	}

	// ---------------------------------------------------------------- no mending

	/** Mending does nothing on crucibles (CrucibleNoMendingMixin), so the anvil refuses to put it on them. */
	@SubscribeEvent
	public static void onAnvil(AnvilUpdateEvent event) {
		if (isCrucible(event.getLeft()) && hasMending(event.getRight()))
			event.setCanceled(true);
	}

	private static boolean hasMending(ItemStack stack) {
		for (var type : List.of(DataComponents.ENCHANTMENTS, DataComponents.STORED_ENCHANTMENTS)) {
			ItemEnchantments enchantments = stack.getOrDefault(type, ItemEnchantments.EMPTY);
			for (var holder : enchantments.keySet()) {
				if (holder.is(Enchantments.MENDING))
					return true;
			}
		}
		return false;
	}

	// ---------------------------------------------------------------- tooltips

	@SubscribeEvent
	public static void onTooltip(ItemTooltipEvent event) {
		ItemStack stack = event.getItemStack();
		List<Component> tooltip = event.getToolTip();
		if (isTube(stack)) {
			tooltip.add(1, Component.translatable("tooltip.silly_doom_mod.argent_tube.energy", tubeEnergy(stack), CAPACITY).withStyle(ChatFormatting.GOLD));
			tooltip.add(2, Component.translatable("tooltip.silly_doom_mod.argent_tube.hint").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
		} else if (stack.is(SillyDoomModModItems.ARGENT_TUBE_FULL.get())) {
			tooltip.add(1, Component.translatable("tooltip.silly_doom_mod.argent_tube.energy", CAPACITY, CAPACITY).withStyle(ChatFormatting.GOLD));
			tooltip.add(2, Component.translatable("tooltip.silly_doom_mod.argent_tube_full.hint", reloadKey()).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
		} else if (isCrucible(stack) && stack.isDamageableItem()) {
			int charge = charge(stack);
			tooltip.add(1, Component.translatable("tooltip.silly_doom_mod.crucible.charge", charge, maxCharge(stack))
					.withStyle(charge > 0 ? ChatFormatting.GOLD : ChatFormatting.DARK_GRAY));
			if (charge <= 0)
				tooltip.add(2, Component.translatable("tooltip.silly_doom_mod.crucible.empty", reloadKey()).withStyle(ChatFormatting.RED));
		}
	}
}
