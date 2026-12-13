/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sillydoommod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.sillydoommod.block.SuitoreBlock;
import net.mcreator.sillydoommod.block.DoomOreBlock;
import net.mcreator.sillydoommod.SillyDoomModMod;

import java.util.function.Function;

public class SillyDoomModModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(SillyDoomModMod.MODID);
	public static final DeferredBlock<Block> DOOM_ORE;
	public static final DeferredBlock<Block> SUITORE;
	static {
		DOOM_ORE = register("doom_ore", DoomOreBlock::new);
		SUITORE = register("suitore", SuitoreBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}