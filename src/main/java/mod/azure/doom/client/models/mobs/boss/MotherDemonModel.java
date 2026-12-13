package mod.azure.doom.client.models.mobs.boss;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierboss.MotherDemonEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class MotherDemonModel extends GeoModel<MotherDemonEntity> {

    @Override
    public Identifier getModelResource(MotherDemonEntity object) {
        return MCDoom.modResource("geo/motherdemon.geo.json");
    }

    @Override
    public Identifier getTextureResource(MotherDemonEntity object) {
        return MCDoom.modResource("textures/entity/motherdemon.png");
    }

    @Override
    public Identifier getAnimationResource(MotherDemonEntity object) {
        return MCDoom.modResource("animations/motherdemon.animation.json");
    }

    @Override
    public RenderType getRenderType(MotherDemonEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}