package net.mcreator.sillydoommod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.sillydoommod.SillyDoomModMod;

public class Atdoomsgate2Item extends Item {
	public Atdoomsgate2Item(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE).stacksTo(1).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(SillyDoomModMod.MODID, "atdoomsgate_2"))));
	}
}