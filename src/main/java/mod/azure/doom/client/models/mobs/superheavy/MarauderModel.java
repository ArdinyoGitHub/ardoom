package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.MarauderEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class MarauderModel extends GeoModel<MarauderEntity> {

    @Override
    public Identifier getModelResource(MarauderEntity object) {
        return MCDoom.modResource("geo/marauder.geo.json");
    }

    @Override
    public Identifier getTextureResource(MarauderEntity object) {
        return MCDoom.modResource("textures/entity/marauder.png");
    }

    @Override
    public Identifier getAnimationResource(MarauderEntity object) {
        return MCDoom.modResource("animations/marauder.animation.json");
    }

    @Override
    public void setCustomAnimations(MarauderEntity animatable, long instanceId, AnimationState<MarauderEntity> animationState) {
        var head = getAnimationProcessor().getBone("h_head_furious");

        if (head != null)
            head.setRotY(animationState.getData(DataTickets.ENTITY_MODEL_DATA).netHeadYaw() * Mth.DEG_TO_RAD);

        super.setCustomAnimations(animatable, instanceId, animationState);
    }

    @Override
    public RenderType getRenderType(MarauderEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}