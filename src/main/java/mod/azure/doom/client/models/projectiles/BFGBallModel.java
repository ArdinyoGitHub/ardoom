package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.BFGEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class BFGBallModel extends GeoModel<BFGEntity> {
    @Override
    public Identifier getModelResource(BFGEntity object) {
        return MCDoom.modResource("geo/bfg_ball.geo.json");
    }

    @Override
    public Identifier getTextureResource(BFGEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/bfg_ball.png");
    }

    @Override
    public Identifier getAnimationResource(BFGEntity animatable) {
        return MCDoom.modResource("animations/bfgball.animation.json");
    }

    @Override
    public RenderType getRenderType(BFGEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
