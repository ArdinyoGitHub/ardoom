package mod.azure.doom.blocks;

import mod.azure.doom.registry.DoomIds;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.function.ToIntFunction;

public class JumppadBlock extends Block {

    public JumppadBlock() {
        super(DoomIds.blockProps().strength(4.0F).sound(SoundType.STONE).lightLevel(litBlockEmission(15)).noOcclusion());
    }

    private static ToIntFunction<BlockState> litBlockEmission(int lightLevel) {
        return lightLevel1 -> BlockStateProperties.MAX_LEVEL_15;
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter worldIn, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return Shapes.box(0.00f, 0.0f, 0.00f, 1.0f, 0.2f, 1.0f);
    }

    @Override
    public void stepOn(@NotNull Level worldIn, @NotNull BlockPos pos, @NotNull BlockState state, Entity entityIn) {
        // 26.3 removed updateEntityMovementAfterFallOn: launch whatever stands on the pad (sneaking skips it)
        if (!entityIn.isSteppingCarefully()) {
            var motion = entityIn.getDeltaMovement();
            entityIn.setDeltaMovement(motion.x * 1.4D, 1.0D, motion.z * 1.4D);
            entityIn.resetFallDistance();
        }
        super.stepOn(worldIn, pos, state, entityIn);
    }

}