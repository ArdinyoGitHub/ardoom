package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.ArachnotronEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ArachnotronModel extends GeoModel<ArachnotronEntity> {

    @Override
    public Identifier getModelResource(ArachnotronEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "geo/" + (object.getVariant() == 2 ? "arachnotron64" : "arachnotron") + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(ArachnotronEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "textures/entity/arachnotron-" + (object.getVariant() == 2 ? "64" : "texturemap") + ".png");
    }

    @Override
    public Identifier getAnimationResource(ArachnotronEntity object) {
        return MCDoom.modResource(
                "animations/" + (object.getVariant() == 2 ? "arachnotron64.animation" : "arachnotron_walking") + ".json");
    }

    @Override
    public RenderType getRenderType(ArachnotronEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }

}