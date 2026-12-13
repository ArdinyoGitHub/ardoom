package mod.azure.doom.client.models.items;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.items.blockitems.DoomBlockItem;
import net.minecraft.resources.Identifier;

public class TotemItemModel extends GeoModel<DoomBlockItem> {
    @Override
    public Identifier getAnimationResource(DoomBlockItem entity) {
        return MCDoom.modResource("animations/totem.animation.json");
    }

    @Override
    public Identifier getModelResource(DoomBlockItem animatable) {
        return MCDoom.modResource("geo/totem.geo.json");
    }

    @Override
    public Identifier getTextureResource(DoomBlockItem entity) {
        return MCDoom.modResource("textures/block/totem.png");
    }
}
