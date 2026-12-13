package mod.azure.doom.registry;

import mod.azure.doom.MCDoom;
import mod.azure.doom.registry.interfaces.CommonSoundRegistryInterface;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public class DoomSounds {

    public static final Supplier<SoundEvent> MICROWAVE_BEAM = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_microwave",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_microwave")));

    public static final Supplier<SoundEvent> EMPTY = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_emptyclip",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_emptyclip")));
    public static final Supplier<SoundEvent> BEEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_grenadeabouttoexplode",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_grenadeabouttoexplode")));

    public static final Supplier<SoundEvent> BFG_FIRING = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_bfg_firing",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_bfg_firing")));
    public static final Supplier<SoundEvent> BFG_HIT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_bfg_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_bfg_hit")));

    public static final Supplier<SoundEvent> PLASMA_FIRING = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_plasmafire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_plasmafire")));
    public static final Supplier<SoundEvent> PLASMA_HIT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_plasmahit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_plasmahit")));

    public static final Supplier<SoundEvent> HEAVY_CANNON = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_heavy_cannon",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_heavy_cannon")));

    public static final Supplier<SoundEvent> CHAINSAW_ATTACKING = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_chainsaw_attacking",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_chainsaw_attacking")));
    public static final Supplier<SoundEvent> CHAINSAW_IDLE = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_chainsaw_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_chainsaw_idle")));

    public static final Supplier<SoundEvent> ROCKET_FIRING = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_rocketfire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_rocketfire")));
    public static final Supplier<SoundEvent> ROCKET_HIT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_rockethit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_rockethit")));

    public static final Supplier<SoundEvent> SHOOT1 = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_shoot1",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_shoot1")));

    public static final Supplier<SoundEvent> CHAINGUN_SHOOT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_chaingun_fire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_chaingun_fire")));

    public static final Supplier<SoundEvent> PISTOL_HIT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pistol_fire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pistol_fire")));

    public static final Supplier<SoundEvent> CLIPRELOAD = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_clipreload",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_clipreload")));

    public static final Supplier<SoundEvent> SHOTGUN_SHOOT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_shotgun_fire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_shotgun_fire")));

    public static final Supplier<SoundEvent> SHOTGUNRELOAD = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_shotgunreload",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_shotgunreload")));

    public static final Supplier<SoundEvent> SUPER_SHOTGUN_SHOOT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_super_shotgun_fire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_super_shotgun_fire")));

    public static final Supplier<SoundEvent> UNMAKYR_FIRE = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_unmakyr_fire",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_unmakyr_fire")));

    public static final Supplier<SoundEvent> LOADING_END = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_loading_end",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_loading_end")));

    public static final Supplier<SoundEvent> QUICK1_1 = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_quick1_1",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_quick1_1")));

    public static final Supplier<SoundEvent> CRUCIBLE_LEFT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_left",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_left")));
    public static final Supplier<SoundEvent> CRUCIBLE_RIGHT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_right",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_right")));
    public static final Supplier<SoundEvent> CRUCIBLE_STAB = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_stab",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_stab")));

    public static final Supplier<SoundEvent> CRUCIBLE_HAMMER = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_hammer",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_hammer")));
    public static final Supplier<SoundEvent> CRUCIBLE_AXE_RIGHT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_axe_right",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_axe_right")));
    public static final Supplier<SoundEvent> CRUCIBLE_AXE_LEFT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "crucible_axe_left",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("crucible_axe_left")));

    public static final Supplier<SoundEvent> E1M1 = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_e1m1",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_e1m1")));
    public static final Supplier<SoundEvent> NETHERAMBIENT_GEOFFPLAYSGUITAR = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, 
            "doom_netherambient_geoffplaysguitar",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_netherambient_geoffplaysguitar")));

    public static final Supplier<SoundEvent> IMP_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_imp_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_imp_ambient")));
    public static final Supplier<SoundEvent> IMP_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_imp_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_imp_death")));
    public static final Supplier<SoundEvent> IMP_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_imp_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_imp_hurt")));
    public static final Supplier<SoundEvent> IMP_STEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_imp_step",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_imp_step")));

    public static final Supplier<SoundEvent> ARCHVILE_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_death")));
    public static final Supplier<SoundEvent> ARCHVILE_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_hit")));
    public static final Supplier<SoundEvent> ARCHVILE_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_idle")));
    public static final Supplier<SoundEvent> ARCHVILE_PORTAL = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_portal",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_portal")));
    public static final Supplier<SoundEvent> ARCHVILE_SCREAM = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_scream",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_scream")));
    public static final Supplier<SoundEvent> ARCHVILE_STARE = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arch_vile_stare",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arch_vile_stare")));

    public static final Supplier<SoundEvent> BARON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_baron_angry",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_baron_angry")));
    public static final Supplier<SoundEvent> BARON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_baron_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_baron_death")));
    public static final Supplier<SoundEvent> BARON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_baron_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_baron_hurt")));
    public static final Supplier<SoundEvent> BARON_STEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_baron_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_baron_say")));

    public static final Supplier<SoundEvent> PINKY_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pinky_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pinky_idle")));
    public static final Supplier<SoundEvent> PINKY_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pinky_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pinky_death")));
    public static final Supplier<SoundEvent> PINKY_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pinky_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pinky_hurt")));
    public static final Supplier<SoundEvent> PINKY_STEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pinky_step",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pinky_step")));
    public static final Supplier<SoundEvent> PINKY_YELL = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pinky_yell",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pinky_yell")));

    public static final Supplier<SoundEvent> LOST_SOUL_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_lost_soul_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_lost_soul_death")));
    public static final Supplier<SoundEvent> LOST_SOUL_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_lost_soul_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_lost_soul_say")));

    public static final Supplier<SoundEvent> CACODEMON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cacodemon_moan",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cacodemon_moan")));
    public static final Supplier<SoundEvent> CACODEMON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cacodemon_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cacodemon_death")));
    public static final Supplier<SoundEvent> CACODEMON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cacodemon_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cacodemon_hit")));
    public static final Supplier<SoundEvent> CACODEMON_AFFECTIONATE_SCREAM = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, 
            "doom_cacodemon_affectionate_scream",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cacodemon_affectionate_scream")));

    public static final Supplier<SoundEvent> SPIDERDEMON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_spiderdemon_step",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_spiderdemon_step")));
    public static final Supplier<SoundEvent> SPIDERDEMON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_spiderdemon_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cacodemon_death")));
    public static final Supplier<SoundEvent> SPIDERDEMON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_spiderdemon_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_spiderdemon_say")));

    public static final Supplier<SoundEvent> ZOMBIEMAN_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_zombieman_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_zombieman_idle")));
    public static final Supplier<SoundEvent> ZOMBIEMAN_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_zombieman_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_zombieman_death")));
    public static final Supplier<SoundEvent> ZOMBIEMAN_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_zombieman_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_zombieman_hurt")));

    public static final Supplier<SoundEvent> CYBERDEMON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cyberdemon_throw",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cyberdemon_throw")));
    public static final Supplier<SoundEvent> CYBERDEMON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cyberdemon_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cyberdemon_death")));
    public static final Supplier<SoundEvent> CYBERDEMON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cyberdemon_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cyberdemon_hit")));
    public static final Supplier<SoundEvent> CYBERDEMON_STEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_cyberdemon_walk",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_cyberdemon_walk")));

    public static final Supplier<SoundEvent> MANCUBUS_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mancubus_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mancubus_say")));
    public static final Supplier<SoundEvent> MANCUBUS_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mancubus_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mancubus_death")));
    public static final Supplier<SoundEvent> MANCUBUS_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mancubus_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mancubus_hit")));
    public static final Supplier<SoundEvent> MANCUBUS_STEP = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mancubus_walk",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mancubus_walk")));

    public static final Supplier<SoundEvent> REVENANT_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_revenant_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_revenant_say")));
    public static final Supplier<SoundEvent> REVENANT_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_revenant_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_revenant_death")));
    public static final Supplier<SoundEvent> REVENANT_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_revenant_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_revenant_hurt")));
    public static final Supplier<SoundEvent> REVENANT_ATTACK = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_revenant_attack",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_revenant_attack")));
    public static final Supplier<SoundEvent> REVENANT_DOOT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_revenant_doot",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_revenant_doot")));

    public static final Supplier<SoundEvent> HELLKNIGHT_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_hellknight_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_hellknight_say")));
    public static final Supplier<SoundEvent> HELLKNIGHT_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_hellknight_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_hellknight_death")));
    public static final Supplier<SoundEvent> HELLKNIGHT_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_hellknight_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_hellknight_hurt")));

    public static final Supplier<SoundEvent> PAIN_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pain_say",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pain_say")));
    public static final Supplier<SoundEvent> PAIN_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pain_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pain_death")));
    public static final Supplier<SoundEvent> PAIN_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_pain_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_pain_hurt")));

    public static final Supplier<SoundEvent> ICON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_icon_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_icon_ambient")));
    public static final Supplier<SoundEvent> ICON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_icon_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_icon_death")));
    public static final Supplier<SoundEvent> ICON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_icon_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_icon_hurt")));

    public static final Supplier<SoundEvent> ARACHNOTRON_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arachnotron_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arachnotron_idle")));
    public static final Supplier<SoundEvent> ARACHNOTRON_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arachnotron_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arachnotron_death")));
    public static final Supplier<SoundEvent> ARACHNOTRON_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_arachnotron_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_arachnotron_hurt")));

    public static final Supplier<SoundEvent> BALLISTA_FIRING = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_ballista_firing",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_ballista_firing")));

    public static final Supplier<SoundEvent> PSOLDIER_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_psoldier_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_psoldier_idle")));
    public static final Supplier<SoundEvent> PSOLDIER_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_psoldier_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_psoldier_death")));
    public static final Supplier<SoundEvent> PSOLDIER_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_psoldier_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_psoldier_hit")));

    public static final Supplier<SoundEvent> GARGOLYE_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_gargolye_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_gargolye_idle")));
    public static final Supplier<SoundEvent> GARGOLYE_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_gargolye_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_gargolye_death")));
    public static final Supplier<SoundEvent> GARGOLYE_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_gargolye_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_gargolye_hit")));

    public static final Supplier<SoundEvent> MECHA_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mecha_idle",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mecha_idle")));
    public static final Supplier<SoundEvent> MECHA_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mecha_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mecha_death")));
    public static final Supplier<SoundEvent> MECHA_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mecha_hit",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mecha_hit")));

    public static final Supplier<SoundEvent> WHIPLASH_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_whiplash_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_whiplash_ambient")));
    public static final Supplier<SoundEvent> WHIPLASH_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_whiplash_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_whiplash_death")));
    public static final Supplier<SoundEvent> WHIPLASH_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_whiplash_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_whiplash_hurt")));

    public static final Supplier<SoundEvent> DOOMHUNTER_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_doomhunter_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_doomhunter_ambient")));
    public static final Supplier<SoundEvent> DOOMHUNTER_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_doomhunter_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_doomhunter_death")));
    public static final Supplier<SoundEvent> DOOMHUNTER_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_doomhunter_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_doomhunter_hurt")));
    public static final Supplier<SoundEvent> DOOMHUNTER_PHASECHANGE = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, 
            "doom_doomhunter_phasechange",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_doomhunter_phasechange")));

    public static final Supplier<SoundEvent> MAKYR_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_maykr_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_maykr_ambient")));
    public static final Supplier<SoundEvent> MAKYR_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_maykr_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_maykr_death")));
    public static final Supplier<SoundEvent> MAKYR_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_maykr_hurt",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_maykr_hurt")));

    public static final Supplier<SoundEvent> MOTHER_AMBIENT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mother_ambient",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mother_ambient")));
    public static final Supplier<SoundEvent> MOTHER_DEATH = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mother_death",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mother_death")));
    public static final Supplier<SoundEvent> MOTHER_ATTACK = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mother_attack",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mother_attack")));
    public static final Supplier<SoundEvent> MOTHER_HURT = CommonSoundRegistryInterface.registerSound(MCDoom.MOD_ID, "doom_mother_pain",
            () -> SoundEvent.createVariableRangeEvent(MCDoom.modResource("doom_mother_pain")));

    public static void init() {
    }
}
