package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class ObsidianshardItem extends Item {
	public ObsidianshardItem(Item.Properties properties) {
		super(properties.stacksTo(10).fireResistant());
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}