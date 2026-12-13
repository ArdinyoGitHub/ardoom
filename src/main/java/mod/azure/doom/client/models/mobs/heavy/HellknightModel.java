package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.HellknightEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class HellknightModel extends GeoModel<HellknightEntity> {

    @Override
    public Identifier getModelResource(HellknightEntity object) {
        return MCDoom.modResource("geo/hellknight.geo.json");
    }

    @Override
    public Identifier getTextureResource(HellknightEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/hellknight-" + (object.getVariant() == 2 ? "64" : "texturemap") + ".png");
    }

    @Override
    public Identifier getAnimationResource(HellknightEntity object) {
        return MCDoom.modResource("animations/baron_hell_animation.json");
    }

    @Override
    public void setCustomAnimations(HellknightEntity animatable, long instanceId, AnimationState<HellknightEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("neck");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX((entityData.headPitch() + 20) * ((float) Math.PI / 360F));
            head.setRotY(entityData.netHeadYaw() * ((float) Math.PI / 340F));
        }
    }

    @Override
    public RenderType getRenderType(HellknightEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}