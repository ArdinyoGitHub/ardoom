package net.ardao.sillydoommod.guitar;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import org.jspecify.annotations.Nullable;

/**
 * Draws the hung guitar flat against the wall like an item frame does, but bigger (about 1.6 blocks tall) and turned
 * so the neck points up and the body hangs down.
 */
@EventBusSubscriber(modid = "silly_doom_mod", value = Dist.CLIENT)
public class GuitarMountRenderer implements BlockEntityRenderer<GuitarMountBlockEntity, GuitarMountRenderer.State> {

    /** Guitar textures run from the neck (bottom-left) to the body (top-right); 135° clockwise puts the body down. */
    private static final float ROTATION = 135.0F;
    private static final float SCALE = 1.15F;

    public static class State extends BlockEntityRenderState {
        final ItemStackRenderState item = new ItemStackRenderState();
        Direction facing = Direction.NORTH;
    }

    private final ItemModelResolver itemModelResolver;

    public GuitarMountRenderer(BlockEntityRendererProvider.Context context) {
        this.itemModelResolver = context.itemModelResolver();
    }

    @SubscribeEvent
    public static void registerRenderer(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(GuitarWall.MOUNT_ENTITY.get(), GuitarMountRenderer::new);
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(GuitarMountBlockEntity mount, State state, float partialTicks, Vec3 cameraPosition,
                                   ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(mount, state, partialTicks, cameraPosition, breakProgress);
        state.facing = mount.getBlockState().getValue(GuitarMountBlock.FACING);
        itemModelResolver.updateForTopItem(state.item, mount.getGuitar(), ItemDisplayContext.FIXED, mount.getLevel(),
                null, (int) mount.getBlockPos().asLong());
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.item.isEmpty()) return;
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.rotateDegrees(Axis.YP, 180.0F - state.facing.toYRot());
        // local +Z points into the wall; keep the guitar just off its surface
        poseStack.translate(0.0F, 0.0F, 0.43F);
        poseStack.rotateDegrees(Axis.ZP, ROTATION);
        poseStack.scale(SCALE, SCALE, SCALE);
        state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }

    /** The guitar sticks out of its block, so keep drawing it when only the guitar is on screen. */
    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }
}
