package mod.azure.doom.azcompat;

import mod.azure.azurelib.core.keyframe.event.data.SoundKeyframeData;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Stand-in for the AzureLib 2.x {@code AnimationController}. It only records what MCDoom declares (state predicate,
 * triggerable animations, sound keyframe handler); {@code DoomAnimator} drives the real AzureLib 4 controller of the
 * same name from it on the client, and {@link GeoEntity#triggerAnim} sends the triggerable animations from the server.
 */
public class AnimationController<T extends GeoAnimatable> {

    @FunctionalInterface
    public interface AnimationStateHandler<A extends GeoAnimatable> {
        PlayState handle(AnimationState<A> state);
    }

    @FunctionalInterface
    public interface SoundKeyframeHandler<A extends GeoAnimatable> {
        void handle(KeyframeEvent<A, SoundKeyframeData> event);
    }

    private final T animatable;
    private final String name;
    private final int transitionTicks;
    private final AnimationStateHandler<T> stateHandler;
    private final Map<String, RawAnimation> triggerableAnimations = new HashMap<>();
    private @Nullable SoundKeyframeHandler<T> soundKeyframeHandler;
    private double animationSpeed = 1;

    public AnimationController(T animatable, String name, int transitionTicks, AnimationStateHandler<T> stateHandler) {
        this.animatable = animatable;
        this.name = name;
        this.transitionTicks = transitionTicks;
        this.stateHandler = stateHandler;
    }

    public AnimationController(T animatable, String name, AnimationStateHandler<T> stateHandler) {
        this(animatable, name, 0, stateHandler);
    }

    public AnimationController(T animatable, int transitionTicks, AnimationStateHandler<T> stateHandler) {
        this(animatable, "base_controller", transitionTicks, stateHandler);
    }

    public AnimationController(T animatable, AnimationStateHandler<T> stateHandler) {
        this(animatable, "base_controller", 0, stateHandler);
    }

    public AnimationController<T> triggerableAnim(String key, RawAnimation animation) {
        triggerableAnimations.put(key, animation);
        return this;
    }

    public AnimationController<T> setSoundKeyframeHandler(SoundKeyframeHandler<T> handler) {
        this.soundKeyframeHandler = handler;
        return this;
    }

    public AnimationController<T> setAnimationSpeed(double speed) {
        this.animationSpeed = speed;
        return this;
    }

    public String getName() {
        return name;
    }

    public T getAnimatable() {
        return animatable;
    }

    public int getTransitionTicks() {
        return transitionTicks;
    }

    public double getAnimationSpeed() {
        return animationSpeed;
    }

    public AnimationStateHandler<T> getStateHandler() {
        return stateHandler;
    }

    public @Nullable RawAnimation getTriggerableAnimation(String key) {
        return triggerableAnimations.get(key);
    }

    public Map<String, RawAnimation> getTriggerableAnimations() {
        return triggerableAnimations;
    }

    public @Nullable SoundKeyframeHandler<T> getSoundKeyframeHandler() {
        return soundKeyframeHandler;
    }
}
