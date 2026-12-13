package mod.azure.doom.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

/**
 * Since 1.21.2 item and block properties must carry their registry id before the object is constructed. MCDoom's
 * items and blocks build their own properties in their constructors, so the registry wraps each factory in
 * {@link #withId} and the constructors ask for {@link #itemProps()} / {@link #blockProps()}, which pick the id up.
 */
public final class DoomIds {

    private static final ThreadLocal<Identifier> CURRENT = new ThreadLocal<>();

    private DoomIds() {}

    public static <T> T withId(String modId, String name, Supplier<T> factory) {
        var previous = CURRENT.get();
        CURRENT.set(Identifier.fromNamespaceAndPath(modId, name));
        try {
            return factory.get();
        } finally {
            CURRENT.set(previous);
        }
    }

    public static @Nullable Identifier current() {
        return CURRENT.get();
    }

    public static Item.Properties itemProps() {
        var id = CURRENT.get();
        var props = new Item.Properties();
        return id == null ? props : props.setId(ResourceKey.create(Registries.ITEM, id));
    }

    public static BlockBehaviour.Properties blockProps() {
        return withBlockId(BlockBehaviour.Properties.of());
    }

    public static BlockBehaviour.Properties blockCopy(BlockBehaviour block) {
        return withBlockId(BlockBehaviour.Properties.ofFullCopy(block));
    }

    private static BlockBehaviour.Properties withBlockId(BlockBehaviour.Properties props) {
        var id = CURRENT.get();
        return id == null ? props : props.setId(ResourceKey.create(Registries.BLOCK, id));
    }
}
