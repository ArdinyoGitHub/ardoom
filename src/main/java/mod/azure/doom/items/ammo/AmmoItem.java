package mod.azure.doom.items.ammo;

import java.util.function.Consumer;
import net.minecraft.world.item.component.TooltipDisplay;
import mod.azure.doom.registry.DoomIds;
import mod.azure.doom.items.enums.AmmoEnum;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class AmmoItem extends Item {
    private AmmoEnum ammoEnum;

    public AmmoItem(AmmoEnum ammoEnum) {
        super(DoomIds.itemProps());
        this.ammoEnum = ammoEnum;
    }

    public AmmoEnum getAmmoEnum() {
        return ammoEnum;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        switch (getAmmoEnum()) {
            case ARGENT_BOLT ->
                    list.accept(Component.translatable("doom.argentbolt.text").withStyle(ChatFormatting.ITALIC));
            case BFG_CELL -> list.accept(Component.translatable("doom.bfgcell.text").withStyle(ChatFormatting.ITALIC));
            case CHAINGUN -> list.accept(Component.translatable("doom.chaingun.text").withStyle(ChatFormatting.ITALIC));
            case CLIP -> list.accept(Component.translatable("doom.bullet.text").withStyle(ChatFormatting.ITALIC));
            case ENGERY -> list.accept(Component.translatable("doom.energycell.text").withStyle(ChatFormatting.ITALIC));
            case ROCKET -> list.accept(Component.translatable("doom.rocket.text").withStyle(ChatFormatting.ITALIC));
            case SHELL -> list.accept(Component.translatable("doom.shell.text").withStyle(ChatFormatting.ITALIC));
            case UNMAYKR_BOLT -> list.accept(Component.translatable("doom.unmaykr.text").withStyle(ChatFormatting.ITALIC));
        }
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }
}
