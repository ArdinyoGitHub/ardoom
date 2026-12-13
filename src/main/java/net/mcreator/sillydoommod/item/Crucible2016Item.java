package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class Crucible2016Item extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 46, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:crucible_2016_repair_items")));

	public Crucible2016Item(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 248f, -1.1f).fireResistant());
	}
}