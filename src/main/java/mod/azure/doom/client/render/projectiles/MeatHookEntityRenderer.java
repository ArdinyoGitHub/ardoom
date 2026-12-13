package mod.azure.doom.client.render.projectiles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.render.entity.AzEntityRenderState;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.doom.MCDoom;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.doom.client.models.projectiles.MeatHookEntityModel;
import mod.azure.doom.entities.projectiles.MeatHookEntity;
import mod.azure.doom.items.weapons.DoomBaseItem;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public class MeatHookEntityRenderer extends GeoEntityRenderer<MeatHookEntity> {
    private static final RenderType CHAIN_LAYER = RenderTypes.entityCutout(
            MCDoom.modResource("textures/entity/chain.png"));
    private static final RenderType PLASMA_LAYER = RenderTypes.entityCutout(
            MCDoom.modResource("textures/entity/plasma_beam.png"));

    /** Chain from the hook back to its owner, captured in the extract phase (the entity is not readable in submit). */
    public static class HookRenderState extends AzEntityRenderState {
        boolean drawChain;
        boolean plasma;
        float distanceX;
        float distanceY;
        float distanceZ;
        float age;
    }

    public MeatHookEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new MeatHookEntityModel());
    }

    @Override
    public int getBlockLightLevel(@NotNull MeatHookEntity entityIn, @NotNull BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, MeatHookEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        if (animatable.getVariant() == 1) poseStack.scale(0, 0, 0);
        super.preRender(poseStack, animatable, model, partialTick);
    }

    @Override
    public @NotNull AzEntityRenderState createRenderState() {
        return new HookRenderState();
    }

    @Override
    public void extractRenderState(@NotNull MeatHookEntity hookshot, @NotNull AzEntityRenderState azState, float partialTick) {
        super.extractRenderState(hookshot, azState, partialTick);
        var state = (HookRenderState) azState;
        state.drawChain = false;
        if (hookshot.getVariant() != 1 && hookshot.getOwner() instanceof Player player && player.getMainHandItem().getItem() instanceof DoomBaseItem) {
            var bodyYawToRads = Math.toRadians(player.yBodyRot);
            var radius = MCDoom.config.enable_noncenter ? -0.8D : 0.0D;
            var startX = player.getX() + radius * Math.cos(bodyYawToRads);
            var startY = player.getY() + (player.getBbHeight() / 2D);
            var startZ = player.getZ() + radius * Math.sin(bodyYawToRads);
            state.drawChain = true;
            state.plasma = hookshot.getVariant() == 1;
            state.distanceX = (float) (startX - hookshot.getX());
            state.distanceY = (float) (startY - hookshot.getY());
            state.distanceZ = (float) (startZ - hookshot.getZ());
            state.age = hookshot.tickCount + partialTick;
        }
    }

    @Override
    public void submit(@NotNull AzEntityRenderState azState, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector collector, @NotNull CameraRenderState camera) {
        super.submit(azState, poseStack, collector, camera);
        if (azState instanceof HookRenderState state && state.drawChain)
            submitChain(state, poseStack, collector);
    }

    private static void submitChain(HookRenderState state, PoseStack poseStack, SubmitNodeCollector collector) {
        float x = state.distanceX, y = state.distanceY, z = state.distanceZ;
        var lengthXY = Mth.sqrt(x * x + z * z);
        var squaredLength = x * x + y * y + z * z;
        var length = Mth.sqrt(squaredLength);
        var layer = state.plasma ? PLASMA_LAYER : CHAIN_LAYER;
        var light = state.lightCoords;
        var minV = 0.0F - state.age * 0.01F;
        var maxV = length / 8F - state.age * 0.01F;

        poseStack.pushPose();
        poseStack.rotate(Axis.YP.rotation((float) (-Math.atan2(z, x)) - 1.5707964F));
        poseStack.rotate(Axis.XP.rotation((float) (-Math.atan2(lengthXY, y)) - 1.5707964F));
        poseStack.rotate(Axis.ZP.rotation(25));
        poseStack.pushPose();
        poseStack.translate(0.015, -0.2, 0);
        collector.submitCustomGeometry(poseStack, layer, (pose, buffer) -> chainQuad(pose, buffer, length, minV, maxV, light));
        poseStack.popPose();
        poseStack.rotate(Axis.ZP.rotation(90));
        poseStack.translate(-0.015, -0.2, 0);
        collector.submitCustomGeometry(poseStack, layer, (pose, buffer) -> chainQuad(pose, buffer, length, minV, maxV, light));
        poseStack.popPose();
    }

    private static void chainQuad(PoseStack.Pose pose, VertexConsumer buffer, float length, float minV, float maxV, int light) {
        var vertX1 = 0F;
        var vertY1 = 0.25F;
        var vertX2 = Mth.sin(6.2831855F) * 0.125F;
        var vertY2 = Mth.cos(6.2831855F) * 0.125F;
        var minU = 0F;
        var maxU = 0.1875F;
        buffer.addVertex(pose, vertX1, vertY1, 0F).setColor(0, 0, 0, 255).setUv(minU, minV)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0.0F, -1.0F, 0.0F);
        buffer.addVertex(pose, vertX1, vertY1, length).setColor(255, 255, 255, 255).setUv(minU, maxV)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0.0F, -1.0F, 0.0F);
        buffer.addVertex(pose, vertX2, vertY2, length).setColor(255, 255, 255, 255).setUv(maxU, maxV)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0.0F, -1.0F, 0.0F);
        buffer.addVertex(pose, vertX2, vertY2, 0F).setColor(0, 0, 0, 255).setUv(maxU, minV)
                .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0.0F, -1.0F, 0.0F);
    }
}
