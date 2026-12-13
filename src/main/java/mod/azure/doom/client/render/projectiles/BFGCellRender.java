package mod.azure.doom.client.render.projectiles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.render.entity.AzEntityRenderState;
import mod.azure.azurelib.util.client.RenderUtils;
import mod.azure.doom.MCDoom;
import mod.azure.doom.azcompat.client.GeoEntityRenderer;
import mod.azure.doom.client.models.projectiles.BFGBallModel;
import mod.azure.doom.entities.projectiles.BFGEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * BFG ball plus, like in DOOM, a bright green tracer from the ball to every mob it is hurting within 24 blocks and a
 * soft green glow halo around the ball. Both use the fullbright "eyes" render type so they light up in the dark.
 */
public class BFGCellRender extends GeoEntityRenderer<BFGEntity> {

    private static final RenderType TRACER = RenderTypes.eyes(
            MCDoom.modResource("textures/entity/projectiles/bfg_tracer.png"));
    private static final RenderType GLOW = RenderTypes.eyes(
            MCDoom.modResource("textures/entity/projectiles/bfg_glow.png"));
    /** Height of the ball's visual centre above the entity origin (geo cubes are centred at y = 6 px). */
    private static final float CENTER_Y = 0.375F;
    private static final int MAX_TRACERS = 32;

    public static class BallRenderState extends AzEntityRenderState {
        /** Per target: dx, dy, dz from the ball centre, plus a per-target phase. */
        final List<float[]> tracers = new ArrayList<>();
        float age;
    }

    public BFGCellRender(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new BFGBallModel());
    }

    @Override
    public int getBlockLightLevel(@NotNull BFGEntity entityIn, @NotNull BlockPos partialTicks) {
        return 15;
    }

    @Override
    public void preRender(PoseStack poseStack, BFGEntity animatable, AzBakedModel model, float partialTick) {
        RenderUtils.faceRotation(poseStack, animatable, partialTick);
        super.preRender(poseStack, animatable, model, partialTick);
    }

    /** Keep drawing the tracers while the ball itself is just off screen. */
    @Override
    protected @NotNull AABB getBoundingBoxForCulling(@NotNull BFGEntity entity, float partialTicks) {
        return super.getBoundingBoxForCulling(entity, partialTicks).inflate(BFGEntity.TRACER_RANGE);
    }

    @Override
    public @NotNull AzEntityRenderState createRenderState() {
        return new BallRenderState();
    }

    @Override
    public void extractRenderState(@NotNull BFGEntity ball, @NotNull AzEntityRenderState azState, float partialTick) {
        super.extractRenderState(ball, azState, partialTick);
        var state = (BallRenderState) azState;
        state.tracers.clear();
        state.age = ball.tickCount + partialTick;
        var origin = ball.getPosition(partialTick).add(0, CENTER_Y, 0);
        var targets = ball.level().getEntitiesOfClass(LivingEntity.class, ball.tracerBox(), BFGEntity::isTracerTarget);
        if (targets.size() > MAX_TRACERS) {
            targets.sort(Comparator.comparingDouble(ball::distanceToSqr));
            targets = targets.subList(0, MAX_TRACERS);
        }
        for (var target : targets) {
            var end = target instanceof EnderDragon dragon
                    ? dragon.head.getPosition(partialTick).add(0, dragon.head.getBbHeight() / 2D, 0)
                    : target.getPosition(partialTick).add(0, target.getBbHeight() / 2D, 0);
            var d = end.subtract(origin);
            state.tracers.add(new float[]{(float) d.x, (float) d.y, (float) d.z, (target.getId() * 0.618F) % 1F});
        }
    }

    @Override
    public void submit(@NotNull AzEntityRenderState azState, @NotNull PoseStack poseStack, @NotNull SubmitNodeCollector collector, @NotNull CameraRenderState camera) {
        super.submit(azState, poseStack, collector, camera);
        if (!(azState instanceof BallRenderState state)) return;
        poseStack.pushPose();
        poseStack.translate(0F, CENTER_Y, 0F);
        submitGlow(state, poseStack, collector, camera);
        for (var tracer : state.tracers)
            submitTracer(tracer, state.age, poseStack, collector);
        poseStack.popPose();
    }

    /** Camera-facing green halo, slowly pulsing. */
    private static void submitGlow(BallRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        var size = 3.2F + 0.35F * Mth.sin(state.age * 0.6F);
        poseStack.pushPose();
        poseStack.rotate(camera.orientation);
        poseStack.scale(size, size, size);
        collector.submitCustomGeometry(poseStack, GLOW, (pose, buffer) -> {
            glowVertex(buffer, pose, -0.5F, -0.5F, 0, 1);
            glowVertex(buffer, pose, 0.5F, -0.5F, 1, 1);
            glowVertex(buffer, pose, 0.5F, 0.5F, 1, 0);
            glowVertex(buffer, pose, -0.5F, 0.5F, 0, 0);
        });
        poseStack.popPose();
    }

    private static void glowVertex(VertexConsumer buffer, PoseStack.Pose pose, float x, float y, float u, float v) {
        buffer.addVertex(pose, x, y, 0F).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(0xF000F0).setNormal(pose, 0F, 1F, 0F);
    }

    /** A thin six-sided tube from the ball to the target with a scrolling, flickering texture. */
    private static void submitTracer(float[] tracer, float age, PoseStack poseStack, SubmitNodeCollector collector) {
        float x = tracer[0], y = tracer[1], z = tracer[2], phase = tracer[3];
        var horizontal = Mth.sqrt(x * x + z * z);
        var length = Mth.sqrt(x * x + y * y + z * z);
        if (length < 0.5F) return;
        var radius = 0.07F + 0.03F * Mth.sin(age * 1.7F + phase * Mth.TWO_PI);
        var v0 = -age * 0.15F + phase;
        var v1 = v0 + length / 4F;

        poseStack.pushPose();
        poseStack.rotate(Axis.YP.rotation((float) (-Math.atan2(z, x)) - Mth.HALF_PI));
        poseStack.rotate(Axis.XP.rotation((float) (-Math.atan2(horizontal, y)) - Mth.HALF_PI));
        // the inner core is narrower and whiter, the outer shell wider and fainter
        drawTube(poseStack, collector, length, radius, v0, v1, 0xFFFFFFFF);
        drawTube(poseStack, collector, length, radius * 2.6F, v0 * 0.7F, v1 * 0.7F, 0x9960FF40);
        poseStack.popPose();
    }

    private static void drawTube(PoseStack poseStack, SubmitNodeCollector collector, float length, float radius, float v0, float v1, int color) {
        collector.submitCustomGeometry(poseStack, TRACER, (pose, buffer) -> {
            final int sides = 6;
            var lastX = 0F;
            var lastY = radius;
            for (var i = 1; i <= sides; i++) {
                var angle = i * Mth.TWO_PI / sides;
                var px = Mth.sin(angle) * radius;
                var py = Mth.cos(angle) * radius;
                var u0 = (i - 1) / (float) sides;
                var u1 = i / (float) sides;
                tracerVertex(buffer, pose, lastX, lastY, 0F, u0, v0, color);
                tracerVertex(buffer, pose, lastX, lastY, length, u0, v1, color);
                tracerVertex(buffer, pose, px, py, length, u1, v1, color);
                tracerVertex(buffer, pose, px, py, 0F, u1, v0, color);
                lastX = px;
                lastY = py;
            }
        });
    }

    private static void tracerVertex(VertexConsumer buffer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int color) {
        buffer.addVertex(pose, x, y, z).setColor(color).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(0xF000F0).setNormal(pose, 0F, -1F, 0F);
    }
}
