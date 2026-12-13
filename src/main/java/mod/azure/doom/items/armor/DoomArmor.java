package mod.azure.doom.items.armor;

import mod.azure.doom.registry.DoomIds;
import mod.azure.doom.items.enums.ArmorTypeEnum;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public abstract class DoomArmor extends Item {

    protected final ArmorTypeEnum armorTypeEnum;

    // Netherite with doubled armor and toughness (MCDoom originally used plain Netherite)
    private static final ArmorMaterial DOOM_MATERIAL = doubled(ArmorMaterials.NETHERITE);

    private static ArmorMaterial doubled(ArmorMaterial base) {
        var defense = new java.util.EnumMap<ArmorType, Integer>(ArmorType.class);
        base.defense().forEach((type, value) -> defense.put(type, value * 2));
        return new ArmorMaterial(base.durability(), defense, base.enchantmentValue(), base.equipSound(),
                base.toughness() * 2, base.knockbackResistance(), base.repairIngredient(), base.assetId());
    }

    protected DoomArmor(ArmorType slot, ArmorTypeEnum armorTypeEnum) {
        // rendered by DoomRender through AzArmorRendererRegistry (see ClientListener)
        super(DoomIds.itemProps().humanoidArmor(DOOM_MATERIAL, slot).stacksTo(1));
        this.armorTypeEnum = armorTypeEnum;
    }

    public ArmorTypeEnum getArmorTypeEnum() {
        return this.armorTypeEnum;
    }




    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> list, TooltipFlag tooltipFlag) {
        switch (this.getArmorTypeEnum()) {
            case ASTRO -> list.accept(
                    Component.translatable("doom.astroarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case CLASSIC_GREEN, CLASSIC_INDIGO, CLASSIC_BRONZE, CLASSIC_RED -> list.accept(
                    Component.translatable("doom.classicarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case CRIMSON -> list.accept(
                    Component.translatable("doom.crimsonarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case CULTIST -> list.accept(
                    Component.translatable("doom.cultistarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case DARK_LORD -> list.accept(
                    Component.translatable("doom.darklordarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case DEMONIC, DEMONCIDE -> list.accept(
                    Component.translatable("doom.demonicarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case BRONZE, DOOM, HOTROD, TWENTYFIVE -> list.accept(
                    Component.translatable("doom.doomarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case DOOMICORN, NIGHTMARE, PURPLE_PONY -> list.accept(
                    Component.translatable("doom.doomicornarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case EMBER -> list.accept(
                    Component.translatable("doom.emberarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case GOLD -> list.accept(
                    Component.translatable("doom.goldarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case MAYKR -> list.accept(
                    Component.translatable("doom.makyrarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case MIDNIGHT -> list.accept(
                    Component.translatable("doom.midnightarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case MULLET1, MULLET2, MULLET3 -> list.accept(
                    Component.translatable("doom.mulletarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case PAINTER -> list.accept(
                    Component.translatable("doom.painterarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case PHOBOS -> list.accept(
                    Component.translatable("doom.phobosarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case PRAETOR -> list.accept(
                    Component.translatable("doom.praetorarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case SANTA -> list.accept(
                    Component.translatable("doom.santadoomarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case SENTINEL -> list.accept(
                    Component.translatable("doom.sentinelarmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

            case ZOMBIE -> list.accept(
                    Component.translatable("doom.zombiearmor.text").withStyle(ChatFormatting.YELLOW).withStyle(
                            ChatFormatting.ITALIC));

        }
        super.appendHoverText(itemStack, context, display, list, tooltipFlag);
    }

}