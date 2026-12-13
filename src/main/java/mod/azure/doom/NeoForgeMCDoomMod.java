package mod.azure.doom;

import mod.azure.doom.registry.DoomAttachments;
import com.mojang.serialization.Codec;
import mod.azure.doom.recipes.GunTableRecipes;
import net.neoforged.neoforge.common.NeoForge;
import net.minecraft.world.item.crafting.RecipeType;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import mod.azure.azurelib.AzureLib;
import mod.azure.doom.entities.DemonEntity;
import mod.azure.doom.entities.tierambient.CueBallEntity;
import mod.azure.doom.entities.tierambient.GoreNestEntity;
import mod.azure.doom.entities.tierambient.TentacleEntity;
import mod.azure.doom.entities.tierambient.TurretEntity;
import mod.azure.doom.entities.tierboss.*;
import mod.azure.doom.entities.tierfodder.*;
import mod.azure.doom.entities.tierheavy.*;
import mod.azure.doom.entities.tiersuperheavy.*;
import mod.azure.doom.network.PacketHandler;
import mod.azure.doom.registry.DoomMobs;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

// Started from SillyDoomModMod (MCreator user code block), not a separate @Mod
public final class NeoForgeMCDoomMod {

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, MCDoom.MOD_ID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MCDoom.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, MCDoom.MOD_ID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, MCDoom.MOD_ID);
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, MCDoom.MOD_ID);
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MCDoom.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MCDoom.MOD_ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER = DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, MCDoom.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, MCDoom.MOD_ID);
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(BuiltInRegistries.MENU, MCDoom.MOD_ID);



    public NeoForgeMCDoomMod(IEventBus modEventBus) {
        MCDoom.init();
        AzureLib.initialize();
        ModEntitySpawn.SERIALIZER.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCKS.register(modEventBus);
        SOUNDS.register(modEventBus);
        ENTITIES.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        PARTICLES.register(modEventBus);
        TABS.register(modEventBus);
        RECIPE_SERIALIZER.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
        MENU_TYPES.register(modEventBus);
        DoomAttachments.ATTACHMENT_TYPES.register(modEventBus);
        modEventBus.addListener(this::onInitialize);
        // Built-in data pack (resources/mcdoom_extras): MCDoom guns in villager trades and doom_chest_loot.
        // MCreator elements can't reference MCDoom items, so these live outside MCreator's generated data.
        // Built-in resource pack (resources/big_weapons): the user's 2D weapons drawn at twice the size in hand,
        // kept out of MCreator's generated item models so "Regenerate code" doesn't reset it.
        modEventBus.addListener(net.neoforged.neoforge.event.AddPackFindersEvent.class, event -> {
            event.addPackFinders(MCDoom.modResource("mcdoom_extras"), net.minecraft.server.packs.PackType.SERVER_DATA,
                    net.minecraft.network.chat.Component.literal("MCDoom extras"),
                    net.minecraft.server.packs.repository.PackSource.BUILT_IN, true,
                    net.minecraft.server.packs.repository.Pack.Position.TOP);
            event.addPackFinders(MCDoom.modResource("big_weapons"), net.minecraft.server.packs.PackType.CLIENT_RESOURCES,
                    net.minecraft.network.chat.Component.literal("Big 2D weapons"),
                    net.minecraft.server.packs.repository.PackSource.BUILT_IN, true,
                    net.minecraft.server.packs.repository.Pack.Position.TOP);
        });
        modEventBus.addListener(this::createEntityAttributes);
        modEventBus.addListener(this::createSpawnPlacements);
        NeoForge.EVENT_BUS.addListener(GunTableRecipes::sendToClients);
        NeoForge.EVENT_BUS.addListener(mod.azure.doom.command.DoomHellCommand::register);
    }

    public void onInitialize(FMLCommonSetupEvent event){
        new PacketHandler().registerMessages();
        // AzureLib 4 only gives stacks an animation id (needed for triggered anims) if the item is registered here.
        event.enqueueWork(() -> ITEMS.getEntries().stream().map(Holder::value)
                .filter(item -> item instanceof mod.azure.doom.azcompat.GeoItem)
                .forEach(item -> mod.azure.azurelib.animation.cache.AzIdentityRegistry.register(item)));
    }

    public void createSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(DoomMobs.GLADIATOR.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ARCHVILE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.LOST_SOUL.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.LOST_SOUL_ETERNAL.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ZOMBIEMAN.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.SPIDERMASTERMIND.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ARACHNOTRON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.MANCUBUS.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.BARON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.REVENANT.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.IMP.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.PINKY.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.SPECTRE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.CACODEMON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.CHAINGUNNER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.MARAUDER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.SHOTGUNGUY.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.PAIN.get(), SpawnPlacementTypes.IN_LAVA,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.HELLKNIGHT.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.HELLKNIGHT2016.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.CYBERDEMON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.UNWILLING.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.POSSESSEDSCIENTIST.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.POSSESSEDSOLDIER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ICONOFSIN.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.GORE_NEST.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.MECHAZOMBIE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.GARGOYLE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.CUEBALL.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.PROWLER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.DREADKNIGHT.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.IMP_STONE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.POSSESSEDWORKER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.DOOMHUNTER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.WHIPLASH.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.FIREBARON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.BARON2016.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ARMORBARON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ARACHNOTRONETERNAL.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.MAYKRDRONE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.SPIDERMASTERMIND2016.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.BLOODMAYKR.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.ARCHMAKER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.TENTACLE.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.MOTHERDEMON.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.TURRET.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.SUMMONER.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.REVENANT2016.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
        event.register(DoomMobs.CARCASS.get(), SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, DemonEntity::canSpawnInDark,
                RegisterSpawnPlacementsEvent.Operation.AND);
    }

    public void createEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(DoomMobs.GLADIATOR.get(), GladiatorEntity.createMobAttributes().build());
        event.put(DoomMobs.CYBERDEMON.get(), CyberdemonEntity.createMobAttributes().build());
        event.put(DoomMobs.ARCHVILE.get(), ArchvileEntity.createMobAttributes().build());
        event.put(DoomMobs.BARON.get(), BaronEntity.createMobAttributes().build());
        event.put(DoomMobs.CHAINGUNNER.get(), ChaingunnerEntity.createMobAttributes().build());
        event.put(DoomMobs.HELLKNIGHT.get(), HellknightEntity.createMobAttributes().build());
        event.put(DoomMobs.HELLKNIGHT2016.get(), Hellknight2016Entity.createMobAttributes().build());
        event.put(DoomMobs.ICONOFSIN.get(), IconofsinEntity.createMobAttributes().build());
        event.put(DoomMobs.IMP.get(), ImpEntity.createMobAttributes().build());
        event.put(DoomMobs.MANCUBUS.get(), MancubusEntity.createMobAttributes().build());
        event.put(DoomMobs.MARAUDER.get(), MarauderEntity.createMobAttributes().build());
        event.put(DoomMobs.PINKY.get(), PinkyEntity.createMobAttributes().build());
        event.put(DoomMobs.SPECTRE.get(), SpectreEntity.createMobAttributes().build());
        event.put(DoomMobs.LOST_SOUL.get(), LostSoulEntity.createMobAttributes().build());
        event.put(DoomMobs.LOST_SOUL_ETERNAL.get(), LostSoulEntity.createMobAttributes().build());
        event.put(DoomMobs.POSSESSEDSCIENTIST.get(), PossessedScientistEntity.createMobAttributes().build());
        event.put(DoomMobs.POSSESSEDSOLDIER.get(), PossessedSoldierEntity.createMobAttributes().build());
        event.put(DoomMobs.REVENANT.get(), RevenantEntity.createMobAttributes().build());
        event.put(DoomMobs.SHOTGUNGUY.get(), ShotgunguyEntity.createMobAttributes().build());
        event.put(DoomMobs.ARACHNOTRON.get(), ArachnotronEntity.createMobAttributes().build());
        event.put(DoomMobs.SPIDERMASTERMIND.get(), SpiderMastermindEntity.createMobAttributes().build());
        event.put(DoomMobs.UNWILLING.get(), UnwillingEntity.createMobAttributes().build());
        event.put(DoomMobs.ZOMBIEMAN.get(), ZombiemanEntity.createMobAttributes().build());
        event.put(DoomMobs.CACODEMON.get(), CacodemonEntity.createMobAttributes().build());
        event.put(DoomMobs.PAIN.get(), PainEntity.createMobAttributes().build());
        event.put(DoomMobs.GORE_NEST.get(), GoreNestEntity.createMobAttributes().build());
        event.put(DoomMobs.MECHAZOMBIE.get(), MechaZombieEntity.createMobAttributes().build());
        event.put(DoomMobs.GARGOYLE.get(), GargoyleEntity.createMobAttributes().build());
        event.put(DoomMobs.CUEBALL.get(), CueBallEntity.createMobAttributes().build());
        event.put(DoomMobs.PROWLER.get(), ProwlerEntity.createMobAttributes().build());
        event.put(DoomMobs.DREADKNIGHT.get(), Hellknight2016Entity.createMobAttributes().build());
        event.put(DoomMobs.IMP_STONE.get(), ImpStoneEntity.createMobAttributes().build());
        event.put(DoomMobs.POSSESSEDWORKER.get(), PossessedScientistEntity.createMobAttributes().build());
        event.put(DoomMobs.DOOMHUNTER.get(), DoomHunterEntity.createMobAttributes().build());
        event.put(DoomMobs.WHIPLASH.get(), WhiplashEntity.createMobAttributes().build());
        event.put(DoomMobs.BARON2016.get(), BaronEntity.createMobAttributes().build());
        event.put(DoomMobs.ARMORBARON.get(), ArmoredBaronEntity.createMobAttributes().build());
        event.put(DoomMobs.ARACHNOTRONETERNAL.get(), ArachnotronEntity.createMobAttributes().build());
        event.put(DoomMobs.MAYKRDRONE.get(), MaykrDroneEntity.createMobAttributes().build());
        event.put(DoomMobs.SPIDERMASTERMIND2016.get(), SpiderMastermindEntity.createMobAttributes().build());
        event.put(DoomMobs.BLOODMAYKR.get(), BloodMaykrEntity.createMobAttributes().build());
        event.put(DoomMobs.ARCHMAKER.get(), ArchMakyrEntity.createMobAttributes().build());
        event.put(DoomMobs.FIREBARON.get(), FireBaronEntity.createMobAttributes().build());
        event.put(DoomMobs.TENTACLE.get(), TentacleEntity.createMobAttributes().build());
        event.put(DoomMobs.MOTHERDEMON.get(), MotherDemonEntity.createMobAttributes().build());
        event.put(DoomMobs.TURRET.get(), TurretEntity.createMobAttributes().build());
        event.put(DoomMobs.SUMMONER.get(), SummonerEntity.createMobAttributes().build());
        event.put(DoomMobs.REVENANT2016.get(), Revenant2016Entity.createMobAttributes().build());
        event.put(DoomMobs.CARCASS.get(), CarcassEntity.createMobAttributes().build());
    }

    /** {@code "spawn": {"type", "count", "weight"}}; 26.3 SpawnerData = type + IntProvider count, weight kept outside. */
    record WeightedSpawn(MobSpawnSettings.SpawnerData data, int weight) {
        static final Codec<WeightedSpawn> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                MobSpawnSettings.SpawnerData.CODEC.forGetter(WeightedSpawn::data),
                Codec.INT.fieldOf("weight").forGetter(WeightedSpawn::weight)
        ).apply(instance, WeightedSpawn::new));
    }

    record ModEntitySpawn(HolderSet<Biome> biomes, WeightedSpawn spawn) implements BiomeModifier {

        public static DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZER = DeferredRegister.create(
                NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MCDoom.MOD_ID);

        static Supplier<MapCodec<ModEntitySpawn>> DOOM_SPAWN_CODEC = SERIALIZER.register("mobspawns",
                () -> RecordCodecBuilder.mapCodec(
                        builder -> builder.group(Biome.LIST_CODEC.fieldOf("biomes").forGetter(
                                        ModEntitySpawn::biomes),
                                WeightedSpawn.CODEC.fieldOf("spawn").forGetter(
                                        ModEntitySpawn::spawn)).apply(builder, ModEntitySpawn::new)));

        @Override
        public void modify(@NotNull net.minecraft.core.RegistryAccess registries, @NotNull Holder<Biome> biome, @NotNull Phase phase, ModifiableBiomeInfo.BiomeInfo.@NotNull Builder builder) {
            if (phase == Phase.ADD && biomes.contains(biome)) {
                builder.getMobSpawnSettings().addSpawn(spawn.data().type(), spawn.weight(), spawn.data().count());
            }
        }

        @Override
        public @NotNull MapCodec<? extends BiomeModifier> codec() {
            return DOOM_SPAWN_CODEC.get();
        }
    }
}
