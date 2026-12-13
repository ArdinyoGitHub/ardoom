package mod.azure.doom.network;

import commonnetwork.api.Network;

public record PacketHandler() {

    public static void registerMessages() {
        Network.registerPacket(ReloadMeleePacket.TYPE, ReloadMeleePacket.STREAM_CODEC, ReloadMeleePacket::handle)
                .registerPacket(CraftingPacket.TYPE, CraftingPacket.STREAM_CODEC, CraftingPacket::handle)
                .registerPacket(ReloadPacket.TYPE, ReloadPacket.STREAM_CODEC, ReloadPacket::handle)
                .registerPacket(FiringPacket.TYPE, FiringPacket.STREAM_CODEC, FiringPacket::handle)
                .registerPacket(HookPacket.TYPE, HookPacket.STREAM_CODEC, HookPacket::handle);
    }

}
