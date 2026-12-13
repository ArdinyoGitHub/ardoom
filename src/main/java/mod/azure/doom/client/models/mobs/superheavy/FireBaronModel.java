package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.FireBaronEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class FireBaronModel extends GeoModel<FireBaronEntity> {

    private static final Identifier[] TEX = {MCDoom.modResource(
            "textures/entity/firebaron.png"), MCDoom.modResource("textures/entity/firebaron_1.png"), MCDoom.modResource(
            "textures/entity/firebaron_2.png")};

    @Override
    public Identifier getModelResource(FireBaronEntity object) {
        return MCDoom.modResource("geo/baron2016.geo.json");
    }

    @Override
    public Identifier getTextureResource(FireBaronEntity object) {
        return TEX[(object.getFlameTimer())];
    }

    @Override
    public Identifier getAnimationResource(FireBaronEntity object) {
        return MCDoom.modResource("animations/baron2016.animation.json");
    }

    @Override
    public void setCustomAnimations(FireBaronEntity animatable, long instanceId, AnimationState<FireBaronEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() + 20) * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(FireBaronEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}