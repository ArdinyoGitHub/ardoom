package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.model.AzBone;
import org.jetbrains.annotations.Nullable;

/** What {@code GeoModel#getAnimationProcessor()} returns: bone lookup on the model being animated right now. */
public class BoneLookup {

    private @Nullable AzBakedModel model;

    void setModel(@Nullable AzBakedModel model) {
        this.model = model;
    }

    public @Nullable AzBone getBone(String name) {
        return model == null ? null : model.getBoneOrNull(name);
    }
}
