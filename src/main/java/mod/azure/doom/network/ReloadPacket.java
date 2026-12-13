package mod.azure.doom.network;

import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import mod.azure.doom.MCDoom;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import mod.azure.doom.items.weapons.DoomBaseItem;
import net.minecraft.world.InteractionHand;

/** Reloads the held Doom gun (CommonNetworking 1.1 payload; 26.3 port). */
public record ReloadPacket() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ReloadPacket> TYPE = new CustomPacketPayload.Type<>(MCDoom.modResource("reload"));
    public static final StreamCodec<FriendlyByteBuf, ReloadPacket> STREAM_CODEC = StreamCodec.unit(new ReloadPacket());

    @Override
    public CustomPacketPayload.Type<ReloadPacket> type() {
        return TYPE;
    }

    public static void handle(PacketContext<ReloadPacket> ctx) {
        if (Side.SERVER.equals(ctx.side()) && ctx.sender().getMainHandItem().getItem() instanceof DoomBaseItem)
            DoomBaseItem.reload(ctx.sender(), InteractionHand.MAIN_HAND);
    }
}
