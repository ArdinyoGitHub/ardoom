package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.ArachnotronEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ArachonotronEternalModel extends GeoModel<ArachnotronEntity> {

    @Override
    public Identifier getModelResource(ArachnotronEntity object) {
        return MCDoom.modResource("geo/arachonotroneternal.geo.json");
    }

    @Override
    public Identifier getTextureResource(ArachnotronEntity object) {
        return MCDoom.modResource("textures/entity/arachonotroneternal.png");
    }

    @Override
    public Identifier getAnimationResource(ArachnotronEntity object) {
        return MCDoom.modResource("animations/arachonotroneternal.animation.json");
    }

    @Override
    public RenderType getRenderType(ArachnotronEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

}