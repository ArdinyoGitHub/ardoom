package mod.azure.doom.client.render.item;

import mod.azure.doom.azcompat.client.GeoItemRenderer;
import mod.azure.doom.client.models.items.GunCraftingItemModel;
import mod.azure.doom.items.blockitems.DoomBlockItem;

public class GunCraftingItemRender extends GeoItemRenderer<DoomBlockItem> {

    public GunCraftingItemRender() {
        super(new GunCraftingItemModel());
    }

}