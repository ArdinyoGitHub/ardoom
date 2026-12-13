package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class CultistGuitarItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 100, 13f, 0, 10, TagKey.create(Registries.ITEM, Identifier.parse("silly_doom_mod:cultist_guitar_repair_items")));

	public CultistGuitarItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 29f, -3f).fireResistant());
	}
}