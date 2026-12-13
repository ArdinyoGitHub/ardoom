package mod.azure.doom.items.tools;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import mod.azure.doom.registry.DoomIds;
import mod.azure.doom.registry.DoomTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class ArgentPaxel extends Item {
    public ArgentPaxel() {
        super(DoomIds.itemProps().tool(ToolMaterial.NETHERITE, DoomTags.PAXEL_BLOCKS, 5.0F, -3.0F, 5.0F));
    }

    @Override
    public float getDestroySpeed(@NotNull ItemStack stack, @NotNull BlockState state) {
        return 30;
    }

    /** 26.3: vanilla axe/shovel behaviour lives in data-driven block transformers; try axe first, then shovel. */
    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        final var registries = context.getLevel().registryAccess();
        for (var key : List.of(BlockTransformers.AXE, BlockTransformers.SHOVEL)) {
            var holder = registries.lookupOrThrow(Registries.BLOCK_TRANSFORMER).get(key);
            if (holder.isPresent()) {
                var result = holder.get().value().transformBlock(context, holder.get());
                if (result != InteractionResult.PASS) return result;
            }
        }
        final var world = context.getLevel();
        final var blockPos = context.getClickedPos();
        final var player = context.getPlayer();
        final var blockstate = world.getBlockState(blockPos);
        if (context.getClickedFace() != Direction.DOWN && blockstate.getBlock() instanceof CampfireBlock
                && Boolean.TRUE.equals(blockstate.getValue(CampfireBlock.LIT))) {
            if (!world.isClientSide()) {
                world.setBlock(blockPos, blockstate.setValue(CampfireBlock.LIT, false), 11);
                if (player != null)
                    context.getItemInHand().hurtAndBreak(1, player, player.getEquipmentSlotForItem(player.getMainHandItem()));
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        list.accept(Component.translatable("doom.argent_powered.text").withStyle(ChatFormatting.RED).withStyle(
                ChatFormatting.ITALIC));
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }

}
