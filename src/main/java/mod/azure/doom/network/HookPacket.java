package mod.azure.doom.network;

import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import mod.azure.doom.MCDoom;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import mod.azure.doom.items.weapons.DoomBaseItem;

/** Fires the meathook (CommonNetworking 1.1 payload; 26.3 port). */
public record HookPacket() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<HookPacket> TYPE = new CustomPacketPayload.Type<>(MCDoom.modResource("hook"));
    public static final StreamCodec<FriendlyByteBuf, HookPacket> STREAM_CODEC = StreamCodec.unit(new HookPacket());

    @Override
    public CustomPacketPayload.Type<HookPacket> type() {
        return TYPE;
    }

    public static void handle(PacketContext<HookPacket> ctx) {
        if (Side.SERVER.equals(ctx.side()) && ctx.sender().getMainHandItem().getItem() instanceof DoomBaseItem)
            DoomBaseItem.shootHook(ctx.sender());
    }
}
