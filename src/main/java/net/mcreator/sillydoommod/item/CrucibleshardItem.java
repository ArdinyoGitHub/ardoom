package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class CrucibleshardItem extends Item {
	public CrucibleshardItem(Item.Properties properties) {
		super(properties.fireResistant());
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}