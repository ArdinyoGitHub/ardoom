package net.mcreator.sillydoommod.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class SuitoreBlock extends Block {
	public SuitoreBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(4f, 10f).instrument(NoteBlockInstrument.BASEDRUM));
	}
}