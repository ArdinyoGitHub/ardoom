package mod.azure.doom.client.render.projectiles.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.projectiles.GladiatorMaceModel;
import mod.azure.doom.entities.projectiles.entity.GladiatorMaceEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;

public class GladiatorMaceRender extends GeoEntityRenderer<GladiatorMaceEntity> {

    public GladiatorMaceRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new GladiatorMaceModel());
    }

    public int getBlockLightLevel(@NotNull GladiatorMaceEntity entityIn, @NotNull BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, GladiatorMaceEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        poseStack.scale(animatable.tickCount > 2 ? 1.0F : 0.0F, animatable.tickCount > 2 ? 1.0F : 0.0F, animatable.tickCount > 2 ? 1.0F : 0.0F);
        super.preRender(poseStack, animatable, model, partialTick);
    }

}