package net.ardao.sillydoommod.worldgen;

import com.mojang.datafixers.util.Pair;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.api.MaterialRuleManager;

import java.util.function.Consumer;

/**
 * Brings Doom Hell into the Nether through TerraBlender (hand-written, not an MCreator element).
 *
 * The Nether uses the twin biome {@code silly_doom_mod:doom_hell_nether} (Doom Hell look and music, but
 * nether_wastes features/carvers), because the original {@code doom_hell} biome carries overworld ores and
 * its surface structures (hell_church, icon_fight) project to the world surface, which in the Nether would
 * be the bedrock roof. The /doomhell dimension is unchanged. Ground (doom sand floor, blackstone under it and
 * on the ceiling) is the material rule data/silly_doom_mod/worldgen/material_rule/doom_hell_nether.json.
 *
 * Inside a Doom region the vanilla Nether layout is kept, only Nether Wastes becomes Doom Hell.
 */
@EventBusSubscriber(modid = DoomHellNetherRegion.MODID)
public class DoomHellNetherRegion extends Region {
	public static final String MODID = "silly_doom_mod";

	/** TerraBlender's vanilla Nether region weight is 10 by default (terrablender config). */
	public static final int REGION_WEIGHT = 4;

	public static final ResourceKey<Biome> DOOM_HELL_NETHER = ResourceKey.create(Registries.BIOME,
			Identifier.fromNamespaceAndPath(MODID, "doom_hell_nether"));

	public DoomHellNetherRegion() {
		super(Identifier.fromNamespaceAndPath(MODID, "doom_hell_nether"), RegionType.NETHER, REGION_WEIGHT);
	}

	@Override
	public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
		// Same points as the vanilla Nether preset; Nether Wastes' point goes to Doom Hell.
		addBiome(mapper, Climate.parameters(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), DOOM_HELL_NETHER);
		addBiome(mapper, Climate.parameters(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), Biomes.SOUL_SAND_VALLEY);
		addBiome(mapper, Climate.parameters(0.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), Biomes.CRIMSON_FOREST);
		addBiome(mapper, Climate.parameters(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.375F), Biomes.WARPED_FOREST);
		addBiome(mapper, Climate.parameters(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.175F), Biomes.BASALT_DELTAS);
	}

	@SubscribeEvent
	public static void onCommonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			Regions.register(new DoomHellNetherRegion());
			// Doom Hell ground: data/silly_doom_mod/worldgen/material_rule/doom_hell_nether.json
			MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.NETHER, MODID,
					ResourceKey.create(Registries.MATERIAL_RULE, Identifier.fromNamespaceAndPath(MODID, "doom_hell_nether")));
		});
	}
}
