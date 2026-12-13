package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Item;

public class SuitPartsItem extends Item {
	public SuitPartsItem(Item.Properties properties) {
		super(properties.fireResistant());
	}
}