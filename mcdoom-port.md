---
name: mcdoom-port
description: MCDoom 1.21.1 merged into silly_doom_mod (NeoForge 26.1.2) — compiles and server boots clean; client/visual testing is next
metadata:
  node_type: memory
  type: project
  originSessionId: ab3f1718-2b0f-4b37-afa0-5691a3ea9156
  modified: 2026-10-28T15:13:07.404Z
---

MCDoom (AzureDoom, CC-BY-NC-4.0, NOT the user's mod) merged into `~/MCreatorWorkspaces/silly_doom_mod` (user's choice). Part of [[legacy-mod-ports]]. Source: `~/MCreatorWorkspaces/silly_doom_mod/mcdoom port/mcdoom-source/` (1.21.1). Backup before import: `~/Projects/backups/silly_doom_mod-before-mcdoom-2026-10-27.tar.gz`.

## State as of 2026-10-27 (end of session 2)
- `compileJava` passes (496 classes, 0 errors). Headless server boots with 0 errors; all 49 demons summoned and ticked 40s with no exceptions.
- **Client never launched yet** — rendering/models/textures/GUI untested. NEXT STEP: run client (MCreator "Run client" or `./gradlew runClient`), read `run/logs/latest.log`, fix.

## Layout / wiring (all survives MCreator "Regenerate code")
- Java in `src/main/java/mod/azure/doom/` (outside MCreator package). Started via user-code block in `SillyDoomModMod`: `new mod.azure.doom.NeoForgeMCDoomMod(modEventBus)`.
- toml user blocks: mixins `doom.neoforge.mixins.json`; deps azurelib ≥4.0.14, commonnetworking ≥1.0.23, smartbrainlib ≥2.0.3. AT user block has MCDoom ATs.
- Deps in `build.gradle` (NOT mcreator.gradle): azurelib-neo-26.1.2:4.0.14 (maven.azuredoom.com/mods), common-networking-neoforge:1.0.23-26.1.2 (blamejared), `maven.modrinth:smartbrainlib:qcqMdYOK`. build.gradle server run uses `run-server/` (+`--nogui`).
- `META-INF/services/` has MCDoom platform service files (needed!).
- Ids `doom:` → `silly_doom_mod:`; 7 clashes with LQDM got `doom_` prefix (ballista, chainsaw, cruciblesword, imp, marauder, meathook, pistol). 113 sounds (`doom.x`→`doom_x`) + 9 langs live in `.mcreator` sound_elements/language_map. workspace license set to "CC-BY-NC-4.0 (includes MCDoom by AzureDoom)"; `MCDOOM-LICENSE.txt` in resources.

## Key design decisions
- `mod.azure.doom.azcompat` = compatibility shim emulating AzureLib 2.x API on AzureLib 4 "Az" API: RawAnimation/AnimationController/AnimationState/GeoEntity/GeoItem/GeoBlockEntity (common) + client GeoModel, GeoEntityRenderer, GeoItemRenderer, GeoBlockRenderer, DoomAnimator/DoomItemAnimator/DoomBlockAnimator, PredicateDriver (runs 2.x predicates client-side each frame, sends AzCommand on change; triggered anims left alone until finished), BlockAndItemGeoLayer, AutoGlowingGeoLayer. `preRender` hook signature simplified to (PoseStack, T, AzBakedModel, partialTick).
- `registry/DoomIds` ThreadLocal gives item/block Properties their registry id (1.21.2+ requirement).
- SBL 2.0: getAlwaysRunningBehaviours/getIdleBehaviours/getFightingBehaviours(X brainOwner) returning List.of; brain made/ticked by SBL mixins.
- Weapon keys moved to `client/DoomClientInput` (ClientTickEvent): R reload, H hook, fire = vanilla use key. Arm pose via IClientItemExtensions (mixin removed).
- Item/armor/block renderers registered in `ClientListener` (AzItemRendererRegistry / AzArmorRendererRegistry). Item models: `items/*.json` generated; geo items = `minecraft:special` + `azurelib:azurelib`; conditions use our props `silly_doom_mod:nocenter` / `silly_doom_mod:broken`.
- Gun table recipes: RecipeType registered; client copy via OnDatapackSyncEvent.sendRecipes + RecipesReceivedEvent (`recipes/GunTableRecipes`); result is ItemStackTemplate.
- Accessories dropped: Daisy speed + Soul Cube totem now work from anywhere in inventory. Muzzle flash = vanilla light block (`helper/MuzzleLights`). Meathook flag = synced attachment `DoomAttachments.HAS_MEATHOOK`.
- Data converted: recipes ingredient format, loot (looting functions/conditions), advancement icons, doom_hell dimension_type/biome/noise router to 26.1 format. 48 spawn egg textures generated (colors from DoomItems).
- Fixed original MCDoom bugs: CueBall save/load swapped, gladiator_fight.json extra brace.

