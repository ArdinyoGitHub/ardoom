package mod.azure.doom.network;

import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import mod.azure.doom.MCDoom;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import mod.azure.doom.items.weapons.DoomBaseItem;

/** Fires the held Doom gun (CommonNetworking 1.1 payload; 26.3 port). */
public record FiringPacket() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<FiringPacket> TYPE = new CustomPacketPayload.Type<>(MCDoom.modResource("shoot"));
    public static final StreamCodec<FriendlyByteBuf, FiringPacket> STREAM_CODEC = StreamCodec.unit(new FiringPacket());

    @Override
    public CustomPacketPayload.Type<FiringPacket> type() {
        return TYPE;
    }

    public static void handle(PacketContext<FiringPacket> ctx) {
        if (Side.SERVER.equals(ctx.side()) && ctx.sender().getMainHandItem().getItem() instanceof DoomBaseItem)
            DoomBaseItem.shoot(ctx.sender());
    }
}
