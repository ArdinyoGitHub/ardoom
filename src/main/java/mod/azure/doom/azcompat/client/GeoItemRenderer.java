package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.render.item.AzItemRenderer;
import mod.azure.azurelib.render.layer.AzRenderLayer;
import mod.azure.azurelib.render.item.AzItemRendererConfig;
import mod.azure.doom.azcompat.GeoItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.UUID;

/**
 * Stand-in for the AzureLib 2.x {@code GeoItemRenderer}: an {@link AzItemRenderer} configured from a {@link GeoModel}.
 * Register it with {@code AzItemRendererRegistry} and give the item an {@code azurelib:azurelib} special model.
 */
public class GeoItemRenderer<T extends Item & GeoItem> extends AzItemRenderer {

    protected final GeoModel<T> model;
    private final List<AzRenderLayer<UUID, ItemStack>> layers;

    public GeoItemRenderer(GeoModel<T> model) {
        this(model, AzItemRendererConfig.builder(stack -> model.getModelResource(item(stack)), stack -> model.getTextureResource(item(stack))));
    }

    private GeoItemRenderer(GeoModel<T> model, AzItemRendererConfig.Builder builder) {
        super(builder
                .setAnimatorProvider(() -> new DoomItemAnimator<>(model))
                .setRenderType(stack -> model.getRenderType(item(stack), model.getTextureResource(item(stack))))
                .useNewOffset(true)
                .build());
        this.model = model;
        this.layers = builder.renderLayers;
    }

    public GeoItemRenderer<T> addRenderLayer(AzRenderLayer<UUID, ItemStack> layer) {
        layers.add(layer);
        return this;
    }

    @SuppressWarnings("unchecked")
    private static <T> T item(ItemStack stack) {
        return (T) stack.getItem();
    }
}
