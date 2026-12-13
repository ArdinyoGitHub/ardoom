package mod.azure.doom.client.render.projectiles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.projectiles.GrenadeModel;
import mod.azure.doom.entities.projectiles.GrenadeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;

public class GrenadeRender extends GeoEntityRenderer<GrenadeEntity> {

    public GrenadeRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new GrenadeModel());
    }

    @Override
    public int getBlockLightLevel(@NotNull GrenadeEntity entityIn, @NotNull BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, GrenadeEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        poseStack.scale(animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F);
        super.preRender(poseStack, animatable, model, partialTick);
    }

}