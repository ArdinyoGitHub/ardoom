package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.GladiatorMaceEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class GladiatorMaceModel extends GeoModel<GladiatorMaceEntity> {
    @Override
    public Identifier getModelResource(GladiatorMaceEntity object) {
        return MCDoom.modResource("geo/gladiator_mace.geo.json");
    }

    @Override
    public Identifier getTextureResource(GladiatorMaceEntity object) {
        return MCDoom.modResource("textures/entity/gladiator.png");
    }

    @Override
    public Identifier getAnimationResource(GladiatorMaceEntity animatable) {
        return MCDoom.modResource("animations/gladiator_mace.animation.json");
    }

    @Override
    public RenderType getRenderType(GladiatorMaceEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
