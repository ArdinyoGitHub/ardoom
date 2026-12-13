package mod.azure.doom;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.serialization.MapCodec;
import mod.azure.azurelib.render.armor.AzArmorRendererRegistry;
import mod.azure.azurelib.render.item.AzItemRendererRegistry;
import mod.azure.doom.client.DoomKeyBinds;
import mod.azure.doom.client.gui.GunTableScreen;
import mod.azure.doom.client.render.armors.DoomRender;
import mod.azure.doom.client.render.item.GrenadeItemRender;
import mod.azure.doom.client.render.item.GunCraftingItemRender;
import mod.azure.doom.client.render.item.TotemItemRender;
import mod.azure.doom.client.render.weapons.GunRender;
import mod.azure.doom.client.render.weapons.MeleeRender;
import mod.azure.doom.helper.CommonUtils;
import mod.azure.doom.items.armor.DoomArmor;
import mod.azure.doom.items.blockitems.DoomBlockItem;
import mod.azure.doom.items.weapons.BaseSwordItem;
import mod.azure.doom.items.weapons.DoomBaseItem;
import mod.azure.doom.items.weapons.GrenadeItem;
import mod.azure.doom.recipes.GunTableRecipes;
import mod.azure.doom.registry.DoomMobs;
import mod.azure.doom.registry.DoomRecipes;
import mod.azure.doom.registry.DoomScreens;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterConditionalItemModelPropertyEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.Nullable;

import mod.azure.doom.client.render.mobs.ambient.CueBallRender;
import mod.azure.doom.client.render.mobs.ambient.GoreNestRender;
import mod.azure.doom.client.render.mobs.ambient.TentacleRender;
import mod.azure.doom.client.render.mobs.ambient.TurretRender;
import mod.azure.doom.client.render.mobs.boss.*;
import mod.azure.doom.client.render.mobs.fodder.*;
import mod.azure.doom.client.render.mobs.heavy.*;
import mod.azure.doom.client.render.mobs.superheavy.*;
import mod.azure.doom.client.render.projectiles.*;
import mod.azure.doom.client.render.projectiles.entity.*;
import mod.azure.doom.client.render.tile.BarrelRender;
import mod.azure.doom.client.render.tile.GunCraftingRender;
import mod.azure.doom.client.render.tile.TotemRender;

