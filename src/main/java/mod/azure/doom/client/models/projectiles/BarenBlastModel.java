package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.BarenBlastEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class BarenBlastModel extends GeoModel<BarenBlastEntity> {
    @Override
    public Identifier getModelResource(BarenBlastEntity object) {
        return MCDoom.modResource("geo/smallprojectile.geo.json");
    }

    @Override
    public Identifier getTextureResource(BarenBlastEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/plasma_ball_red.png");
    }

    @Override
    public Identifier getAnimationResource(BarenBlastEntity animatable) {
        return MCDoom.modResource("animations/smallprojectile.animation.json");
    }

    @Override
    public RenderType getRenderType(BarenBlastEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
