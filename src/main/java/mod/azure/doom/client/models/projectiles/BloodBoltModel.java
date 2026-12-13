package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.entity.BloodBoltEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class BloodBoltModel extends GeoModel<BloodBoltEntity> {
    @Override
    public Identifier getModelResource(BloodBoltEntity object) {
        return MCDoom.modResource("geo/bloodbolt.geo.json");
    }

    @Override
    public Identifier getTextureResource(BloodBoltEntity object) {
        return MCDoom.modResource("textures/entity/projectiles/bloodbolt.png");
    }

    @Override
    public Identifier getAnimationResource(BloodBoltEntity animatable) {
        return MCDoom.modResource("animations/bloodbolt.animation.json");
    }

    @Override
    public RenderType getRenderType(BloodBoltEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
