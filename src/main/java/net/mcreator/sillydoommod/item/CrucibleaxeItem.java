package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CrucibleaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 31, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:crucibleaxe_repair_items")));

	public CrucibleaxeItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 119f, -2.5f).fireResistant());
	}
}