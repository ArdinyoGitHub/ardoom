package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.ChaingunnerEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ChaingunnerModel extends GeoModel<ChaingunnerEntity> {

    public ChaingunnerModel() {
    }

    @Override
    public Identifier getModelResource(ChaingunnerEntity object) {
        return MCDoom.modResource("geo/shotgunzombie.geo.json");
    }

    @Override
    public Identifier getTextureResource(ChaingunnerEntity object) {
        return MCDoom.modResource("textures/entity/chaingunner.png");
    }

    @Override
    public Identifier getAnimationResource(ChaingunnerEntity object) {
        return MCDoom.modResource("animations/chaingunner.animation.json");
    }

    @Override
    public void setCustomAnimations(ChaingunnerEntity animatable, long instanceId, AnimationState<ChaingunnerEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(ChaingunnerEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}