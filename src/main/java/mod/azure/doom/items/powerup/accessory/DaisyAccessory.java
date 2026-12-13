package mod.azure.doom.items.powerup.accessory;

import mod.azure.doom.MCDoom;
import mod.azure.doom.registry.DoomItems;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Daisy speed boost. MCDoom gave it through an Accessories slot; Accessories has no 26.x release, so the boost now
 * applies while the Daisy is anywhere in the player's inventory.
 */
@EventBusSubscriber(modid = MCDoom.MOD_ID)
public final class DaisyAccessory {

    private static final AttributeModifier SPEED = new AttributeModifier(MCDoom.modResource("daisy_speed"), 2.0,
            AttributeModifier.Operation.ADD_MULTIPLIED_BASE);

    private DaisyAccessory() {}

    /** First stack of {@code item} in the player's inventory (including armor and offhand), or empty. */
    public static ItemStack findCarried(Player player, Item item) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            var stack = inventory.getItem(i);
            if (stack.is(item))
                return stack;
        }
        return ItemStack.EMPTY;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        var player = event.getEntity();
        if (player.level().isClientSide())
            return;
        var speed = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null)
            return;
        var wanted = MCDoom.config.enable_daisy_effects && !findCarried(player, DoomItems.DAISY.get()).isEmpty();
        if (wanted && !speed.hasModifier(SPEED.id()))
            speed.addTransientModifier(SPEED);
        else if (!wanted && speed.hasModifier(SPEED.id()))
            speed.removeModifier(SPEED.id());
    }
}
