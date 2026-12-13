package net.ardao.sillydoommod.guitar;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

/**
 * Guitars can be hung on walls: sneak + right-click the side of a block with a guitar. The guitar is stored in a
 * hidden {@link GuitarMountBlock}; right-click it to take the guitar back, breaking it (or its wall) drops it.
 * Registered from the user-code block in SillyDoomModMod, so MCreator's "Regenerate code" keeps it.
 */
@EventBusSubscriber(modid = "silly_doom_mod")
public final class GuitarWall {

    public static final Set<Identifier> GUITARS = Set.of(
            id("hell_guitar"), id("cultist_guitar"), id("slayer_tech_guitar"),
            id("ancient_sentinel_guitar"), id("maykr_guitar"), id("crucible_guitar"));

    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("silly_doom_mod");
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "silly_doom_mod");

    public static final DeferredBlock<GuitarMountBlock> MOUNT = BLOCKS.registerBlock("guitar_wall_mount",
            GuitarMountBlock::new, () -> BlockBehaviour.Properties.of()
                    .strength(0.3F).sound(SoundType.WOOD).noCollision().noOcclusion()
                    .pushReaction(PushReaction.POPPED).noLootTable());

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GuitarMountBlockEntity>> MOUNT_ENTITY =
            BLOCK_ENTITIES.register("guitar_wall_mount",
                    () -> new BlockEntityType<>(GuitarMountBlockEntity::new, MOUNT.get()));

    private GuitarWall() {}

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath("silly_doom_mod", path);
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
    }

    public static boolean isGuitar(ItemStack stack) {
        return !stack.isEmpty() && GUITARS.contains(BuiltInRegistries.ITEM.getKey(stack.getItem()));
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        var player = event.getEntity();
        var stack = event.getItemStack();
        var face = event.getFace();
        if (!player.isShiftKeyDown() || !isGuitar(stack) || face == null || !face.getAxis().isHorizontal())
            return;
        var level = event.getLevel();
        var wallPos = event.getPos();
        var pos = wallPos.relative(face);
        if (!level.getBlockState(wallPos).isFaceSturdy(level, wallPos, face)
                || !level.getBlockState(pos).canBeReplaced()
                || !player.mayUseItemAt(pos, face, stack))
            return;

        // claim the click on both sides so the axe/guitar does nothing else
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (!(level instanceof ServerLevel)) return;

        place(level, pos, face, player.getAbilities().instabuild ? stack.copyWithCount(1) : stack.split(1));
    }

    private static void place(net.minecraft.world.level.Level level, BlockPos pos, Direction face, ItemStack guitar) {
        level.setBlock(pos, MOUNT.get().defaultBlockState().setValue(GuitarMountBlock.FACING, face), 3);
        if (level.getBlockEntity(pos) instanceof GuitarMountBlockEntity mount)
            mount.setGuitar(guitar);
        level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1.0F, 0.8F);
    }
}
