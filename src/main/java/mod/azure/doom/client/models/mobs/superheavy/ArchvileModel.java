package mod.azure.doom.client.models.mobs.superheavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.DataTickets;
import mod.azure.azurelib.model.AzBone;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tiersuperheavy.ArchvileEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ArchvileModel extends GeoModel<ArchvileEntity> {

    private static final Identifier[] TEX = {MCDoom.modResource(
            "textures/entity/archvile_flame_1.png"), MCDoom.modResource(
            "textures/entity/archvile_flame_2.png"), MCDoom.modResource(
            "textures/entity/archvile_flame_3.png"), MCDoom.modResource(
            "textures/entity/archvile_flame_4.png"), MCDoom.modResource(
            "textures/entity/archvile_flame_5.png"), MCDoom.modResource(
            "textures/entity/archvile_flame_6.png"), MCDoom.modResource("textures/entity/archvile_flame_7.png"),
            MCDoom.modResource("textures/entity/archvile_flame_8.png")};

    @Override
    public Identifier getModelResource(ArchvileEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "geo/" + (object.getVariant() == 1 ? "archvile" : "archvileeternal") + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(ArchvileEntity object) {
        return (object.getVariant() == 1 ? (object.getAttckingState() == 1 ? TEX[(object.getFlameTimer())] : MCDoom.modResource(
                "textures/entity/archvile.png")) : MCDoom.modResource("textures/entity/archvileeternal.png"));
    }

    @Override
    public Identifier getAnimationResource(ArchvileEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "animations/" + (object.getVariant() == 1 ? "archvile_" : "archvileeternal.") + "animation.json");
    }

    @Override
    public RenderType getRenderType(ArchvileEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

    @Override
    public void setCustomAnimations(ArchvileEntity animatable, long instanceId, AnimationState<ArchvileEntity> animationState) {
        AzBone body1 = getAnimationProcessor().getBone("thighs");
        AzBone body2 = getAnimationProcessor().getBone("root");

        if (animatable.getVariant() == 1)
            if (body1 != null)
                body1.setRotY(animationState.getData(DataTickets.ENTITY_MODEL_DATA).netHeadYaw() * Mth.DEG_TO_RAD);

        if (animatable.getVariant() == 2)
            if (body2 != null)
                body2.setRotY(animationState.getData(DataTickets.ENTITY_MODEL_DATA).netHeadYaw() * Mth.DEG_TO_RAD);

        super.setCustomAnimations(animatable, instanceId, animationState);
    }
}