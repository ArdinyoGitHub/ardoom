package mod.azure.doom.registry;

import com.mojang.serialization.Codec;
import mod.azure.doom.MCDoom;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

/**
 * Per-player state MCDoom used to keep in Player's synced entity data via a mixin; NeoForge no longer allows adding
 * synced data to foreign entities, so it lives in a synced attachment instead.
 */
public final class DoomAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(
            NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MCDoom.MOD_ID);

    public static final Supplier<AttachmentType<Boolean>> HAS_MEATHOOK = ATTACHMENT_TYPES.register("has_meathook",
            () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL.fieldOf("hasHook"))
                    .sync(ByteBufCodecs.BOOL)
                    .build());

    private DoomAttachments() {}
}
