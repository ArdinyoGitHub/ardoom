package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CrucibleHalmerdItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 41, 21f, 0, 24, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:crucible_halmerd_repair_items")));

	public CrucibleHalmerdItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 196f, -2.1f).fireResistant());
	}
}