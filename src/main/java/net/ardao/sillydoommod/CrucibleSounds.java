package net.ardao.sillydoommod;

import net.mcreator.sillydoommod.init.SillyDoomModModSounds;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;

import java.util.Set;

/**
 * Crucible weapon sounds (hand-written, not an MCreator element).
 * crucible_opening plays when a crucible weapon is taken into the main hand, crucible_hit when a player hits with one.
 * MCDoom's own crucibles (doom_cruciblesword, darklordcrucible) already play MCDoom hit sounds, so they only get the
 * opening sound.
 */
@EventBusSubscriber(modid = "silly_doom_mod")
public final class CrucibleSounds {
	private CrucibleSounds() {
	}

	/** Crucible weapons with opening + hit sound: the user's MCreator ones (incl. pickaxe, guitar, Argent Chainsaw,
	 *  Sentinel Hammer, Maraduer Axe) and MCDoom's Sentinel Hammer + Marauder Argent Axe (no hit sound of their own). */
	static final Set<String> CRUCIBLE_WEAPONS = Set.of(
			"cruciblesword", "cruciblemini", "crucibleminimum", "crucibleaxe", "combataxe", "crucible_2016",
			"darkcrucible", "crucibleblade", "crucible_chain_saw", "crucible_halmerd", "minihalmerd",
			"chainswa", "sentiel_hammer", "maraduer_axe", "cruciblepickaxe", "crucible_guitar",
			"sentinelhammer", "axe_marauder_open");

	/** MCDoom area attacks hurt many mobs in one swing: one hit sound per player per tick. */
	private static final java.util.Map<java.util.UUID, Long> LAST_HIT = new java.util.WeakHashMap<>();

	/** MCDoom crucibles: opening sound only (they have their own hit sounds). */
	static final Set<String> OPENING_ONLY = Set.of("doom_cruciblesword", "darklordcrucible");

	private static String id(ItemStack stack) {
		if (stack.isEmpty())
			return "";
		Identifier key = BuiltInRegistries.ITEM.getKey(stack.getItem());
		return "silly_doom_mod".equals(key.getNamespace()) ? key.getPath() : "";
	}

	private static void play(Entity at, SoundEvent sound) {
		at.level().playSound(null, at.getX(), at.getY(), at.getZ(), sound, SoundSource.PLAYERS, 1.0F, 1.0F);
	}

	@SubscribeEvent
	public static void onEquip(LivingEquipmentChangeEvent event) {
		if (event.getSlot() != EquipmentSlot.MAINHAND || event.getEntity().level().isClientSide())
			return;
		String to = id(event.getTo());
		if (!CRUCIBLE_WEAPONS.contains(to) && !OPENING_ONLY.contains(to))
			return;
		// only when a different item comes into the hand, not when the same weapon just loses durability
		if (ItemStack.isSameItem(event.getFrom(), event.getTo()))
			return;
		play(event.getEntity(), SillyDoomModModSounds.CRUCIBLE_OPENING.get());
	}

	@SubscribeEvent
	public static void onHit(LivingDamageEvent.Post event) {
		if (event.getEntity().level().isClientSide())
			return;
		// direct melee hit by a player (not arrows or other projectiles)
		if (!(event.getSource().getDirectEntity() instanceof Player player) || event.getSource().getEntity() != player)
			return;
		ItemStack held = player.getMainHandItem();
		// an empty crucible (no argent charge, see ArgentTubes) hits silently
		if (CRUCIBLE_WEAPONS.contains(id(held)) && !ArgentTubes.isEmptyCrucible(held)) {
			long now = player.level().getGameTime();
			Long last = LAST_HIT.put(player.getUUID(), now);
			if (last == null || last != now)
				play(event.getEntity(), SillyDoomModModSounds.CRUCIBLE_HIT.get());
		}
	}
}
