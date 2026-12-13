package mod.azure.doom.client.models.tile;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.blocks.blockentities.GunBlockEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class GunCraftingModel extends GeoModel<GunBlockEntity> {
    @Override
    public Identifier getAnimationResource(GunBlockEntity entity) {
        return MCDoom.modResource("animations/gun_table.animation.json");
    }

    @Override
    public Identifier getModelResource(GunBlockEntity animatable) {
        return MCDoom.modResource("geo/gun_table.geo.json");
    }

    @Override
    public Identifier getTextureResource(GunBlockEntity entity) {
        return MCDoom.modResource("textures/block/gun_table.png");
    }

    @Override
    public RenderType getRenderType(GunBlockEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
