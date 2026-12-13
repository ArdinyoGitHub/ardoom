package mod.azure.doom.blocks;

import mod.azure.doom.registry.DoomIds;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class DoomSandBlock extends Block {

    public DoomSandBlock() {
        super(DoomIds.blockProps().explosionResistance(30).strength(4.0F).sound(SoundType.BONE_BLOCK));
    }
}