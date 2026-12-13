package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Item;

public class FireItem extends Item {
	public FireItem(Item.Properties properties) {
		super(properties.fireResistant());
	}
}