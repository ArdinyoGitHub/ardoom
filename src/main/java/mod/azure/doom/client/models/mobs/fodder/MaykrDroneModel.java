package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.MaykrDroneEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class MaykrDroneModel extends GeoModel<MaykrDroneEntity> {

    @Override
    public Identifier getModelResource(MaykrDroneEntity object) {
        return MCDoom.modResource("geo/maykrdrone.geo.json");
    }

    @Override
    public Identifier getTextureResource(MaykrDroneEntity object) {
        return MCDoom.modResource("textures/entity/maykrdrone_" + object.getVariant() + ".png");
    }

    @Override
    public Identifier getAnimationResource(MaykrDroneEntity object) {
        return MCDoom.modResource("animations/maykrdrone.animation.json");
    }

    @Override
    public RenderType getRenderType(MaykrDroneEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
