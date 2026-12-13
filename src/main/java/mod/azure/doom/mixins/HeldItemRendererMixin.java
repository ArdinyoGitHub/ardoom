package mod.azure.doom.mixins;

import mod.azure.doom.items.weapons.DoomBaseItem;
import net.minecraft.client.player.FirstPersonHandsAndItems;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keeps Doom guns from playing the vanilla "re-equip" bob when their stack changes (26.3: FirstPersonHandsAndItems). */
@Mixin(FirstPersonHandsAndItems.class)
public abstract class HeldItemRendererMixin {

    @Shadow
    private float mainHandHeight;
    @Shadow
    private float offHandHeight;
    @Shadow
    private ItemStack mainHandItem;
    @Shadow
    private ItemStack offHandItem;

    @Inject(method = "tick", at = @At("TAIL"))
    public void cancelAnimation(LocalPlayer player, CallbackInfo ci) {
        final var itemStack = player.getMainHandItem();
        final var itemStack2 = player.getOffhandItem();
        if (mainHandItem.getItem() instanceof DoomBaseItem && itemStack.getItem() instanceof DoomBaseItem && ItemStack.isSameItem(
                mainHandItem, itemStack)) {
            mainHandHeight = 1;
            mainHandItem = itemStack;
        }
        if (offHandItem.getItem() instanceof DoomBaseItem && itemStack2.getItem() instanceof DoomBaseItem && ItemStack.isSameItem(
                offHandItem, itemStack2)) {
            offHandHeight = 1;
            offHandItem = itemStack2;
        }
    }
}
