package mod.azure.doom.items.argent;

import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import mod.azure.doom.registry.DoomIds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ArgentPlateItem extends Item {

    public ArgentPlateItem() {
        super(DoomIds.itemProps().stacksTo(64).fireResistant());
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        list.accept(Component.translatable("doom.argent_plate.text").withStyle(ChatFormatting.RED).withStyle(
                ChatFormatting.ITALIC));
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }
}