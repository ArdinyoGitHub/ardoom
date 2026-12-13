package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class LfdItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 400, 10f, 0, 25, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:lfd_repair_items")));

	public LfdItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 11f, 1f).fireResistant());
	}
}