package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.RocketEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class RocketModel extends GeoModel<RocketEntity> {
    @Override
    public Identifier getModelResource(RocketEntity object) {
        return MCDoom.modResource("geo/rocket.geo.json");
    }

    @Override
    public Identifier getTextureResource(RocketEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/rocket.png");
    }

    @Override
    public Identifier getAnimationResource(RocketEntity animatable) {
        return MCDoom.modResource("animations/rocket.animation.json");
    }

    @Override
    public RenderType getRenderType(RocketEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
