package mod.azure.doom.azcompat;

import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import net.minecraft.world.entity.Entity;

/**
 * Stand-in for the AzureLib 2.x {@code GeoEntity}. {@link #triggerAnim} looks up the animation registered with
 * {@code triggerableAnim} and sends it to the AzureLib 4 controller of the same name.
 */
public interface GeoEntity extends GeoAnimatable {

    default void triggerAnim(String controllerName, String animName) {
        var controller = getAnimatableInstanceCache().getController(controllerName);
        if (controller == null)
            return;
        var animation = controller.getTriggerableAnimation(animName);
        if (animation == null)
            return;
        animation.toCommand(controllerName).sendForEntity((Entity) this);
    }

    default void stopTriggeredAnimation(String controllerName, String animName) {
        AzCommand.controllerBuilder().cancel(controllerName).build().sendForEntity((Entity) this);
    }
}
