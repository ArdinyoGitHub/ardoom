package mod.azure.doom.client.render.tile;

import mod.azure.doom.azcompat.client.GeoBlockRenderer;
import mod.azure.doom.blocks.blockentities.TotemEntity;
import mod.azure.doom.client.models.tile.TotemModel;

public class TotemRender extends GeoBlockRenderer<TotemEntity> {
    public TotemRender() {
        super(new TotemModel());
    }
}