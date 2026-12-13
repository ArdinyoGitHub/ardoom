package mod.azure.doom.client.models.mobs.fodder;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierfodder.ZombiemanEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ZombiemanModel extends GeoModel<ZombiemanEntity> {

    @Override
    public Identifier getModelResource(ZombiemanEntity object) {
        return MCDoom.modResource("geo/shotgunzombie.geo.json");
    }

    @Override
    public Identifier getTextureResource(ZombiemanEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/" + (object.getVariant() == 2 ? "zombieman64" : "eternalzombiemen") + ".png");
    }

    @Override
    public Identifier getAnimationResource(ZombiemanEntity object) {
        return MCDoom.modResource("animations/shotgunzombie.animation.json");
    }

    @Override
    public void setCustomAnimations(ZombiemanEntity animatable, long instanceId, AnimationState<ZombiemanEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        var head = getAnimationProcessor().getBone("bipedHead");
        var entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);

        if (head != null) {
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }

    @Override
    public RenderType getRenderType(ZombiemanEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}