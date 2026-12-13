package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CrucibleswordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 36, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:cruciblesword_repair_items")));

	public CrucibleswordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 148f, -1f).fireResistant());
	}
}