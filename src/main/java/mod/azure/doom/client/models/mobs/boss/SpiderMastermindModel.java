package mod.azure.doom.client.models.mobs.boss;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.SpiderMastermindEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class SpiderMastermindModel extends GeoModel<SpiderMastermindEntity> {

    @Override
    public Identifier getModelResource(SpiderMastermindEntity object) {
        return MCDoom.modResource("geo/spidermastermind.geo.json");
    }

    @Override
    public Identifier getTextureResource(SpiderMastermindEntity object) {
        return MCDoom.modResource("textures/entity/spidermastermind-texturemap.png");
    }

    @Override
    public Identifier getAnimationResource(SpiderMastermindEntity object) {
        return MCDoom.modResource("animations/spidermastermind_animation.json");
    }

    @Override
    public RenderType getRenderType(SpiderMastermindEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}