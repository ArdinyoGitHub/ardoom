package mod.azure.doom.azcompat.client;

import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.azcompat.GeoAnimatable;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * Stand-in for the AzureLib 2.x {@code GeoModel}: resource locations, render type and procedural bone tweaks for one
 * animatable type. Renderers and animators built on AzureLib 4 read from it.
 */
public abstract class GeoModel<T extends GeoAnimatable> {

    private final BoneLookup animationProcessor = new BoneLookup();

    public abstract Identifier getModelResource(T animatable);

    public abstract Identifier getTextureResource(T animatable);

    public abstract Identifier getAnimationResource(T animatable);

    public RenderType getRenderType(T animatable, Identifier texture) {
        return RenderTypes.entityCutout(texture);
    }

    public void setCustomAnimations(T animatable, long instanceId, AnimationState<T> animationState) {}

    public BoneLookup getAnimationProcessor() {
        return animationProcessor;
    }
}