## Session 3 (2026-10-28)
- Source/scripts folder moved to `~/MCreatorWorkspaces/silly_doom_mod/mcdoom port/` (old ~/Projects path gone).
- Client launches to title + world without crash. Fixed: DoomSounds SoundEvent locations were `doom.x` (must equal registry name `doom_x` — 26.1 looks sounds up by `SoundEvent.location()`); added 113 doom_ entries to sounds.json (MCreator regenerate writes the same); gun_table/totem models dropped `builtin/entity` parent + item defs now `minecraft:special`+azurelib; 8 orphan spawn-egg models deleted; carcass egg texture made; `particle` textures added to geo item/e1m1 models.
- Added `AzIdentityRegistry.register` for all GeoItem items in `NeoForgeMCDoomMod.onInitialize` (without it AzureLib 4 warns "Could not find item stack UUID" and weapon fire/reload anims never play).
- User ran MCreator Regenerate (2026-10-28): MCreator now registers all doom_* SoundEvents itself (`SillyDoomModModSounds`), so `NeoForgeCommonRegistry.registerSound` only returns `DeferredHolder.create(SOUND_EVENT, id)` — never register sounds in MCDoom code again (duplicate key crash). Regenerate kept all other fixes.
- MCDoom content (332 java files) does NOT appear as MCreator elements — handwritten code; only sounds + lang are in the .mcreator. User asked about this.
- 2026-10-28 later: deleted user's 11 2D guns + their projectiles (Pistol SuperShotgun PlasmaRifle HeavyCannon CombatShotgun Ballista GaussCannon Bfg ChainGun UnMaykr RocketLauncher) — user's choice, MCDoom 3D guns replace them; EternalPistol + ToxicShooter kept. Backup: `~/Projects/backups/silly_doom_mod-before-gun-delete-2026-10-28.tar.gz`.
- Built-in datapack `src/main/resources/mcdoom_extras/` (registered via AddPackFindersEvent in NeoForgeMCDoomMod, TOP, always on): MCDoom gun villager trades (tags merge) + FULL override of `chests/doom_chest_loot` (MCreator edits to that loot table won't apply!). MCreator elements can't reference MCDoom items.
- Fixed merge bug: MCDoom code pointed at textures renamed during merge (pistol/ballista/chainsaw → doom_*, armor layer_1 → mcdoom_*).
- Edge-fixed (opaque rims) all user 2D weapon textures (anti-aliased semi-transparent edges made streaky sides in item/generated); originals in `~/Projects/backups/crucible-textures-2026-10-28/`.
- 2026-10-28 (later): MCDoom armor = custom material, Netherite defense+toughness x2 (`DoomArmor.DOOM_MATERIAL`; full set 40 but vanilla armor cap is 30). BFG Eternal/Doomed plasma shots spawned at 0,0,0 (MCDoom skipped `snapTo` for them) → now always snapped. Particle providers (plasma/doom_pistol/unmaykr) were never registered on NeoForge → added `ClientListener.registerParticles`; particle def renamed `particles/doom_pistol.json`.
- 2nd built-in pack `src/main/resources/big_weapons/` (CLIENT_RESOURCES, TOP): overrides models/item/<id>.json of the user's 25 tools + EternalPistol + ToxicShooter with 2x in-hand/ground scale, translation recomputed so the grip stays in hand. Generator: copy of logic = scale x2, t' = t - s*R*p (p = grip ≈ bottom-left tip +2.5px). New 2D weapons need a re-run.
- `/doomhell` command (`mod/azure/doom/command/DoomHellCommand.java`, NeoForge RegisterCommandsEvent): to doom_hell surface at same x/z (obsidian platform if lava), again inside = back to respawn. No permission requirement. User exploring doom_hell before choosing a new dimension (ideas offered: Mars UAC base [recommended], Sentinel Prime, E1M1 maze).
- doom_hell "crash" (2026-10-28) was really BulletEntity: player projectiles spawned at 0,0,0 (owner ctors set no position) → inside rock in doom_hell → client-side `kill((ServerLevel) level())` ClassCastException. Fixed: setPos in Bullet/BFG/Rocket/Grenade/MeatHook owner ctors; all `(ServerLevel) level()` kill/dropExperience casts guarded with instanceof (11 files); FireProjectile.onHitBlock had inverted isClientSide check.
- doom_hell spawns (mcdoom_extras pack): `neoforge/biome_modifier/doom_hell_spawns.json` (49 MCDoom mobs, weights by tier: fodder 30 1-3, heavy 10 1-2, superheavy 3, boss 1, ambient 2-8) + `doom_hell_spawn_costs.json` (charge 0.7 / budget 0.15 like soul sand valley, also covers the 7 MCreator mobs, which spawn everywhere via MCreator neoforge:any at weight 20 x4).
- Remaining harmless log noise: azurelib pack.mcmeta format warning, narrator flite.

## TODO (next sessions)
1. Client launch + fix whatever crashes/missing textures (geo models, animations, armor, guns in hand, GUI, particles).
2. Verify in game: demon animations (walk/attack/death), weapon fire/reload anims, sounds, gun table GUI + crafting, armor rendering, meathook chain, spawn eggs, doom_hell dimension/structures.
3. Known simplifications to revisit: BoltRender uses vanilla arrow model for bullets/drone/chaingun/fire bolts; MeleeRender glow layer; `nocenter` model swap only changes base model; armor has no idle animation.
4. Open in MCreator → accept "Regenerate code" → confirm build still passes and sounds/lang appear.
5. Headless check script: `~/MCreatorWorkspaces/silly_doom_mod/mcdoom port/port-scripts/runserver.sh <log> [secs]`.

**Why:** big port spanning sessions. **How to apply:** start with TODO 1; MCreator must be closed (or have a different workspace open) before editing `silly_doom_mod.mcreator`; build cmd in [[legacy-mod-ports]].
