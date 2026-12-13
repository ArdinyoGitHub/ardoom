package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CrucibleminimumItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 21, 5f, 0, 7, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:crucibleminimum_repair_items")));

	public CrucibleminimumItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 76f, 6f).fireResistant());
	}
}