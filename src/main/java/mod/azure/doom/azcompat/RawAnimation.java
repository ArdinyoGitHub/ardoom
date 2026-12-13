package mod.azure.doom.azcompat;

import mod.azure.azurelib.animation.dispatch.command.AzCommand;

import java.util.ArrayList;
import java.util.List;

/**
 * Stand-in for the AzureLib 2.x {@code RawAnimation}: an ordered list of animation stages that is turned into an
 * {@link AzCommand} for a named controller.
 */
public final class RawAnimation {

    public record Stage(String name, Animation.LoopType loopType) {}

    private final List<Stage> stages = new ArrayList<>();

    private RawAnimation() {}

    public static RawAnimation begin() {
        return new RawAnimation();
    }

    public RawAnimation then(String animationName, Animation.LoopType loopType) {
        stages.add(new Stage(animationName, loopType));
        return this;
    }

    public RawAnimation thenPlay(String animationName) {
        return then(animationName, Animation.LoopType.DEFAULT);
    }

    public RawAnimation thenLoop(String animationName) {
        return then(animationName, Animation.LoopType.LOOP);
    }

    public RawAnimation thenPlayAndHold(String animationName) {
        return then(animationName, Animation.LoopType.HOLD_ON_LAST_FRAME);
    }

    public List<Stage> getStages() {
        return stages;
    }

    /** Name of the last stage, which is the one left playing once the sequence settles. */
    public String lastName() {
        return stages.isEmpty() ? "" : stages.get(stages.size() - 1).name();
    }

    public boolean contains(String animationName) {
        for (var stage : stages)
            if (stage.name().equals(animationName))
                return true;
        return false;
    }

    @Override
    public boolean equals(Object o) {
        // predicates may build a new RawAnimation every frame, so compare by content
        return o instanceof RawAnimation other && stages.equals(other.stages);
    }

    @Override
    public int hashCode() {
        return stages.hashCode();
    }

    public AzCommand toCommand(String controllerName) {
        return AzCommand.controllerBuilder().playSequence(controllerName, sequence -> {
            for (var stage : stages)
                sequence.queue(stage.name(), props -> props.withPlayBehavior(stage.loopType().behavior()));
            return sequence;
        }).build();
    }
}
