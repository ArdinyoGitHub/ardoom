package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.ImpEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ImpModel extends GeoModel<ImpEntity> {

    public Identifier classic_model = MCDoom.modResource("geo/imp.geo.json");
    public Identifier nightmareimp_model = MCDoom.modResource("geo/nightmareimp.geo.json");
    public Identifier imp2016_model = MCDoom.modResource("geo/imp2016.geo.json");

    public Identifier classic_texture = MCDoom.modResource("textures/entity/imp-texturemap.png");
    public Identifier d64_texture = MCDoom.modResource("textures/entity/imp-64.png");
    public Identifier nightmareimp_texture = MCDoom.modResource("textures/entity/nightmareimp-texture.png");
    public Identifier imp2016_texture = MCDoom.modResource("textures/entity/imp2016.png");

    public Identifier imp2016_animation = MCDoom.modResource("animations/imp2016.animation.json");
    public Identifier imp_animation = MCDoom.modResource("animations/imp_animation.json");

    @Override
    public Identifier getModelResource(ImpEntity object) {
        return object.getVariant() == 2 ? nightmareimp_model : object.getVariant() == 3 ? nightmareimp_model : object.getVariant() == 4 ? imp2016_model : classic_model;
    }

    @Override
    public Identifier getTextureResource(ImpEntity object) {
        return object.getVariant() == 2 ? nightmareimp_texture : object.getVariant() == 3 ? d64_texture : object.getVariant() == 4 ? imp2016_texture : classic_texture;
    }

    @Override
    public Identifier getAnimationResource(ImpEntity object) {
        return object.getVariant() == 4 ? imp2016_animation : imp_animation;
    }

    @Override
    public void setCustomAnimations(ImpEntity animatable, long instanceId, AnimationState<ImpEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() - 5) * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(ImpEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}