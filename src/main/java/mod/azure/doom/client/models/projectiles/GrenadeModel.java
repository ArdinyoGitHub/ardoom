package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.GrenadeEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class GrenadeModel extends GeoModel<GrenadeEntity> {
    @Override
    public Identifier getModelResource(GrenadeEntity object) {
        return MCDoom.modResource("geo/doomed_grenade.geo.json");
    }

    @Override
    public Identifier getTextureResource(GrenadeEntity object) {
        return MCDoom.modResource("textures/item/doomed_grenade.png");
    }

    @Override
    public Identifier getAnimationResource(GrenadeEntity animatable) {
        return MCDoom.modResource("animations/doomed_grenade.animation.json");
    }

    @Override
    public RenderType getRenderType(GrenadeEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
