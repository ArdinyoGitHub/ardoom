package mod.azure.doom.client;

import commonnetwork.api.Network;
import mod.azure.doom.MCDoom;
import mod.azure.doom.items.weapons.BaseSwordItem;
import mod.azure.doom.items.weapons.DoomBaseItem;
import mod.azure.doom.network.FiringPacket;
import mod.azure.doom.network.HookPacket;
import mod.azure.doom.network.ReloadMeleePacket;
import mod.azure.doom.network.ReloadPacket;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Weapon keys. MCDoom polled these from {@code Item#inventoryTick}, which only runs on the server since 1.21.5.
 */
@EventBusSubscriber(modid = MCDoom.MOD_ID, value = Dist.CLIENT)
public final class DoomClientInput {

    private DoomClientInput() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || minecraft.gui.screen() != null)
            return;
        var held = player.getMainHandItem().getItem();
        if (held instanceof DoomBaseItem) {
            if (DoomKeyBinds.RELOAD.consumeClick())
                Network.getNetworkHandler().sendToServer(new ReloadPacket());
            if (minecraft.options.keyUse.isDown())
                Network.getNetworkHandler().sendToServer(new FiringPacket());
            if (DoomKeyBinds.HOOK.consumeClick())
                Network.getNetworkHandler().sendToServer(new HookPacket());
        } else if (held instanceof BaseSwordItem || net.ardao.sillydoommod.ArgentTubes.isCrucible(held)) {
            // MCDoom melee weapons reload with argent energy; the user's crucibles refill from a Filled Argent Tube
            if (DoomKeyBinds.RELOAD.consumeClick())
                Network.getNetworkHandler().sendToServer(new ReloadMeleePacket());
        }
    }
}
