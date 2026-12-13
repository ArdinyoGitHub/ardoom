package mod.azure.doom.azcompat;

import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;

/** Holds the controllers an animatable declares, built once on first use on either side. */
public class AnimatableInstanceCache {

    private final GeoAnimatable animatable;
    private @Nullable Map<String, AnimationController<?>> controllers;

    public AnimatableInstanceCache(GeoAnimatable animatable) {
        this.animatable = animatable;
    }

    public Map<String, AnimationController<?>> getControllers() {
        if (controllers == null) {
            var registrar = new AnimatableManager.ControllerRegistrar();
            animatable.registerControllers(registrar);
            var map = new LinkedHashMap<String, AnimationController<?>>();
            for (var controller : registrar.getControllers())
                map.put(controller.getName(), controller);
            controllers = map;
        }
        return controllers;
    }

    public @Nullable AnimationController<?> getController(String name) {
        return getControllers().get(name);
    }
}
