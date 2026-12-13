package net.mcreator.sillydoommod.item;

import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import java.util.Map;

public abstract class PraetorCrimsonItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(25, Map.of(ArmorType.BOOTS, 12, ArmorType.LEGGINGS, 32, ArmorType.CHESTPLATE, 40, ArmorType.HELMET, 20, ArmorType.BODY, 40), 9,
			DeferredHolder.create(Registries.SOUND_EVENT, Identifier.parse("item.armor.equip_netherite")), 5f, 0f, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:praetor_crimson_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("silly_doom_mod:praetor_crimson")));

	private PraetorCrimsonItem(Item.Properties properties) {
		super(properties);
	}

	public static class Helmet extends PraetorCrimsonItem {
		public Helmet(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.HELMET).fireResistant());
		}
	}

	public static class Chestplate extends PraetorCrimsonItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE).fireResistant());
		}
	}

	public static class Leggings extends PraetorCrimsonItem {
		public Leggings(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.LEGGINGS).fireResistant());
		}
	}

	public static class Boots extends PraetorCrimsonItem {
		public Boots(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.BOOTS).fireResistant());
		}
	}
}