@EventBusSubscriber(modid = MCDoom.MOD_ID, value = Dist.CLIENT)
public class ClientListener {

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DoomMobs.MEATHOOOK_ENTITY.get(), MeatHookEntityRenderer::new);
        event.registerEntityRenderer(DoomMobs.GRENADE.get(), GrenadeRender::new);
        event.registerEntityRenderer(DoomMobs.BULLETS.get(), BulletsRender::new);
        event.registerEntityRenderer(DoomMobs.BFG_CELL.get(), BFGCellRender::new);
        event.registerEntityRenderer(DoomMobs.ROCKET.get(), RocketRender::new);
        event.registerEntityRenderer(DoomMobs.GLADIATORMACE.get(), GladiatorMaceRender::new);
        event.registerEntityRenderer(DoomMobs.DRONEBOLT.get(), DroneBoltRender::new);
        event.registerEntityRenderer(DoomMobs.FIRE.get(), FireProjectileRender::new);
        event.registerEntityRenderer(DoomMobs.BLOODBOLT.get(), BloodBoltRender::new);
        event.registerEntityRenderer(DoomMobs.BARENBLAST.get(), BarenBlastRender::new);
        event.registerEntityRenderer(DoomMobs.LOST_SOUL.get(), LostSoulRender::new);
        event.registerEntityRenderer(DoomMobs.LOST_SOUL_ETERNAL.get(), LostSoulEternalRender::new);
        event.registerEntityRenderer(DoomMobs.IMP.get(), ImpRender::new);
        event.registerEntityRenderer(DoomMobs.ARACHNOTRON.get(), ArachonotronRender::new);
        event.registerEntityRenderer(DoomMobs.PINKY.get(), PinkyRender::new);
        event.registerEntityRenderer(DoomMobs.CACODEMON.get(), CacodemonRender::new);
        event.registerEntityRenderer(DoomMobs.ARCHVILE.get(), ArchvileRender::new);
        event.registerEntityRenderer(DoomMobs.BARON.get(), BaronRender::new);
        event.registerEntityRenderer(DoomMobs.MANCUBUS.get(), MancubusRender::new);
        event.registerEntityRenderer(DoomMobs.SPIDERMASTERMIND.get(), SpiderMastermindRender::new);
        event.registerEntityRenderer(DoomMobs.ZOMBIEMAN.get(), ZombiemanRender::new);
        event.registerEntityRenderer(DoomMobs.REVENANT.get(), RevenantRender::new);
        event.registerEntityRenderer(DoomMobs.CHAINGUNNER.get(), ChaingunnerRender::new);
        event.registerEntityRenderer(DoomMobs.SHOTGUNGUY.get(), ShotgunguyRender::new);
        event.registerEntityRenderer(DoomMobs.MARAUDER.get(), MarauderRender::new);
        event.registerEntityRenderer(DoomMobs.PAIN.get(), PainRender::new);
        event.registerEntityRenderer(DoomMobs.HELLKNIGHT.get(), HellknightRender::new);
        event.registerEntityRenderer(DoomMobs.CYBERDEMON.get(), CyberdemonRender::new);
        event.registerEntityRenderer(DoomMobs.UNWILLING.get(), UnwillingRender::new);
        event.registerEntityRenderer(DoomMobs.ICONOFSIN.get(), IconofsinRender::new);
        event.registerEntityRenderer(DoomMobs.POSSESSEDSCIENTIST.get(), PossessedScientistRender::new);
        event.registerEntityRenderer(DoomMobs.POSSESSEDSOLDIER.get(), PossessedSoldierRender::new);
        event.registerEntityRenderer(DoomMobs.ENGERYCELLMOB.get(), EnergyCellMobRender::new);
        event.registerEntityRenderer(DoomMobs.ROCKETMOB.get(), RocketMobRender::new);
        event.registerEntityRenderer(DoomMobs.CHAINGUN_MOB.get(), ChaingunMobRender::new);
        event.registerEntityRenderer(DoomMobs.GORE_NEST.get(), GoreNestRender::new);
        event.registerEntityRenderer(DoomMobs.MECHAZOMBIE.get(), MechaZombieRender::new);
        event.registerEntityRenderer(DoomMobs.GARGOYLE.get(), GargoyleRender::new);
        event.registerEntityRenderer(DoomMobs.HELLKNIGHT2016.get(), Hellknight2016Render::new);
        event.registerEntityRenderer(DoomMobs.DOOMFIRE.get(), ArchvileFiringRender::new);
        event.registerEntityRenderer(DoomMobs.SPECTRE.get(), SpectreRender::new);
        event.registerEntityRenderer(DoomMobs.CUEBALL.get(), CueBallRender::new);
        event.registerEntityRenderer(DoomMobs.PROWLER.get(), ProwlerRender::new);
        event.registerEntityRenderer(DoomMobs.DREADKNIGHT.get(), DreadKnightRender::new);
        event.registerEntityRenderer(DoomMobs.IMP_STONE.get(), ImpStoneRender::new);
        event.registerEntityRenderer(DoomMobs.POSSESSEDWORKER.get(), PossessedWorkerRender::new);
        event.registerEntityRenderer(DoomMobs.DOOMHUNTER.get(), DoomHunterRender::new);
        event.registerEntityRenderer(DoomMobs.WHIPLASH.get(), WhiplashRender::new);
        event.registerEntityRenderer(DoomMobs.BARON2016.get(), Baron2016Render::new);
        event.registerEntityRenderer(DoomMobs.FIREBARON.get(), FireBaronRender::new);
        event.registerEntityRenderer(DoomMobs.ARMORBARON.get(), ArmoredBaronRender::new);
        event.registerEntityRenderer(DoomMobs.MAYKRDRONE.get(), MaykrDroneRender::new);
        event.registerEntityRenderer(DoomMobs.BLOODMAYKR.get(), BloodMaykrRender::new);
        event.registerEntityRenderer(DoomMobs.ARCHMAKER.get(), ArchMaykrRender::new);
        event.registerEntityRenderer(DoomMobs.SPIDERMASTERMIND2016.get(), SpiderMastermind2016Render::new);
        event.registerEntityRenderer(DoomMobs.ARACHNOTRONETERNAL.get(), ArachonotronEternalRender::new);
        event.registerEntityRenderer(DoomMobs.TENTACLE.get(), TentacleRender::new);
        event.registerEntityRenderer(DoomMobs.MOTHERDEMON.get(), MotherDemonRender::new);
        event.registerEntityRenderer(DoomMobs.TURRET.get(), TurretRender::new);
        event.registerEntityRenderer(DoomMobs.SUMMONER.get(), SummonerRender::new);
        event.registerEntityRenderer(DoomMobs.REVENANT2016.get(), Revenant2016Render::new);
        event.registerEntityRenderer(DoomMobs.GLADIATOR.get(), GladiatorRender::new);
        event.registerEntityRenderer(DoomMobs.CARCASS.get(), CarcassRender::new);

        event.registerEntityRenderer(DoomMobs.BARREL.get(), BarrelRender::new);
        event.registerBlockEntityRenderer(DoomMobs.TOTEM_BLOCK.get(), context -> new TotemRender());
        event.registerBlockEntityRenderer(DoomMobs.GUN_TABLE_ENTITY.get(), context -> new GunCraftingRender());
    }

    @SubscribeEvent
    public static void registerParticles(final net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent event) {
        // the NeoForge side of MCDoom never registered these (only Fabric did), so gun shot trails were invisible
        event.registerSpriteSet(mod.azure.doom.registry.DoomParticles.PLASMA.get(), mod.azure.doom.particles.PlasmaParticle.Factory::new);
        event.registerSpriteSet(mod.azure.doom.registry.DoomParticles.PISTOL.get(), mod.azure.doom.particles.PlasmaParticle.Factory::new);
        event.registerSpriteSet(mod.azure.doom.registry.DoomParticles.UNMAYKR.get(), mod.azure.doom.particles.PlasmaParticle.Factory::new);
    }

    @SubscribeEvent
    public static void registerScreens(final RegisterMenuScreensEvent event) {
        event.register(DoomScreens.SCREEN_HANDLER_TYPE.get(), GunTableScreen::new);
    }

    /**
     * AzureLib 4 renderers are looked up per item instead of being created by the item ({@code createRenderer} in
     * 2.x). The items' {@code items/*.json} definitions point at the {@code azurelib:azurelib} special model.
     */
    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        for (var holder : NeoForgeMCDoomMod.ITEMS.getEntries()) {
            var item = holder.get();
            if (item instanceof DoomBaseItem gun)
                AzItemRendererRegistry.register(gun, () -> new GunRender<>(gun.getGunTypeEnum()));
            else if (item instanceof BaseSwordItem melee)
                AzItemRendererRegistry.register(melee, () -> new MeleeRender<>(melee.getmeleeWeaponEnum()));
            else if (item instanceof GrenadeItem grenade)
                AzItemRendererRegistry.register(grenade, GrenadeItemRender::new);
            else if (item instanceof DoomBlockItem blockItem)
                AzItemRendererRegistry.register(blockItem, "totem".equals(blockItem.getId()) ? TotemItemRender::new : GunCraftingItemRender::new);
            else if (item instanceof DoomArmor armor)
                AzArmorRendererRegistry.register(armor, () -> new DoomRender(armor.getArmorTypeEnum()));
        }
    }

    /** Guns are held like a drawn bow (was a PlayerRenderer mixin). */
    @SubscribeEvent
    public static void registerClientExtensions(final RegisterClientExtensionsEvent event) {
        var guns = NeoForgeMCDoomMod.ITEMS.getEntries().stream().map(holder -> holder.get())
                .filter(item -> item instanceof DoomBaseItem).toArray(net.minecraft.world.item.Item[]::new);
        event.registerItem(new IClientItemExtensions() {
            @Override
            public HumanoidModel.@Nullable ArmPose getArmPose(LivingEntity entity, InteractionHand hand, ItemStack stack) {
                return HumanoidModel.ArmPose.BOW_AND_ARROW;
            }
        }, guns);
    }

    /** Replacements for the 1.21.1 {@code ItemProperties} predicates, for use in {@code items/*.json} conditions. */
    @SubscribeEvent
    public static void registerItemModelProperties(final RegisterConditionalItemModelPropertyEvent event) {
        event.register(MCDoom.modResource("broken"), Broken.MAP_CODEC);
        event.register(MCDoom.modResource("nocenter"), NonCentered.MAP_CODEC);
    }

    /** Crucible/axe "broken" and chainsaw "stalled": out of charge. */
    public record Broken() implements ConditionalItemModelProperty {
        public static final MapCodec<Broken> MAP_CODEC = MapCodec.unit(new Broken());

        @Override
        public boolean get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity owner, int seed, ItemDisplayContext context) {
            return !CommonUtils.isUsable(stack);
        }

        @Override
        public MapCodec<Broken> type() {
            return MAP_CODEC;
        }
    }

    public record NonCentered() implements ConditionalItemModelProperty {
        public static final MapCodec<NonCentered> MAP_CODEC = MapCodec.unit(new NonCentered());

        @Override
        public boolean get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity owner, int seed, ItemDisplayContext context) {
            return CommonUtils.nonCentered();
        }

        @Override
        public MapCodec<NonCentered> type() {
            return MAP_CODEC;
        }
    }

    @SubscribeEvent
    public static void registerKeys(final RegisterKeyMappingsEvent event) {
        var category = new KeyMapping.Category(MCDoom.modResource("binds"));
        event.registerCategory(category);
        DoomKeyBinds.HOOK = new KeyMapping("key.doom.meathook", InputConstants.KEY_H, category);
        DoomKeyBinds.RELOAD = new KeyMapping("key.doom.reload", InputConstants.KEY_R, category);
        event.register(DoomKeyBinds.HOOK);
        event.register(DoomKeyBinds.RELOAD);
    }

    @SubscribeEvent
    public static void onRecipesReceived(final RecipesReceivedEvent event) {
        GunTableRecipes.setClientRecipes(event.getRecipeMap().byType(DoomRecipes.GUN_TABLE_TYPE.get()));
    }
}
