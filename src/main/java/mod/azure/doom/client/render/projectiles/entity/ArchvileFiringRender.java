package mod.azure.doom.client.render.projectiles.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.doom.client.models.projectiles.ArchvileFiringModel;
import mod.azure.doom.entities.projectiles.entity.DoomFireEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ArchvileFiringRender extends GeoEntityRenderer<DoomFireEntity> {

    public ArchvileFiringRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new ArchvileFiringModel());
    }

    public int getBlockLightLevel(DoomFireEntity entityIn, BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, DoomFireEntity animatable, AzBakedModel model, float partialTick) {
        faceRotation(poseStack, animatable, partialTick);
        poseStack.scale(animatable.tickCount > 2 ? 0.5F : 0.0F, animatable.tickCount > 2 ? 0.5F : 0.0F,
                animatable.tickCount > 2 ? 0.5F : 0.0F);
        super.preRender(poseStack, animatable, model, partialTick);
    }

    public static void faceRotation(PoseStack poseStack, Entity animatable, float partialTick) {
        poseStack.rotate(Axis.YP.rotationDegrees(Mth.lerp(partialTick, animatable.yRotO, animatable.getYRot()) - 90));
        poseStack.rotate(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, animatable.xRotO, animatable.getXRot())));
    }

}