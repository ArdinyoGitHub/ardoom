package mod.azure.doom.client.render.mobs.fodder;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mod.azure.doom.azcompat.client.BlockAndItemGeoLayer;
import mod.azure.azurelib.model.AzBone;
import mod.azure.doom.client.models.mobs.fodder.ShotgunguyModel;
import mod.azure.doom.client.render.mobs.DoomMobRender;
import mod.azure.doom.entities.tierfodder.ShotgunguyEntity;
import mod.azure.doom.platform.Services;
import mod.azure.doom.registry.DoomItems;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class ShotgunguyRender extends DoomMobRender<ShotgunguyEntity> {

    public ShotgunguyRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new ShotgunguyModel());
        addRenderLayer(new BlockAndItemGeoLayer<>(this) {
            @Nullable
            @Override
            protected ItemStack getStackForBone(AzBone bone, ShotgunguyEntity animatable) {
                return switch (bone.getName()) {
                    case "bipedLeftArm_1" -> new ItemStack(DoomItems.SG.get());
                    default -> null;
                };
            }

            @Override
            protected ItemDisplayContext getTransformTypeForStack(AzBone bone, ItemStack stack, ShotgunguyEntity animatable) {
                return switch (bone.getName()) {
                    default -> ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
                };
            }

            @Override
            protected void renderStackForBone(PoseStack poseStack, AzBone bone, ItemStack stack, ShotgunguyEntity animatable, Object bufferSource, float partialTick, int packedLight, int packedOverlay) {
                poseStack.rotate(Axis.XP.rotationDegrees(-110));
                poseStack.rotate(Axis.YP.rotationDegrees(0));
                poseStack.rotate(Axis.ZP.rotationDegrees(0));
                poseStack.translate(0.0D, 0.0D, -0.4D);
                super.renderStackForBone(poseStack, bone, stack, animatable, bufferSource, partialTick, packedLight,
                        packedOverlay);
            }
        });
    }

}