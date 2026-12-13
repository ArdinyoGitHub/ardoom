package mod.azure.doom.client.models.mobs.heavy;

import mod.azure.doom.azcompat.client.GeoModel;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.MCDoom;
import mod.azure.doom.entities.tierheavy.PinkyEntity;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class PinkyModel extends GeoModel<PinkyEntity> {

    @Override
    public Identifier getModelResource(PinkyEntity object) {
        return MCDoom.modResource("geo/" + (object.getVariant() == 3 ? "pinky2016" : "pinky") + ".geo.json");
    }

    @Override
    public Identifier getTextureResource(PinkyEntity object) {
        return MCDoom.modResource(
                "textures/entity/" + (object.getVariant() == 4 ? "pinky_green" : object.getVariant() == 2 ? "pinky-64" : object.getVariant() == 3 ? "pinky2016" : "pinky-texturemap") + ".png");
    }

    @Override
    public Identifier getAnimationResource(PinkyEntity object) {
        return Identifier.fromNamespaceAndPath(MCDoom.MOD_ID,
                "animations/" + (object.getVariant() == 3 ? "pinky2016." : "pinky_") + "animation.json");
    }

    @Override
    public RenderType getRenderType(PinkyEntity animatable, Identifier texture) {
        return RenderTypes.entityTranslucent(getTextureResource(animatable));
    }
}