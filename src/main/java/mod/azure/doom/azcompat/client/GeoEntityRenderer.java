package mod.azure.doom.azcompat.client;

import com.mojang.blaze3d.vertex.PoseStack;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.render.AzLayerRenderer;
import mod.azure.azurelib.render.AzRendererPipeline;
import mod.azure.azurelib.render.entity.AzEntityModelRenderer;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.render.entity.AzEntityRendererPipeline;
import mod.azure.azurelib.render.layer.AzRenderLayer;
import mod.azure.doom.azcompat.GeoAnimatable;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Stand-in for the AzureLib 2.x {@code GeoEntityRenderer}: an {@link AzEntityRenderer} configured from a
 * {@link GeoModel}, keeping the 2.x override points MCDoom uses ({@link #applyRotations},
 * {@link #getDeathMaxRotation}, {@link #getMotionAnimThreshold}, {@link #addRenderLayer}).
 */
public class GeoEntityRenderer<T extends Entity & GeoAnimatable> extends AzEntityRenderer<T> {

    /** Lets the config's lambdas, built before {@code super()}, call back into this renderer. */
    private static final class Self<T extends Entity & GeoAnimatable> {
        GeoEntityRenderer<T> renderer;
    }

    protected final GeoModel<T> model;
    private final List<AzRenderLayer<UUID, T>> layers;

    public GeoEntityRenderer(EntityRendererProvider.Context context, GeoModel<T> model) {
        this(context, model, new Self<>());
    }

    private GeoEntityRenderer(EntityRendererProvider.Context context, GeoModel<T> model, Self<T> self) {
        this(context, model, self, AzEntityRendererConfig.<T>builder(model::getModelResource, model::getTextureResource));
    }

    @SuppressWarnings("unchecked")
    private GeoEntityRenderer(EntityRendererProvider.Context context, GeoModel<T> model, Self<T> self, AzEntityRendererConfig.Builder<T> builder) {
        super((AzEntityRendererConfig<T>) builder
                .setAnimatorProvider(() -> new DoomAnimator<>(model, self.renderer.getMotionAnimThreshold(null)))
                .setRenderType(animatable -> model.getRenderType(animatable, model.getTextureResource(animatable)))
                .setDeathMaxRotation(animatable -> self.renderer.getDeathMaxRotation(animatable))
                .setModelRenderer((pipeline, layer) -> new ModelRenderer<>(self, pipeline, layer))
                .setPrerenderEntry(pipelineContext -> {
                    self.renderer.preRender(pipelineContext.poseStack(), pipelineContext.animatable(), pipelineContext.bakedModel(), pipelineContext.partialTick());
                    return pipelineContext;
                })
                .build(), context);
        self.renderer = this;
        this.model = model;
        this.layers = builder.renderLayers;
    }

    public GeoModel<T> getGeoModel() {
        return model;
    }

    public GeoEntityRenderer<T> addRenderLayer(AzRenderLayer<UUID, T> layer) {
        layers.add(layer);
        return this;
    }

    @Override
    public @NotNull Identifier getTextureLocation(@NotNull T animatable) {
        return model.getTextureResource(animatable);
    }

    protected void applyRotations(T animatable, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTick) {
        defaultRotations.apply(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
    }

    /** 2.x {@code preRender} hook (buffer arguments dropped): runs before the model is drawn, e.g. to hide bones. */
    public void preRender(PoseStack poseStack, T animatable, AzBakedModel model, float partialTick) {}

    protected float getDeathMaxRotation(T animatable) {
        return 90F;
    }

    /** Called with {@code null} once per animator; MCDoom never depends on the animatable here. */
    public float getMotionAnimThreshold(T animatable) {
        return 0.015F;
    }

    @FunctionalInterface
    private interface Rotations<T> {
        void apply(T animatable, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTick);
    }

    private Rotations<T> defaultRotations = (a, p, age, yaw, pt) -> {};

    private static final class ModelRenderer<T extends Entity & GeoAnimatable> extends AzEntityModelRenderer<T> {

        private final Self<T> self;

        @SuppressWarnings("unchecked")
        ModelRenderer(Self<T> self, AzRendererPipeline<UUID, T> pipeline, AzLayerRenderer<UUID, T> layer) {
            super((AzEntityRendererPipeline<T>) pipeline, layer);
            this.self = self;
        }

        @Override
        protected void applyRotations(T animatable, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTick, float nativeScale) {
            var renderer = self.renderer;
            renderer.defaultRotations = (a, p, age, yaw, pt) -> super.applyRotations(a, p, age, yaw, pt, nativeScale);
            renderer.applyRotations(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
        }
    }
}
