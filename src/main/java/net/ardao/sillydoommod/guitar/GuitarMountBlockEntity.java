package net.ardao.sillydoommod.guitar;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Holds the guitar of a {@link GuitarMountBlock} and syncs it to clients for rendering. */
public class GuitarMountBlockEntity extends BlockEntity {

    private ItemStack guitar = ItemStack.EMPTY;

    public GuitarMountBlockEntity(BlockPos pos, BlockState state) {
        super(GuitarWall.MOUNT_ENTITY.get(), pos, state);
    }

    public ItemStack getGuitar() {
        return guitar;
    }

    public void setGuitar(ItemStack stack) {
        guitar = stack;
        setChanged();
        if (level != null)
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    /** Removes and returns the guitar so breaking the now-empty block drops nothing twice. */
    public ItemStack takeGuitar() {
        var taken = guitar;
        guitar = ItemStack.EMPTY;
        setChanged();
        return taken;
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        guitar = input.read("guitar", ItemStack.CODEC).orElse(ItemStack.EMPTY);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if (!guitar.isEmpty())
            output.store("guitar", ItemStack.CODEC, guitar);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    /** Block broken or wall gone: the guitar pops off. */
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (level != null && !guitar.isEmpty()) {
            Containers.dropItemStack(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, guitar);
            guitar = ItemStack.EMPTY;
        }
    }
}
