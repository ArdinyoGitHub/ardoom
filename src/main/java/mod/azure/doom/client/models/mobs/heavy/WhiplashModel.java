package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.WhiplashEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class WhiplashModel extends GeoModel<WhiplashEntity> {

    @Override
    public Identifier getModelResource(WhiplashEntity object) {
        return MCDoom.modResource("geo/whiplash.geo.json");
    }

    @Override
    public Identifier getTextureResource(WhiplashEntity object) {
        return MCDoom.modResource("textures/entity/whiplash.png");
    }

    @Override
    public Identifier getAnimationResource(WhiplashEntity object) {
        return MCDoom.modResource("animations/whiplash.animation.json");
    }

    @Override
    public RenderType getRenderType(WhiplashEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

}