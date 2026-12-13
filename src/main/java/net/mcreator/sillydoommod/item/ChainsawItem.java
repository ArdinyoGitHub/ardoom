package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class ChainsawItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 100, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:chainsaw_repair_items")));

	public ChainsawItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 49f, -3.3f));
	}
}