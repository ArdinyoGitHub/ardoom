package mod.azure.doom.azcompat;

import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Stand-in for the AzureLib 2.x {@code AnimationState}: the argument of a controller predicate and of
 * {@code GeoModel#setCustomAnimations}. The predicate records the animation it wants via {@link #setAnimation}.
 */
public class AnimationState<T extends GeoAnimatable> {

    private final T animatable;
    private final float partialTick;
    private final boolean isMoving;
    private final Map<DataTicket<?>, Object> data = new HashMap<>();
    private @Nullable AnimationController<T> controller;
    private @Nullable RawAnimation requested;
    private @Nullable String currentAnimationName;

    public AnimationState(T animatable, float partialTick, boolean isMoving) {
        this.animatable = animatable;
        this.partialTick = partialTick;
        this.isMoving = isMoving;
    }

    public T getAnimatable() {
        return animatable;
    }

    public float getPartialTick() {
        return partialTick;
    }

    public boolean isMoving() {
        return isMoving;
    }

    public AnimationController<T> getController() {
        return controller;
    }

    public AnimationState<T> withController(AnimationController<T> controller, @Nullable String currentAnimationName) {
        this.controller = controller;
        this.currentAnimationName = currentAnimationName;
        this.requested = null;
        return this;
    }

    public void setAnimation(RawAnimation animation) {
        this.requested = animation;
    }

    public PlayState setAndContinue(RawAnimation animation) {
        setAnimation(animation);
        return PlayState.CONTINUE;
    }

    public @Nullable RawAnimation getRequestedAnimation() {
        return requested;
    }

    public boolean isCurrentAnimation(RawAnimation animation) {
        return currentAnimationName != null && animation.contains(currentAnimationName);
    }

    public <D> void setData(DataTicket<D> ticket, D value) {
        data.put(ticket, value);
    }

    @SuppressWarnings("unchecked")
    public <D> D getData(DataTicket<D> ticket) {
        return (D) data.get(ticket);
    }
}
