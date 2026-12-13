package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.PossessedScientistEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class PossessedScientistModel extends GeoModel<PossessedScientistEntity> {

    @Override
    public Identifier getModelResource(PossessedScientistEntity object) {
        return MCDoom.modResource("geo/scientistpossessed.geo.json");
    }

    @Override
    public Identifier getTextureResource(PossessedScientistEntity object) {
        return MCDoom.modResource("textures/entity/possessedscientist.png");
    }

    @Override
    public Identifier getAnimationResource(PossessedScientistEntity object) {
        return MCDoom.modResource("animations/possessed_scientist_animation.json");
    }

    @Override
    public void setCustomAnimations(PossessedScientistEntity animatable, long instanceId, AnimationState<PossessedScientistEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("Head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(PossessedScientistEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}