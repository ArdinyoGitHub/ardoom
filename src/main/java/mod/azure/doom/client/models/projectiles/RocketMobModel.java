package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.RocketMobEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class RocketMobModel extends GeoModel<RocketMobEntity> {
    @Override
    public Identifier getModelResource(RocketMobEntity object) {
        return MCDoom.modResource("geo/rocket.geo.json");
    }

    @Override
    public Identifier getTextureResource(RocketMobEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/rocket.png");
    }

    @Override
    public Identifier getAnimationResource(RocketMobEntity animatable) {
        return MCDoom.modResource("animations/rocket.animation.json");
    }

    @Override
    public RenderType getRenderType(RocketMobEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
