package mod.azure.doom.client.models.tile;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.blocks.blockentities.TotemEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class TotemModel extends GeoModel<TotemEntity> {
    @Override
    public Identifier getAnimationResource(TotemEntity entity) {
        return MCDoom.modResource("animations/totem.animation.json");
    }

    @Override
    public Identifier getModelResource(TotemEntity animatable) {
        return MCDoom.modResource("geo/totem.geo.json");
    }

    @Override
    public Identifier getTextureResource(TotemEntity entity) {
        return MCDoom.modResource("textures/block/totem.png");
    }

    @Override
    public RenderType getRenderType(TotemEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
