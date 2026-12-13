package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.MancubusEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class MancubusModel extends GeoModel<MancubusEntity> {

    public String classic = "mancubus";
    public String classiccyber = "cyber_mancubus";
    public String d64 = "mancubus64";
    public String d2016 = "mancubus2016";
    public String d2016cyber = "cybermancubus2016";

    @Override
    public Identifier getModelResource(MancubusEntity object) {
        return MCDoom.modResource(
                "geo/" + (object.getVariant() == 2 ? d64 : object.getVariant() == 3 ? d2016 : object.getVariant() == 4 ? classic : object.getVariant() == 5 ? d2016 : classic) + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(MancubusEntity object) {
        return MCDoom.modResource(
                "textures/entity/" + (object.getVariant() == 2 ? d64 : object.getVariant() == 3 ? d2016 : object.getVariant() == 4 ? classiccyber : object.getVariant() == 5 ? d2016cyber : classic) + ".png");
    }

    @Override
    public Identifier getAnimationResource(MancubusEntity object) {
        return MCDoom.modResource("animations/mancubus_animation.json");
    }

    @Override
    public void setCustomAnimations(MancubusEntity animatable, long instanceId, AnimationState<MancubusEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(MancubusEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}