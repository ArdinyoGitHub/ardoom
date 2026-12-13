package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Item;

import net.mcreator.sillydoommod.init.SillyDoomModModItems;

public class ArgentTubeFullItem extends Item {
	public ArgentTubeFullItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(16).fireResistant());
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemInstance itemInstance) {
		return new ItemStackTemplate(SillyDoomModModItems.ARGENT_TUBE.get());
	}
}