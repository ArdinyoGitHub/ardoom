package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class DoomBladeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 100, 7f, 0, 100, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:doom_blade_repair_items")));

	public DoomBladeItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 21f, 1f).fireResistant());
	}
}