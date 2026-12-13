package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.EnergyCellMobEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class EnergyMobModel extends GeoModel<EnergyCellMobEntity> {
    @Override
    public Identifier getModelResource(EnergyCellMobEntity object) {
        return MCDoom.modResource("geo/smallprojectile.geo.json");
    }

    @Override
    public Identifier getTextureResource(EnergyCellMobEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/plasma_ball.png");
    }

    @Override
    public Identifier getAnimationResource(EnergyCellMobEntity animatable) {
        return MCDoom.modResource("animations/smallprojectile.animation.json");
    }

    @Override
    public RenderType getRenderType(EnergyCellMobEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
