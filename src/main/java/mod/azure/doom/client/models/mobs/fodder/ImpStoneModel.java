package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.ImpStoneEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ImpStoneModel extends GeoModel<ImpStoneEntity> {

    @Override
    public Identifier getModelResource(ImpStoneEntity object) {
        return MCDoom.modResource("geo/imp2016.geo.json");
    }

    @Override
    public Identifier getTextureResource(ImpStoneEntity object) {
        return MCDoom.modResource("textures/entity/stoneimp.png");
    }

    @Override
    public Identifier getAnimationResource(ImpStoneEntity object) {
        return MCDoom.modResource("animations/imp2016.animation.json");
    }

    @Override
    public void setCustomAnimations(ImpStoneEntity animatable, long instanceId, AnimationState<ImpStoneEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(ImpStoneEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}