package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.render.layer.AzAutoGlowingLayer;

import java.util.UUID;

/** Stand-in for the AzureLib 2.x {@code AutoGlowingGeoLayer}: draws the {@code _glowmask} texture fullbright. */
public class AutoGlowingGeoLayer<T> extends AzAutoGlowingLayer<UUID, T> {

    public AutoGlowingGeoLayer(Object renderer) {
        super();
    }
}
