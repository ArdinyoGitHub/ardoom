package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.render.block.AzBlockEntityRenderer;
import mod.azure.azurelib.render.block.AzBlockEntityRendererConfig;
import mod.azure.doom.azcompat.GeoBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;

/** Stand-in for the AzureLib 2.x {@code GeoBlockRenderer}: an {@link AzBlockEntityRenderer} configured from a {@link GeoModel}. */
public class GeoBlockRenderer<T extends BlockEntity & GeoBlockEntity> extends AzBlockEntityRenderer<T> {

    protected final GeoModel<T> model;

    public GeoBlockRenderer(GeoModel<T> model) {
        super(AzBlockEntityRendererConfig.<T>builder(model::getModelResource, model::getTextureResource)
                .setAnimatorProvider(() -> new DoomBlockAnimator<>(model))
                .build());
        this.model = model;
    }
}
