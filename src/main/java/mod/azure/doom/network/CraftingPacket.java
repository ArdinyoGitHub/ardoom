package mod.azure.doom.network;

import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import mod.azure.doom.MCDoom;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import mod.azure.doom.client.gui.GunTableScreenHandler;
import net.minecraft.network.codec.ByteBufCodecs;

/** Selects a Gun Table recipe (CommonNetworking 1.1 payload; 26.3 port). */
public record CraftingPacket(int index) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<CraftingPacket> TYPE = new CustomPacketPayload.Type<>(MCDoom.modResource("select_craft"));
    public static final StreamCodec<FriendlyByteBuf, CraftingPacket> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, CraftingPacket::index, CraftingPacket::new);

    @Override
    public CustomPacketPayload.Type<CraftingPacket> type() {
        return TYPE;
    }

    public static void send(int index) {
        commonnetwork.api.Network.getNetworkHandler().sendToServer(new CraftingPacket(index));
    }

    public static void handle(PacketContext<CraftingPacket> ctx) {
        if (Side.SERVER.equals(ctx.side()) && ctx.sender().containerMenu instanceof GunTableScreenHandler handler) {
            handler.setRecipeIndex(ctx.message().index());
            handler.switchTo(ctx.message().index());
        }
    }
}
