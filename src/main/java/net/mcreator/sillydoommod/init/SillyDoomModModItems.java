/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sillydoommod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.sillydoommod.item.*;
import net.mcreator.sillydoommod.SillyDoomModMod;

import java.util.function.Function;

public class SillyDoomModModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SillyDoomModMod.MODID);
	public static final DeferredItem<Item> ASSOULT_AMMO;
	public static final DeferredItem<Item> BFGAMMO_1;
	public static final DeferredItem<Item> CRUCIBLEHANDLE;
	public static final DeferredItem<Item> CRUCIBLESHARD;
	public static final DeferredItem<Item> FIRE;
	public static final DeferredItem<Item> OBSIDIANSHARD;
	public static final DeferredItem<Item> REINFORCED_GLASS;
	public static final DeferredItem<Item> SUIT_PARTS;
	public static final DeferredItem<Item> DEMON_MEAT;
	public static final DeferredItem<Item> MEATHOOK;
	public static final DeferredItem<Item> ATDOOMSGATE;
	public static final DeferredItem<Item> ATDOOMSGATE_2;
	public static final DeferredItem<Item> BFGDIVISON;
	public static final DeferredItem<Item> TTOTFIY;
	public static final DeferredItem<Item> CRUCIBLESWORD;
	public static final DeferredItem<Item> CRUCIBLEMINI;
	public static final DeferredItem<Item> CRUCIBLEAXE;
	public static final DeferredItem<Item> COMBATAXE;
	public static final DeferredItem<Item> CRUCIBLEPICKAXE;
	public static final DeferredItem<Item> CRUCIBLEMINIMUM;
	public static final DeferredItem<Item> CRUCIBLE_CHAIN_SAW;
	public static final DeferredItem<Item> CRUCIBLEBLADE;
	public static final DeferredItem<Item> SENTIEL_HAMMER;
	public static final DeferredItem<Item> DOOM_BLADE;
	public static final DeferredItem<Item> CHAINSWA;
	public static final DeferredItem<Item> CHAINSAW;
	public static final DeferredItem<Item> MARADUER_AXE;
	public static final DeferredItem<Item> LFD;
	public static final DeferredItem<Item> CRUCIBLE_2016;
	public static final DeferredItem<Item> CRUCIBLE_GUITAR;
	public static final DeferredItem<Item> HELL_GUITAR;
	public static final DeferredItem<Item> SLAYER_TECH_GUITAR;
	public static final DeferredItem<Item> CULTIST_GUITAR;
	public static final DeferredItem<Item> MAYKR_GUITAR;
	public static final DeferredItem<Item> ANCIENT_SENTINEL_GUITAR;
	public static final DeferredItem<Item> CRUCIBLE_HALMERD;
	public static final DeferredItem<Item> MINIHALMERD;
	public static final DeferredItem<Item> ETERNAL_PISTOL;
	public static final DeferredItem<Item> TOXIC_SHOOTER;
	public static final DeferredItem<Item> CLASSIC_DOOM_MARINE_ARMOR_HELMET;
	public static final DeferredItem<Item> CLASSIC_DOOM_MARINE_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> CLASSIC_DOOM_MARINE_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> CLASSIC_DOOM_MARINE_ARMOR_BOOTS;
	public static final DeferredItem<Item> DOOM_ARMOR_HELMET;
	public static final DeferredItem<Item> DOOM_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> DOOM_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> DOOM_ARMOR_BOOTS;
	public static final DeferredItem<Item> MIDNIGHT_ARMOR_HELMET;
	public static final DeferredItem<Item> MIDNIGHT_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> MIDNIGHT_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> MIDNIGHT_ARMOR_BOOTS;
	public static final DeferredItem<Item> PRAETOR_CRIMSON_HELMET;
	public static final DeferredItem<Item> PRAETOR_CRIMSON_CHESTPLATE;
	public static final DeferredItem<Item> PRAETOR_CRIMSON_LEGGINGS;
	public static final DeferredItem<Item> PRAETOR_CRIMSON_BOOTS;
	public static final DeferredItem<Item> IMP_SPAWN_EGG;
	public static final DeferredItem<Item> SOLDIER_SPAWN_EGG;
	public static final DeferredItem<Item> HELL_KNIGHT_SPAWN_EGG;
	public static final DeferredItem<Item> BARON_OF_HELL_SPAWN_EGG;
	public static final DeferredItem<Item> ZOMBIE_SPAWN_EGG;
	public static final DeferredItem<Item> MECHA_ZOMBIE_SPAWN_EGG;
	public static final DeferredItem<Item> MARAUDER_SPAWN_EGG;
	public static final DeferredItem<Item> DOOM_ORE;
	public static final DeferredItem<Item> SUITORE;
	public static final DeferredItem<Item> ARGENT_TUBE;
	public static final DeferredItem<Item> ARGENT_TUBE_FULL;
	static {
		ASSOULT_AMMO = register("assoult_ammo", AssoultAmmoItem::new);
		BFGAMMO_1 = register("bfgammo_1", Bfgammo1Item::new);
		CRUCIBLEHANDLE = register("cruciblehandle", CruciblehandleItem::new);
		CRUCIBLESHARD = register("crucibleshard", CrucibleshardItem::new);
		FIRE = register("fire", FireItem::new);
		OBSIDIANSHARD = register("obsidianshard", ObsidianshardItem::new);
		REINFORCED_GLASS = register("reinforced_glass", ReinforcedGlassItem::new);
		SUIT_PARTS = register("suit_parts", SuitPartsItem::new);
		DEMON_MEAT = register("demon_meat", DemonMeatItem::new);
		MEATHOOK = register("meathook", MeathookItem::new);
		ATDOOMSGATE = register("atdoomsgate", AtdoomsgateItem::new);
		ATDOOMSGATE_2 = register("atdoomsgate_2", Atdoomsgate2Item::new);
		BFGDIVISON = register("bfgdivison", BfgdivisonItem::new);
		TTOTFIY = register("ttotfiy", TtotfiyItem::new);
		CRUCIBLESWORD = register("cruciblesword", CrucibleswordItem::new);
		CRUCIBLEMINI = register("cruciblemini", CrucibleminiItem::new);
		CRUCIBLEAXE = register("crucibleaxe", CrucibleaxeItem::new);
		COMBATAXE = register("combataxe", CombataxeItem::new);
		CRUCIBLEPICKAXE = register("cruciblepickaxe", CruciblepickaxeItem::new);
		CRUCIBLEMINIMUM = register("crucibleminimum", CrucibleminimumItem::new);
		CRUCIBLE_CHAIN_SAW = register("crucible_chain_saw", CrucibleChainSawItem::new);
		CRUCIBLEBLADE = register("crucibleblade", CruciblebladeItem::new);
		SENTIEL_HAMMER = register("sentiel_hammer", SentielHammerItem::new);
		DOOM_BLADE = register("doom_blade", DoomBladeItem::new);
		CHAINSWA = register("chainswa", ChainswaItem::new);
		CHAINSAW = register("chainsaw", ChainsawItem::new);
		MARADUER_AXE = register("maraduer_axe", MaraduerAxeItem::new);
		LFD = register("lfd", LfdItem::new);
		CRUCIBLE_2016 = register("crucible_2016", Crucible2016Item::new);
		CRUCIBLE_GUITAR = register("crucible_guitar", CrucibleGuitarItem::new);
		HELL_GUITAR = register("hell_guitar", HellGuitarItem::new);
		SLAYER_TECH_GUITAR = register("slayer_tech_guitar", SlayerTechGuitarItem::new);
		CULTIST_GUITAR = register("cultist_guitar", CultistGuitarItem::new);
		MAYKR_GUITAR = register("maykr_guitar", MaykrGuitarItem::new);
		ANCIENT_SENTINEL_GUITAR = register("ancient_sentinel_guitar", AncientSentinelGuitarItem::new);
		CRUCIBLE_HALMERD = register("crucible_halmerd", CrucibleHalmerdItem::new);
		MINIHALMERD = register("minihalmerd", MinihalmerdItem::new);
		ETERNAL_PISTOL = register("eternal_pistol", EternalPistolItem::new);
		TOXIC_SHOOTER = register("toxic_shooter", ToxicShooterItem::new);
		CLASSIC_DOOM_MARINE_ARMOR_HELMET = register("classic_doom_marine_armor_helmet", ClassicDoomMarineArmorItem.Helmet::new);
		CLASSIC_DOOM_MARINE_ARMOR_CHESTPLATE = register("classic_doom_marine_armor_chestplate", ClassicDoomMarineArmorItem.Chestplate::new);
		CLASSIC_DOOM_MARINE_ARMOR_LEGGINGS = register("classic_doom_marine_armor_leggings", ClassicDoomMarineArmorItem.Leggings::new);
		CLASSIC_DOOM_MARINE_ARMOR_BOOTS = register("classic_doom_marine_armor_boots", ClassicDoomMarineArmorItem.Boots::new);
		DOOM_ARMOR_HELMET = register("doom_armor_helmet", DoomArmorItem.Helmet::new);
		DOOM_ARMOR_CHESTPLATE = register("doom_armor_chestplate", DoomArmorItem.Chestplate::new);
		DOOM_ARMOR_LEGGINGS = register("doom_armor_leggings", DoomArmorItem.Leggings::new);
		DOOM_ARMOR_BOOTS = register("doom_armor_boots", DoomArmorItem.Boots::new);
		MIDNIGHT_ARMOR_HELMET = register("midnight_armor_helmet", MidnightArmorItem.Helmet::new);
		MIDNIGHT_ARMOR_CHESTPLATE = register("midnight_armor_chestplate", MidnightArmorItem.Chestplate::new);
		MIDNIGHT_ARMOR_LEGGINGS = register("midnight_armor_leggings", MidnightArmorItem.Leggings::new);
		MIDNIGHT_ARMOR_BOOTS = register("midnight_armor_boots", MidnightArmorItem.Boots::new);
		PRAETOR_CRIMSON_HELMET = register("praetor_crimson_helmet", PraetorCrimsonItem.Helmet::new);
		PRAETOR_CRIMSON_CHESTPLATE = register("praetor_crimson_chestplate", PraetorCrimsonItem.Chestplate::new);
		PRAETOR_CRIMSON_LEGGINGS = register("praetor_crimson_leggings", PraetorCrimsonItem.Leggings::new);
		PRAETOR_CRIMSON_BOOTS = register("praetor_crimson_boots", PraetorCrimsonItem.Boots::new);
		IMP_SPAWN_EGG = register("imp_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.IMP.get())));
		SOLDIER_SPAWN_EGG = register("soldier_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.SOLDIER.get())));
		HELL_KNIGHT_SPAWN_EGG = register("hell_knight_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.HELL_KNIGHT.get())));
		BARON_OF_HELL_SPAWN_EGG = register("baron_of_hell_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.BARON_OF_HELL.get())));
		ZOMBIE_SPAWN_EGG = register("zombie_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.ZOMBIE.get())));
		MECHA_ZOMBIE_SPAWN_EGG = register("mecha_zombie_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.MECHA_ZOMBIE.get())));
		MARAUDER_SPAWN_EGG = register("marauder_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(SillyDoomModModEntities.MARAUDER.get())));
		DOOM_ORE = block(SillyDoomModModBlocks.DOOM_ORE);
		SUITORE = block(SillyDoomModModBlocks.SUITORE);
		ARGENT_TUBE = register("argent_tube", ArgentTubeItem::new);
		ARGENT_TUBE_FULL = register("argent_tube_full", ArgentTubeFullItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}