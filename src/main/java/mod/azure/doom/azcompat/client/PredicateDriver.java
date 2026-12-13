package mod.azure.doom.azcompat.client;

import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.controller.keyframe.AzKeyframeCallbacks;
import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.animation.AzAnimator;
import mod.azure.doom.azcompat.AnimationController;
import mod.azure.doom.azcompat.AnimationState;
import mod.azure.doom.azcompat.GeoAnimatable;
import mod.azure.doom.azcompat.KeyframeEvent;
import mod.azure.doom.azcompat.PlayState;
import mod.azure.doom.azcompat.RawAnimation;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Shared by the entity, item and block animators: creates AzureLib 4 controllers for the 2.x style controllers an
 * animatable declares, and each frame plays whatever the declared predicates ask for. Animations sent by a trigger are
 * left alone until they finish, like triggered animations were in 2.x.
 */
final class PredicateDriver<A extends GeoAnimatable, T> {

    private final Map<String, RawAnimation> requested = new HashMap<>();
    private final Map<String, Double> speeds = new HashMap<>();

    @SuppressWarnings("unchecked")
    void registerControllers(AzAnimator<?, T> animator, A animatable, AzAnimationControllerContainer<T> container) {
        for (var declared : animatable.getAnimatableInstanceCache().getControllers().values()) {
            var shim = (AnimationController<A>) declared;
            var builder = AzAnimationController.builder(animator, shim.getName())
                    .setTransitionLength(shim.getTransitionTicks())
                    .setAnimationSpeed(shim.getAnimationSpeed());
            var soundHandler = shim.getSoundKeyframeHandler();
            if (soundHandler != null) {
                builder.setKeyframeCallbacks(AzKeyframeCallbacks.<T>builder()
                        .setSoundKeyframeHandler(event -> soundHandler.handle(
                                new KeyframeEvent<>(animatable, event.getKeyframeData(), shim)))
                        .build());
            }
            container.add(builder.build());
        }
    }

    /**
     * @param send dispatches a command to this animatable's animator (client side, so it applies locally)
     */
    @SuppressWarnings("unchecked")
    void run(A animatable, AzAnimationControllerContainer<T> container, AnimationState<A> state, Consumer<AzCommand> send) {
        for (var declared : animatable.getAnimatableInstanceCache().getControllers().values()) {
            var shim = (AnimationController<A>) declared;
            var name = shim.getName();
            var controller = container.getOrNull(name);
            if (controller == null)
                continue;

            var current = controller.currentAnimation();
            var currentName = current == null ? null : current.animation().name();
            var last = requested.get(name);

            state.withController(shim, currentName);
            var playState = shim.getStateHandler().handle(state);
            var wanted = playState == PlayState.CONTINUE ? state.getRequestedAnimation() : null;

            var speed = shim.getAnimationSpeed();
            if (!Double.valueOf(speed).equals(speeds.put(name, speed)))
                send.accept(AzCommand.controllerBuilder().setSpeed(name, (float) speed).build());

            var triggerRunning = currentName != null && (last == null || !last.contains(currentName))
                    && !controller.hasAnimationFinished();
            if (triggerRunning)
                continue;

            if (wanted != null) {
                if (!wanted.equals(last) || currentName == null || !wanted.contains(currentName))
                    send.accept(wanted.toCommand(name));
            } else if (last != null) {
                send.accept(AzCommand.controllerBuilder().cancel(name).build());
            }
            requested.put(name, wanted);
        }
    }
}
