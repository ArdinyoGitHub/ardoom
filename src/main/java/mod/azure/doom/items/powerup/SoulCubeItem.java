package mod.azure.doom.items.powerup;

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

public class SoulCubeItem extends Item {

    public SoulCubeItem() {
        super(DoomIds.itemProps().stacksTo(1).durability(5));
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        list.accept(Component.translatable(
                "Uses Remaining: " + (itemStack.getMaxDamage() - itemStack.getDamageValue())).withStyle(
                ChatFormatting.ITALIC));
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }
}