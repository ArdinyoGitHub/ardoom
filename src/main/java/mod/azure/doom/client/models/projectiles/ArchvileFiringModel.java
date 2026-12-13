package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.DoomFireEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ArchvileFiringModel extends GeoModel<DoomFireEntity> {
    @Override
    public Identifier getModelResource(DoomFireEntity object) {
        return MCDoom.modResource("geo/archvilefiring.geo.json");
    }

    @Override
    public Identifier getTextureResource(DoomFireEntity object) {
        return MCDoom.modResource("textures/item/empty.png");
    }

    @Override
    public Identifier getAnimationResource(DoomFireEntity animatable) {
        return MCDoom.modResource("animations/archvilefiring.animation.json");
    }

    @Override
    public RenderType getRenderType(DoomFireEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
