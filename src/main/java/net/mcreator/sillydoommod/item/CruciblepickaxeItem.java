package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CruciblepickaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 51, 10f, 0, 20, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:cruciblepickaxe_repair_items")));

	public CruciblepickaxeItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 88f, -1f).fireResistant());
	}
}