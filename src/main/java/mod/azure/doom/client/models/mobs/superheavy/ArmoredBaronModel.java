package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.ArmoredBaronEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ArmoredBaronModel extends GeoModel<ArmoredBaronEntity> {

    @Override
    public Identifier getModelResource(ArmoredBaronEntity object) {
        return MCDoom.modResource("geo/baron2016.geo.json");
    }

    @Override
    public Identifier getTextureResource(ArmoredBaronEntity object) {
        return MCDoom.modResource("textures/entity/armoredbaron.png");
    }

    @Override
    public Identifier getAnimationResource(ArmoredBaronEntity object) {
        return MCDoom.modResource("animations/baron2016.animation.json");
    }

    @Override
    public void setCustomAnimations(ArmoredBaronEntity animatable, long instanceId, AnimationState<ArmoredBaronEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() + 20) * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 360F));
        }
    }

    @Override
    public RenderType getRenderType(ArmoredBaronEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}