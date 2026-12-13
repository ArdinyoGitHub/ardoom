package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.CarcassEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class CarcassModel extends GeoModel<CarcassEntity> {

    @Override
    public Identifier getModelResource(CarcassEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID, "geo/carcass.geo.json");
    }

    @Override
    public Identifier getTextureResource(CarcassEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID, "textures/entity/carcass.png");
    }

    @Override
    public Identifier getAnimationResource(CarcassEntity object) {
        return MCDoom.modResource("animations/carcass.animation.json");
    }

    @Override
    public RenderType getRenderType(CarcassEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

    @Override
    public void setCustomAnimations(CarcassEntity animatable, long instanceId, AnimationState<CarcassEntity> animationState) {
        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }

        super.setCustomAnimations(animatable, instanceId, animationState);
    }

}