package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Item;

public class ReinforcedGlassItem extends Item {
	public ReinforcedGlassItem(Item.Properties properties) {
		super(properties.fireResistant());
	}
}