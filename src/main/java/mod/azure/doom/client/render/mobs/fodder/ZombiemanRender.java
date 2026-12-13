package mod.azure.doom.client.render.mobs.fodder;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mod.azure.doom.azcompat.client.BlockAndItemGeoLayer;
import mod.azure.azurelib.model.AzBone;
import mod.azure.doom.client.models.mobs.fodder.ZombiemanModel;
import mod.azure.doom.client.render.mobs.DoomMobRender;
import mod.azure.doom.entities.tierfodder.ZombiemanEntity;
import mod.azure.doom.platform.Services;
import mod.azure.doom.registry.DoomItems;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class ZombiemanRender extends DoomMobRender<ZombiemanEntity> {

    public ZombiemanRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new ZombiemanModel());
        addRenderLayer(new BlockAndItemGeoLayer<>(this) {
            @Nullable
            @Override
            protected ItemStack getStackForBone(AzBone bone, ZombiemanEntity animatable) {
                return switch (bone.getName()) {
                    case "bipedLeftArm_1" -> new ItemStack(DoomItems.PISTOL.get());
                    default -> null;
                };
            }

            @Override
            protected ItemDisplayContext getTransformTypeForStack(AzBone bone, ItemStack stack, ZombiemanEntity animatable) {
                return switch (bone.getName()) {
                    default -> ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
                };
            }

            @Override
            protected void renderStackForBone(PoseStack poseStack, AzBone bone, ItemStack stack, ZombiemanEntity animatable, Object bufferSource, float partialTick, int packedLight, int packedOverlay) {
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