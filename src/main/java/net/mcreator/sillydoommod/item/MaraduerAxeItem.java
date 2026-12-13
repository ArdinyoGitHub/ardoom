package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class MaraduerAxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 41, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:maraduer_axe_repair_items")));

	public MaraduerAxeItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 39f, -3f).fireResistant());
	}
}