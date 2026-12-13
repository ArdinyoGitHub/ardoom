package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.CacodemonEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class CacodemonModel extends GeoModel<CacodemonEntity> {

    @Override
    public Identifier getModelResource(CacodemonEntity object) {
        return MCDoom.modResource(
                "geo/" + (object.getVariant() == 1 ? "cacodemon64" : object.getVariant() >= 3 ? "cacodemoneternal" : "cacodemon") + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(CacodemonEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/" + (object.getVariant() == 1 ? "cacodemon64" : object.getVariant() == 3 ? "cacodemoneternal" : object.getVariant() == 4 ? "cacodemon2016" : "cacodemon") + ".png");
    }

    @Override
    public Identifier getAnimationResource(CacodemonEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "animations/" + (object.getVariant() == 3 ? "cacodemoneternal." : "cacodemon_") + "animation.json");
    }

    @Override
    public void setCustomAnimations(CacodemonEntity animatable, long instanceId, AnimationState<CacodemonEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("body");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(CacodemonEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}