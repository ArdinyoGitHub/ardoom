package mod.azure.doom.azcompat.client;

import com.mojang.blaze3d.vertex.PoseStack;
import mod.azure.azurelib.model.AzBone;
import mod.azure.azurelib.render.AzRendererPipelineContext;
import mod.azure.azurelib.render.layer.AzBlockAndItemLayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Stand-in for the AzureLib 2.x {@code BlockAndItemGeoLayer}: renders an item on a bone, keeping the 2.x override
 * points ({@link #getStackForBone}, {@link #renderStackForBone}). The buffer source argument is always {@code null};
 * call {@code super.renderStackForBone} to draw.
 */
public class BlockAndItemGeoLayer<T> extends AzBlockAndItemLayer<UUID, T> {

    private @Nullable AzRendererPipelineContext<UUID, T> current;

    public BlockAndItemGeoLayer(Object renderer) {
        super();
    }

    protected @Nullable ItemStack getStackForBone(AzBone bone, T animatable) {
        return null;
    }

    protected void renderStackForBone(PoseStack poseStack, AzBone bone, ItemStack stack, T animatable,
                                      @Nullable Object bufferSource, float partialTick, int packedLight, int packedOverlay) {
        if (current != null)
            super.renderItemForBone(current, bone, stack, animatable);
    }

    @Override
    public ItemStack itemStackForBone(AzBone bone, T animatable) {
        return getStackForBone(bone, animatable);
    }

    @Override
    protected void renderItemForBone(AzRendererPipelineContext<UUID, T> context, AzBone bone, ItemStack itemStack, T animatable) {
        current = context;
        try {
            renderStackForBone(context.poseStack(), bone, itemStack, animatable, null, context.partialTick(),
                    context.packedLight(), context.packedOverlay());
        } finally {
            current = null;
        }
    }
}
