package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.CyberdemonEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class CyberdemonModel extends GeoModel<CyberdemonEntity> {

    public Identifier classic_model = MCDoom.modResource("geo/cyberdemon.geo.json");
    public Identifier c2016_model = MCDoom.modResource("geo/cyberdemon2016.geo.json");
    public Identifier tyrant_model = MCDoom.modResource("geo/tyrant.geo.json");
    public Identifier classic_texture = MCDoom.modResource("textures/entity/cyberdemon-texturemap.png");
    public Identifier d64_texture = MCDoom.modResource("textures/entity/cyberdemon-64.png");
    public Identifier c2016_texture = MCDoom.modResource("textures/entity/cyberdemon2016.png");
    public Identifier tyrant_texture = MCDoom.modResource("textures/entity/tyrant.png");
    public Identifier classic_animation = MCDoom.modResource("animations/cyberdemon_animation.json");
    public Identifier c2016_animation = MCDoom.modResource("animations/cyberdemon2016.animation.json");
    public Identifier tyrant_animation = MCDoom.modResource("animations/tyrant.animation.json");

    @Override
    public Identifier getModelResource(CyberdemonEntity object) {
        return object.getVariant() == 2 ? c2016_model : object.getVariant() == 3 ? tyrant_model : classic_model;
    }

    @Override
    public Identifier getTextureResource(CyberdemonEntity object) {
        return object.getVariant() == 2 ? c2016_texture
                : object.getVariant() == 3 ? tyrant_texture : object.getVariant() == 4 ? d64_texture : classic_texture;
    }

    @Override
    public Identifier getAnimationResource(CyberdemonEntity object) {
        return object.getVariant() == 2 ? c2016_animation
                : object.getVariant() == 3 ? tyrant_animation : classic_animation;
    }

    @Override
    public RenderType getRenderType(CyberdemonEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}