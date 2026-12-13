package mod.azure.doom.items.tools;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import mod.azure.doom.registry.DoomIds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ArgentHoe extends Item {

    public ArgentHoe() {
        super(DoomIds.itemProps().hoe(ToolMaterial.NETHERITE, -4.0F, 0.0F));
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        list.accept(Component.translatable("doom.argent_powered.text").withStyle(ChatFormatting.RED).withStyle(
                ChatFormatting.ITALIC));
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }

}