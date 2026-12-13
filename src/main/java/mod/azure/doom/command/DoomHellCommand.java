package mod.azure.doom.command;

import mod.azure.doom.MCDoom;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

/**
 * /doomhell: sends the player to the surface of the doom_hell dimension at their current x/z, or back to their
 * respawn point when used inside doom_hell.
 */
public final class DoomHellCommand {

    public static final ResourceKey<Level> DOOM_HELL = ResourceKey.create(Registries.DIMENSION, MCDoom.modResource("doom_hell"));

    private DoomHellCommand() {
    }

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("doomhell").executes(context -> {
            var player = context.getSource().getPlayerOrException();
            if (player.level().dimension() == DOOM_HELL) {
                player.teleport(player.findRespawnPositionAndUseSpawnBlock(false, TeleportTransition.DO_NOTHING));
                context.getSource().sendSuccess(() -> Component.literal("Cehennemden döndün."), false);
                return 1;
            }
            var hell = player.level().getServer().getLevel(DOOM_HELL);
            if (hell == null) {
                context.getSource().sendFailure(Component.literal("doom_hell boyutu yüklenemedi."));
                return 0;
            }
            var pos = surface(hell, player.getBlockX(), player.getBlockZ());
            player.teleport(new TeleportTransition(hell, Vec3.atBottomCenterOf(pos), Vec3.ZERO, player.getYRot(),
                    player.getXRot(), TeleportTransition.DO_NOTHING));
            context.getSource().sendSuccess(() -> Component.literal("Cehenneme hoş geldin."), false);
            return 1;
        }));
    }

    /** Standing position on the surface; lays a small obsidian platform if the surface is lava or there is none. */
    private static BlockPos surface(ServerLevel level, int x, int z) {
        level.getChunk(x >> 4, z >> 4); // generate the chunk so the heightmap is real
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
        var feet = new BlockPos(x, Math.max(y, level.getMinY() + 1), z);
        var below = feet.below();
        if (y <= level.getMinY() || !level.getFluidState(below).isEmpty()) {
            for (int dx = -1; dx <= 1; dx++)
                for (int dz = -1; dz <= 1; dz++) {
                    level.setBlockAndUpdate(below.offset(dx, 0, dz), Blocks.OBSIDIAN.defaultBlockState());
                    level.setBlockAndUpdate(feet.offset(dx, 0, dz), Blocks.AIR.defaultBlockState());
                    level.setBlockAndUpdate(feet.offset(dx, 1, dz), Blocks.AIR.defaultBlockState());
                }
        }
        return feet;
    }
}
