package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.PossessedSoldierEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class PossessedSoldierModel extends GeoModel<PossessedSoldierEntity> {

    private static final Identifier[] TEX = {MCDoom.modResource(
            "textures/entity/possessedsoldier-eternal_flames_1.png"), MCDoom.modResource(
            "textures/entity/possessedsoldier-eternal_flames_2.png")};

    @Override
    public Identifier getModelResource(PossessedSoldierEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "geo/" + (object.getVariant() == 3 ? "possessedsoldier-shield" : object.getVariant() == 2 ? "possessedsoldier-eternal" : "possessedsoldier") + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(PossessedSoldierEntity object) {
        return (object.getVariant() == 2 && object.isAggressive() ? TEX[(object.getFlameTimer())] : object.getVariant() == 2 && !object.isAggressive() ? MCDoom.modResource(
                "textures/entity/possessedsoldier-eternal.png") : object.getVariant() == 3 ? MCDoom.modResource(
                "textures/entity/possessedsoldier-shield.png") : MCDoom.modResource(
                "textures/entity/possessedsoldier.png"));
    }

    @Override
    public Identifier getAnimationResource(PossessedSoldierEntity object) {
        return MCDoom.modResource("animations/possessedsoldier.animation.json");
    }

    @Override
    public void setCustomAnimations(PossessedSoldierEntity animatable, long instanceId, AnimationState<PossessedSoldierEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(PossessedSoldierEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}