package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class ArgentTubeItem extends Item {
	public ArgentTubeItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).stacksTo(1).fireResistant());
	}
}