package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.GargoyleEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class GargoyleModel extends GeoModel<GargoyleEntity> {

    @Override
    public Identifier getModelResource(GargoyleEntity object) {
        return MCDoom.modResource("geo/gargoyleimp.geo.json");
    }

    @Override
    public Identifier getTextureResource(GargoyleEntity object) {
        return MCDoom.modResource("textures/entity/gargoyleimp.png");
    }

    @Override
    public Identifier getAnimationResource(GargoyleEntity object) {
        return MCDoom.modResource("animations/gargoyleimp.animation.json");
    }

    @Override
    public void setCustomAnimations(GargoyleEntity animatable, long instanceId, AnimationState<GargoyleEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null)
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
    }

    @Override
    public RenderType getRenderType(GargoyleEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}