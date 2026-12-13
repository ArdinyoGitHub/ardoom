/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sillydoommod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.sillydoommod.SillyDoomModMod;

public class SillyDoomModModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SillyDoomModMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LQDM = REGISTRY.register("lqdm",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.silly_doom_mod.lqdm")).icon(() -> new ItemStack(SillyDoomModModItems.CRUCIBLE_2016.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SillyDoomModModItems.ASSOULT_AMMO.get());
				tabData.accept(SillyDoomModModItems.BFGAMMO_1.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEHANDLE.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLESHARD.get());
				tabData.accept(SillyDoomModModItems.FIRE.get());
				tabData.accept(SillyDoomModModItems.OBSIDIANSHARD.get());
				tabData.accept(SillyDoomModModItems.REINFORCED_GLASS.get());
				tabData.accept(SillyDoomModModItems.SUIT_PARTS.get());
				tabData.accept(SillyDoomModModItems.DEMON_MEAT.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLESWORD.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEMINI.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEAXE.get());
				tabData.accept(SillyDoomModModItems.COMBATAXE.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEPICKAXE.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEMINIMUM.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLE_CHAIN_SAW.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLEBLADE.get());
				tabData.accept(SillyDoomModModItems.SENTIEL_HAMMER.get());
				tabData.accept(SillyDoomModModItems.DOOM_BLADE.get());
				tabData.accept(SillyDoomModModItems.CHAINSWA.get());
				tabData.accept(SillyDoomModModItems.CHAINSAW.get());
				tabData.accept(SillyDoomModModItems.MARADUER_AXE.get());
				tabData.accept(SillyDoomModModItems.LFD.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLE_2016.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLE_GUITAR.get());
				tabData.accept(SillyDoomModModItems.HELL_GUITAR.get());
				tabData.accept(SillyDoomModModItems.SLAYER_TECH_GUITAR.get());
				tabData.accept(SillyDoomModModItems.CULTIST_GUITAR.get());
				tabData.accept(SillyDoomModModItems.MAYKR_GUITAR.get());
				tabData.accept(SillyDoomModModItems.ANCIENT_SENTINEL_GUITAR.get());
				tabData.accept(SillyDoomModModItems.CRUCIBLE_HALMERD.get());
				tabData.accept(SillyDoomModModItems.MINIHALMERD.get());
				tabData.accept(SillyDoomModModItems.CLASSIC_DOOM_MARINE_ARMOR_HELMET.get());
				tabData.accept(SillyDoomModModItems.CLASSIC_DOOM_MARINE_ARMOR_CHESTPLATE.get());
				tabData.accept(SillyDoomModModItems.CLASSIC_DOOM_MARINE_ARMOR_LEGGINGS.get());
				tabData.accept(SillyDoomModModItems.CLASSIC_DOOM_MARINE_ARMOR_BOOTS.get());
				tabData.accept(SillyDoomModModItems.DOOM_ARMOR_HELMET.get());
				tabData.accept(SillyDoomModModItems.DOOM_ARMOR_CHESTPLATE.get());
				tabData.accept(SillyDoomModModItems.DOOM_ARMOR_LEGGINGS.get());
				tabData.accept(SillyDoomModModItems.DOOM_ARMOR_BOOTS.get());
				tabData.accept(SillyDoomModModItems.MIDNIGHT_ARMOR_HELMET.get());
				tabData.accept(SillyDoomModModItems.MIDNIGHT_ARMOR_CHESTPLATE.get());
				tabData.accept(SillyDoomModModItems.MIDNIGHT_ARMOR_LEGGINGS.get());
				tabData.accept(SillyDoomModModItems.MIDNIGHT_ARMOR_BOOTS.get());
				tabData.accept(SillyDoomModModItems.PRAETOR_CRIMSON_HELMET.get());
				tabData.accept(SillyDoomModModItems.PRAETOR_CRIMSON_CHESTPLATE.get());
				tabData.accept(SillyDoomModModItems.PRAETOR_CRIMSON_LEGGINGS.get());
				tabData.accept(SillyDoomModModItems.PRAETOR_CRIMSON_BOOTS.get());
				tabData.accept(SillyDoomModModItems.IMP_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.SOLDIER_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.HELL_KNIGHT_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.BARON_OF_HELL_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.ZOMBIE_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.MECHA_ZOMBIE_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModItems.MARAUDER_SPAWN_EGG.get());
				tabData.accept(SillyDoomModModBlocks.DOOM_ORE.get().asItem());
				tabData.accept(SillyDoomModModBlocks.SUITORE.get().asItem());
				tabData.accept(SillyDoomModModItems.ARGENT_TUBE.get());
				tabData.accept(SillyDoomModModItems.ARGENT_TUBE_FULL.get());
			}).withSearchBar().build());
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LQDM_MUSIC_DISCS = REGISTRY.register("lqdm_music_discs",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.silly_doom_mod.lqdm_music_discs")).icon(() -> new ItemStack(SillyDoomModModItems.ATDOOMSGATE_2.get())).displayItems((parameters, tabData) -> {
				tabData.accept(SillyDoomModModItems.MEATHOOK.get());
				tabData.accept(SillyDoomModModItems.ATDOOMSGATE.get());
				tabData.accept(SillyDoomModModItems.ATDOOMSGATE_2.get());
				tabData.accept(SillyDoomModModItems.BFGDIVISON.get());
				tabData.accept(SillyDoomModModItems.TTOTFIY.get());
			}).withSearchBar().withTabsBefore(LQDM.getId()).build());
}