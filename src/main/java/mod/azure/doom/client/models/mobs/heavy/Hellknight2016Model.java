package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.Hellknight2016Entity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class Hellknight2016Model extends GeoModel<Hellknight2016Entity> {

    @Override
    public Identifier getModelResource(Hellknight2016Entity object) {
        return MCDoom.modResource("geo/hellknight2016.geo.json");
    }

    @Override
    public Identifier getTextureResource(Hellknight2016Entity object) {
        return MCDoom.modResource("textures/entity/hellknight2016.png");
    }

    @Override
    public Identifier getAnimationResource(Hellknight2016Entity object) {
        return MCDoom.modResource("animations/hellknight2016_animation.json");
    }

    @Override
    public void setCustomAnimations(Hellknight2016Entity animatable, long instanceId, AnimationState<Hellknight2016Entity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() + 85) * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(Hellknight2016Entity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}