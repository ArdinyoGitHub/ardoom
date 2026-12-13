package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CrucibleGuitarItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 31, 13f, 0, 10, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:crucible_guitar_repair_items")));

	public CrucibleGuitarItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 59f, -3f).fireResistant());
	}
}