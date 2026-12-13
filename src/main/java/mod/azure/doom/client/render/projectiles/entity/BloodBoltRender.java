package mod.azure.doom.client.render.projectiles.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.projectiles.BloodBoltModel;
import mod.azure.doom.entities.projectiles.entity.BloodBoltEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class BloodBoltRender extends GeoEntityRenderer<BloodBoltEntity> {

    public BloodBoltRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new BloodBoltModel());
    }

    @Override
    public void preRender(PoseStack poseStack, BloodBoltEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        poseStack.scale(animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F);
        super.preRender(poseStack, animatable, model, partialTick);
    }
}