package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.UnwillingEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class UnwillingModel extends GeoModel<UnwillingEntity> {

    @Override
    public Identifier getModelResource(UnwillingEntity object) {
        return MCDoom.modResource("geo/unwilling.geo.json");
    }

    @Override
    public Identifier getTextureResource(UnwillingEntity object) {
        return MCDoom.modResource("textures/entity/unwilling.png");
    }

    @Override
    public Identifier getAnimationResource(UnwillingEntity object) {
        return MCDoom.modResource("animations/possessed_scientist_animation.json");
    }

    @Override
    public void setCustomAnimations(UnwillingEntity animatable, long instanceId, AnimationState<UnwillingEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("Head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(UnwillingEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

}