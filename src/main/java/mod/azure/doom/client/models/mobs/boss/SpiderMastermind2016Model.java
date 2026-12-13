package mod.azure.doom.client.models.mobs.boss;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.SpiderMastermind2016Entity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class SpiderMastermind2016Model extends GeoModel<SpiderMastermind2016Entity> {

    @Override
    public Identifier getModelResource(SpiderMastermind2016Entity object) {
        return MCDoom.modResource("geo/spidermastermind2016.geo.json");
    }

    @Override
    public Identifier getTextureResource(SpiderMastermind2016Entity object) {
        return MCDoom.modResource("textures/entity/spidermastermind2016.png");
    }

    @Override
    public Identifier getAnimationResource(SpiderMastermind2016Entity object) {
        return MCDoom.modResource("animations/spidermastermind2016.animation.json");
    }

    @Override
    public RenderType getRenderType(SpiderMastermind2016Entity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}