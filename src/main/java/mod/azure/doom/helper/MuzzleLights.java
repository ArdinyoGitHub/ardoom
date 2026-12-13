package mod.azure.doom.helper;

import mod.azure.doom.MCDoom;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.HashMap;
import java.util.Map;

/**
 * Short-lived light where a gun is fired. AzureLib 2.x provided a self-removing light block for this; AzureLib 4 does
 * not, so a vanilla light block is placed and removed again a few ticks later.
 */
@EventBusSubscriber(modid = MCDoom.MOD_ID)
public final class MuzzleLights {

    private record Key(ResourceKey<Level> dimension, BlockPos pos) {}

    private static final int LIFETIME_TICKS = 3;
    private static final Map<Key, Long> EXPIRY = new HashMap<>();

    private MuzzleLights() {}

    public static boolean isMuzzleLight(Level level, BlockPos pos) {
        return EXPIRY.containsKey(new Key(level.dimension(), pos));
    }

    /** Places a light at an air position (or refreshes one placed here earlier). */
    public static void place(ServerLevel level, BlockPos pos) {
        var state = Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, LightBlock.MAX_LEVEL);
        if (level.getBlockState(pos).isAir() || isMuzzleLight(level, pos)) {
            level.setBlockAndUpdate(pos, state);
            EXPIRY.put(new Key(level.dimension(), pos.immutable()), level.getGameTime() + LIFETIME_TICKS);
        }
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (EXPIRY.isEmpty())
            return;
        var server = event.getServer();
        EXPIRY.entrySet().removeIf(entry -> {
            var level = server.getLevel(entry.getKey().dimension());
            if (level == null)
                return true;
            if (level.getGameTime() < entry.getValue())
                return false;
            var pos = entry.getKey().pos();
            var state = level.getBlockState(pos);
            if (state.is(Blocks.LIGHT))
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            return true;
        });
    }
}
