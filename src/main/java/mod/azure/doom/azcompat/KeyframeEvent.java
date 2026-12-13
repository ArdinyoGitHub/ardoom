package mod.azure.doom.azcompat;

import mod.azure.azurelib.core.keyframe.event.data.KeyFrameData;

/** Stand-in for the AzureLib 2.x keyframe events handed to MCDoom's sound keyframe handlers. */
public record KeyframeEvent<T extends GeoAnimatable, D extends KeyFrameData>(T animatable, D keyframeData, AnimationController<T> controller) {

    public T getAnimatable() {
        return animatable;
    }

    public D getKeyframeData() {
        return keyframeData;
    }

    public AnimationController<T> getController() {
        return controller;
    }
}
