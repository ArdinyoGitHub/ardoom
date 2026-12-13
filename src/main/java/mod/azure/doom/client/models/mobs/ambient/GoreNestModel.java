package mod.azure.doom.client.models.mobs.ambient;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierambient.GoreNestEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class GoreNestModel extends GeoModel<GoreNestEntity> {

    @Override
    public Identifier getModelResource(GoreNestEntity object) {
        return MCDoom.modResource("geo/gorenest.geo.json");
    }

    @Override
    public Identifier getTextureResource(GoreNestEntity object) {
        return MCDoom.modResource("textures/entity/gore_nest.png");
    }

    @Override
    public Identifier getAnimationResource(GoreNestEntity object) {
        return MCDoom.modResource("animations/gorenest_animation.json");
    }

    @Override
    public RenderType getRenderType(GoreNestEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}