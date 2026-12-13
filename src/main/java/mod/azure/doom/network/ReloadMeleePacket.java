package mod.azure.doom.network;

import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import mod.azure.doom.MCDoom;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import mod.azure.doom.items.weapons.BaseSwordItem;
import net.minecraft.world.InteractionHand;

/** Reloads the held melee weapon (CommonNetworking 1.1 payload; 26.3 port). */
public record ReloadMeleePacket() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ReloadMeleePacket> TYPE = new CustomPacketPayload.Type<>(MCDoom.modResource("reload_melee"));
    public static final StreamCodec<FriendlyByteBuf, ReloadMeleePacket> STREAM_CODEC = StreamCodec.unit(new ReloadMeleePacket());

    @Override
    public CustomPacketPayload.Type<ReloadMeleePacket> type() {
        return TYPE;
    }

    public static void handle(PacketContext<ReloadMeleePacket> ctx) {
        if (!Side.SERVER.equals(ctx.side()))
            return;
        // crucibles (incl. MCDoom's argent melee weapons) refill from a Filled Argent Tube; chainsaws still use gas
        if (net.ardao.sillydoommod.ArgentTubes.isCrucible(ctx.sender().getMainHandItem()))
            net.ardao.sillydoommod.ArgentTubes.refillCrucible(ctx.sender());
        else if (ctx.sender().getMainHandItem().getItem() instanceof BaseSwordItem)
            BaseSwordItem.reload(ctx.sender(), InteractionHand.MAIN_HAND);
    }
}
