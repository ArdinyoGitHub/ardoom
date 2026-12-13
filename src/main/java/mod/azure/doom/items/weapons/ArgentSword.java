package mod.azure.doom.items.weapons;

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

public class ArgentSword extends Item {

    public ArgentSword() {
        super(DoomIds.itemProps().sword(ToolMaterial.NETHERITE, 3.0F, -2.4F).durability(9000));
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        list.accept(Component.translatable("doom.argent_powered.text").withStyle(ChatFormatting.RED).withStyle(
                ChatFormatting.ITALIC));
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }

}