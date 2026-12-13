package mod.azure.doom.client.models.items;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.items.weapons.GrenadeItem;
import net.minecraft.resources.Identifier;

public class GrenadeItemModel extends GeoModel<GrenadeItem> {
    @Override
    public Identifier getModelResource(GrenadeItem object) {
        return MCDoom.modResource("geo/doomed_grenade.geo.json");
    }

    @Override
    public Identifier getTextureResource(GrenadeItem object) {
        return MCDoom.modResource("textures/item/doomed_grenade.png");
    }

    @Override
    public Identifier getAnimationResource(GrenadeItem animatable) {
        return MCDoom.modResource("animations/doomed_grenade.animation.json");
    }
}
