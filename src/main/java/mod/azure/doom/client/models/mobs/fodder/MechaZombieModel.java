package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.MechaZombieEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class MechaZombieModel extends GeoModel<MechaZombieEntity> {

    @Override
    public Identifier getModelResource(MechaZombieEntity object) {
        return MCDoom.modResource("geo/mechazombie.geo.json");
    }

    @Override
    public Identifier getTextureResource(MechaZombieEntity object) {
        return MCDoom.modResource("textures/entity/mechazombie.png");
    }

    @Override
    public Identifier getAnimationResource(MechaZombieEntity object) {
        return MCDoom.modResource("animations/mechazombie_animation.json");
    }

    @Override
    public void setCustomAnimations(MechaZombieEntity animatable, long instanceId, AnimationState<MechaZombieEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(MechaZombieEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}