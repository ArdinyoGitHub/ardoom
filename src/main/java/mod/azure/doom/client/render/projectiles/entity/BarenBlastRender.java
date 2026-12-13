package mod.azure.doom.client.render.projectiles.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.projectiles.BarenBlastModel;
import mod.azure.doom.entities.projectiles.entity.BarenBlastEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;

public class BarenBlastRender extends GeoEntityRenderer<BarenBlastEntity> {

    public BarenBlastRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new BarenBlastModel());
    }

    @Override
    public int getBlockLightLevel(@NotNull BarenBlastEntity entityIn, @NotNull BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, BarenBlastEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        poseStack.scale(animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F);
        super.preRender(poseStack, animatable, model, partialTick);
    }

}