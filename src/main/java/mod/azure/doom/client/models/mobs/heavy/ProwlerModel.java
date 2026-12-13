package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.ProwlerEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ProwlerModel extends GeoModel<ProwlerEntity> {

    @Override
    public Identifier getModelResource(ProwlerEntity object) {
        return MCDoom.modResource("geo/prowler.geo.json");
    }

    @Override
    public Identifier getTextureResource(ProwlerEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/" + (object.getVariant() == 2 ? "prowler_cursed" : "prowler") + ".png");
    }

    @Override
    public Identifier getAnimationResource(ProwlerEntity object) {
        return MCDoom.modResource("animations/imp2016.animation.json");
    }

    @Override
    public void setCustomAnimations(ProwlerEntity animatable, long instanceId, AnimationState<ProwlerEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(ProwlerEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}