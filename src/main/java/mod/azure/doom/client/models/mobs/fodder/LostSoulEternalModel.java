package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.LostSoulEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class LostSoulEternalModel extends GeoModel<LostSoulEntity> {

    private static final Identifier[] TEX = {MCDoom.modResource(
            "textures/entity/lostsould_eternal_1.png"), MCDoom.modResource(
            "textures/entity/lostsould_eternal_2.png"), MCDoom.modResource(
            "textures/entity/lostsould_eternal_3.png"), MCDoom.modResource(
            "textures/entity/lostsould_eternal_4.png"), MCDoom.modResource(
            "textures/entity/lostsould_eternal_5.png"), MCDoom.modResource(
            "textures/entity/lostsould_eternal_6.png"), MCDoom.modResource("textures/entity/lostsould_eternal_7.png"),
            MCDoom.modResource("textures/entity/lostsould_eternal_8.png")};

    private static final Identifier[] TEX1 = {MCDoom.modResource(
            "textures/entity/lostsould_2016_1.png"), MCDoom.modResource(
            "textures/entity/lostsould_2016_2.png"), MCDoom.modResource(
            "textures/entity/lostsould_2016_3.png"), MCDoom.modResource(
            "textures/entity/lostsould_2016_4.png"), MCDoom.modResource(
            "textures/entity/lostsould_2016_5.png"), MCDoom.modResource(
            "textures/entity/lostsould_2016_6.png"), MCDoom.modResource("textures/entity/lostsould_2016_7.png"),
            MCDoom.modResource("textures/entity/lostsould_2016_8.png")};

    @Override
    public Identifier getModelResource(LostSoulEntity object) {
        return MCDoom.modResource("geo/lostsouleternal.geo.json");
    }

    @Override
    public Identifier getTextureResource(LostSoulEntity object) {
        return object.getVariant() == 2 ? TEX1[(object.getFlameTimer())] : TEX[(object.getFlameTimer())];
    }

    @Override
    public Identifier getAnimationResource(LostSoulEntity object) {
        return MCDoom.modResource("animations/lostsoul_animation.json");
    }

    @Override
    public RenderType getRenderType(LostSoulEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}