package mod.azure.doom.azcompat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

/**
 * Stand-in for the AzureLib 2.x {@code GeoItem}. Triggered animations target a specific stack; the item must be
 * registered with {@code AzIdentityRegistry} so stacks get the id AzureLib 4 addresses them by.
 */
public interface GeoItem extends GeoAnimatable {

    default void triggerAnim(Entity entity, ItemStack stack, String controllerName, String animName) {
        var controller = getAnimatableInstanceCache().getController(controllerName);
        if (controller == null)
            return;
        var animation = controller.getTriggerableAnimation(animName);
        if (animation == null)
            return;
        animation.toCommand(controllerName).sendForItem(entity, stack);
    }
}
