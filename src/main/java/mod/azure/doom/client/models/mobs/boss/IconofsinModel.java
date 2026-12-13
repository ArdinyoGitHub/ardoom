package mod.azure.doom.client.models.mobs.boss;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.IconofsinEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class IconofsinModel extends GeoModel<IconofsinEntity> {

    @Override
    public Identifier getModelResource(IconofsinEntity object) {
        return MCDoom.modResource("geo/icon.geo.json");
    }

    @Override
    public Identifier getTextureResource(IconofsinEntity object) {
        return MCDoom.modResource("textures/entity/iconofsin.png");
    }

    @Override
    public Identifier getAnimationResource(IconofsinEntity object) {
        return MCDoom.modResource("animations/icon.animation.json");
    }

    @Override
    public void setCustomAnimations(IconofsinEntity animatable, long instanceId, AnimationState<IconofsinEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("head");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() - 20) * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 360F));
        }
    }

    @Override
    public RenderType getRenderType(IconofsinEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}