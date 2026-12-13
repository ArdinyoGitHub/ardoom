package mod.azure.doom.azcompat;

import mod.azure.azurelib.animation.play_behavior.AzPlayBehavior;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;

/**
 * Stand-in for the AzureLib 2.x {@code Animation} class; only its {@link LoopType} is used by MCDoom.
 */
public final class Animation {

    private Animation() {}

    public enum LoopType {
        DEFAULT(AzPlayBehaviors.AS_AUTHORED),
        PLAY_ONCE(AzPlayBehaviors.PLAY_ONCE),
        HOLD_ON_LAST_FRAME(AzPlayBehaviors.HOLD_ON_LAST_FRAME),
        LOOP(AzPlayBehaviors.LOOP);

        private final AzPlayBehavior behavior;

        LoopType(AzPlayBehavior behavior) {
            this.behavior = behavior;
        }

        public AzPlayBehavior behavior() {
            return behavior;
        }
    }
}
