package mod.azure.doom.client.models.projectiles;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.projectiles.MeatHookEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class MeatHookEntityModel extends GeoModel<MeatHookEntity> {
    @Override
    public Identifier getModelResource(MeatHookEntity object) {
        return MCDoom.modResource("geo/archvilefiring.geo.json");
    }

    @Override
    public Identifier getTextureResource(MeatHookEntity object) {
        return MCDoom.modResource("textures/item/supershotgun.png");
    }

    @Override
    public Identifier getAnimationResource(MeatHookEntity animatable) {
        return MCDoom.modResource("animations/chainblade.animation.json");
    }

    @Override
    public RenderType getRenderType(MeatHookEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}
