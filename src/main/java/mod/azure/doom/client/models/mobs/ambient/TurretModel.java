package mod.azure.doom.client.models.mobs.ambient;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierambient.TurretEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class TurretModel extends GeoModel<TurretEntity> {

    @Override
    public Identifier getModelResource(TurretEntity object) {
        return MCDoom.modResource("geo/turret.geo.json");
    }

    @Override
    public Identifier getTextureResource(TurretEntity object) {
        return MCDoom.modResource("textures/entity/turret.png");
    }

    @Override
    public Identifier getAnimationResource(TurretEntity object) {
        return MCDoom.modResource("animations/turret.animation.json");
    }

    @Override
    public void setCustomAnimations(TurretEntity animatable, long instanceId, AnimationState<TurretEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("eye");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 360F));
        }
    }

    @Override
    public RenderType getRenderType(TurretEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}