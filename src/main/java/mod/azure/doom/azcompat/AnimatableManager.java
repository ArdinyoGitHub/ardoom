package mod.azure.doom.azcompat;

import java.util.ArrayList;
import java.util.List;

/** Stand-in for the AzureLib 2.x {@code AnimatableManager}; only {@link ControllerRegistrar} is used. */
public final class AnimatableManager {

    private AnimatableManager() {}

    public static final class ControllerRegistrar {

        private final List<AnimationController<?>> controllers = new ArrayList<>();

        @SafeVarargs
        public final ControllerRegistrar add(AnimationController<?>... newControllers) {
            controllers.addAll(List.of(newControllers));
            return this;
        }

        public List<AnimationController<?>> getControllers() {
            return controllers;
        }
    }
}
