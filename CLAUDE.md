# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**Insane's Survival Overhaul (ISO)** is a Minecraft mod for NeoForge 1.21.1 (Java 21) that overhauls survival gameplay. It is being ported from older Forge versions of IguanaTweaksReborn (ITR) and IguanaTweaksExpanded (ITE). The porting checklist is tracked in `PORTING.md`.

- Mod ID: `insanesurvivaloverhaul`
- Dependencies: InsaneLib (custom library), MixinExtras, EvalEx (formula evaluation)
- Config folder: `config/insanesurvivaloverhaul/`

## Build Commands

```bash
# Build the mod jar
./gradlew build

# Run Minecraft client
./gradlew runClient

# Run Minecraft server (no GUI, uses run-server/ directory)
./gradlew runServer

# Run data generators (outputs to src/generated/resources/)
./gradlew runData

# Run game tests
./gradlew runGameTestServer
```

There are no unit tests — testing is done by running the game.

## Architecture

### Module/Feature System (from InsaneLib)

All gameplay changes are implemented as **Features** inside **Modules**. This is the core pattern:

- **Modules** (`ISOModules.java`) — top-level groupings registered in TOML config: `animals`, `blocks`, `combat`, `death`, `effects`, `farming`, `hunger_health`, `items`, `mining`, `misc`, `mobs`, `movement`, `respawn`, `sleep`, `world`. Modules are SERVER: features without `@ConfigType` go in `server.toml` (synced to clients). There is no separate client module.
  - Integrated packs (`addServerPack`/`addClientPack`) are found before the SERVER config is loaded, so their toggles go in a `<Feature>Common` feature with `@ConfigType(ModConfig.Type.COMMON)`.
  - Client-only methods (`@OnlyIn(Dist.CLIENT)`, client events, `Minecraft`, `LocalPlayer`, ...) go in a `<Feature>Client` feature with `@ConfigType(ModConfig.Type.CLIENT)` and `canBeDisabled = false`, checking `isEnabled(<Feature>.class)`. Never use `this.isEnabled()` in a `<Feature>Client`: it also checks the module "Enable" in `client.toml`, letting the client disable what the server enabled. CLIENT features are not loaded on dedicated servers, so SERVER/COMMON features must never reference `<Feature>Client` classes. Features only register their `@SubscribeEvent` instance methods on `NeoForge.EVENT_BUS`: mod bus events (e.g. `RegisterGuiLayersEvent`, `RegisterKeyMappingsEvent`) stay static methods of the `<Feature>Client`, registered in the client branch of the `InsaneSO` constructor.
- **Features** — classes annotated with `@LoadFeature(module = ISOModules.X)` that extend `Feature` or `JsonFeature`. Each feature auto-registers itself and its `@Config`-annotated fields into the config file. Features subscribe to NeoForge events via `@SubscribeEvent` methods on the class itself.
  - **One feature per change**: every gameplay change has its own feature, so it can be toggled on its own. Never add options to a catch-all feature (there are no more `Tweaks`, `Nerfs`, `Misc...` features). Only options about the same subject go in the same feature (e.g. `NoteBlocks`, `Cacti`, `IronGolems`).
    - A change that's only on/off has no `@Config`: the feature itself is the toggle, its description is the one in `@LoadFeature` and changes off by default use `enabledByDefault = false`.
    - The config name comes from the class name (`WaterFallDamage` -> "Water fall damage"), set `name` only when it doesn't read well. Option names don't repeat the feature's name.
    - Features go in the module of what they change, `misc` is only for what doesn't fit elsewhere. Purely client changes are standalone `@ConfigType(ModConfig.Type.CLIENT)` features with their own toggle.
    - Integrated packs are the exception: their toggles stay grouped in `Packs` and in the `<Feature>Common` features (e.g. `MiscMobsCommon`).
- **JsonFeature** — features that load additional configuration from JSON files in the config folder (e.g., `WeightedArmor` loads `enchantments_weights.json`). These can sync data to clients.

Feature check pattern: `Feature.isEnabled(MyFeature.class)` or `this.isEnabled()` inside a feature.

### Package Structure

```
module/
  animals/      — breeding, well fed, aging, growth, animal products (shared livestock data)
  blocks/       — note blocks, cacti, signs, pistons, etc.
  combat/       — armor, crits, knockback, piercing, shields, bows, etc.
  death/        — death-related tweaks
  effects/      — potions and effects changes
  farming/      — crops, bone meal, hoes, plants growth
  hungerhealth/ — exhaustion, food/drinks, health regen
  items/        — disabled items, stack sizes, copper equipment, etc.
  mining/       — block definitions, materials/ores, mining speed
  misc/         — packs (integrated data packs), GUI/chat changes, what doesn't fit elsewhere
  mobs/         — mob equipment, spawning, zombie siege
  movement/     — terrain slowdown, weighted armor, climbable, swimming, etc.
  respawn/      — ghostly, respawn range and penalties, echo pillar
  sleep/        — sleep-related tweaks
  world/        — fluids, seasons, etc.

mixin/
  accessor/     — @Accessor mixins exposing private fields/methods
  module/       — gameplay mixins, mirroring the module/ structure

setup/          — ISORegistries (DeferredRegister wrappers), NetworkHandler, ClientSetup
data/generator/ — Data gen providers (tags, recipes, block states, item models)
```

### Mixins

- Accessor mixins in `mixin/accessor/` expose private Minecraft internals.
- Gameplay mixins in `mixin/module/` follow the naming convention `TargetClassMixin_FeatureName.java`. Features with more than one mixin have them in a subpackage named after the feature; client mixins go in the module's `client/` package.
- Mixin methods must be prefixed with `insanesurvivaloverhaul$` and have a javadoc explaining what they do.
- Use MixinExtras injectors (`@ModifyExpressionValue`, `@WrapOperation`, `@WrapWithCondition`, `@ModifyReturnValue`, `@Local`, ...) wherever possible instead of plain Mixin ones (`@Redirect`, `@ModifyVariable`, `@Inject` with `cancellable`, `@Overwrite`), as they're compatible with other mods' mixins on the same target.

### EMI Info

Static info pages about ISO's own blocks/items are JSON files in `src/main/resources/assets/emi/recipe/additions/insanesurvivaloverhaul_<name>.json` (`"type": "emi:info"`, `stacks`, `text` as lang keys), loaded by EMI without code. `emi/ISOEmiPlugin.java` registers the pages about changes to vanilla blocks/items and the ones whose lines depend on config or on stacks computed at runtime, each gated by the feature/config it describes (plus EMI-only recipes). Every info page, the JSON ones too, is hidden when the `EmiInfoPages` client feature is disabled, so code ones always go in `addInfos`. Whenever a feature is added or modified, evaluate whether an EMI info should be added or updated. Texts (`emi.info.insanesurvivaloverhaul.*` in `en_us.json`) are short and simple English, without exact values unless needed to use the mechanic; always say where an item obtained from loot (chests, mob drops, fishing, trades) comes from, as EMI doesn't show it. Skip what's already explained by recipes, tooltips or advancements.

### Integrated Data Packs

The `Packs` feature (`module/misc/Packs.java`) registers integrated resource/data packs from `src/main/resources/integrated_packs/`. These are optional packs bundled with the mod and conditionally enabled based on feature config (e.g., `villagers_overhaul`, `crops`, `no_food_in_furnace`).

Packs are registered via `InsaneSO.addServerPack(...)` or `InsaneSO.addClientPack(...)`.

### Registries

`ISORegistries.java` holds all `DeferredRegister` instances. Two registers target the `minecraft` namespace (`MINECRAFT_ITEMS`, `MINECRAFT_ARMOR_MATERIALS`) to override vanilla entries.

### Data Generation

Run `./gradlew runData` to regenerate files into `src/generated/resources/`. Data providers are registered in `InsaneSO.gatherData()`. Generated files are committed to source control.

### Config

- Common config: `config/insanesurvivaloverhaul/common.toml`
- Client config: `config/insanesurvivaloverhaul/client.toml`
- Server config: `config/insanesurvivaloverhaul/server.toml` (per-world override in `<world>/serverconfig/insanesurvivaloverhaul/server.toml`, synced to clients)
- JSON configs (per JsonFeature): `config/insanesurvivaloverhaul/<feature>/`

Don't write code unless prompted or confirmed to do.
The 1.20.1 version of the mod is in C:\Users\delvi\source\repos\Insane96\IguanaTweaksReborn\, whilest other mods, such as InsaneLib are in C:\Users\delvi\source\repos\Insane96\

## Minecraft/NeoForge Sources

The decompiled Java sources for Minecraft/NeoForge (1.21.1, `net.neoforged.moddev` plugin) are already extracted to `C:\Users\delvi\.gradle\mc-sources\1.21.1-neoforge\` (normal package layout, e.g. `net/minecraft/world/entity/LivingEntity.java`) — read directly from there with Read/Grep/Glob instead of asking the user.

If missing or needing regeneration, the source jar is in the NeoForm cache at `~/.gradle/caches/neoformruntime/intermediate_results/mergeWithSources_*_output.jar` (pick the most recent by date) — extract it with `unzip` into the folder above, discarding the `.class` files.

## Website & Wiki

The website source (if any) is in `D:\Programming\Web Creations\Website\insane96.eu` (git repository, remote `Insane96/Website`). This mod's page is in `projects\mods\<modid>\`, with one folder per Minecraft version.  
The wiki source (if any) is in this repo's parent folder under `<mod_name>.wiki`.

## Changelog

Don't mention config option names in `changelog.md`: describe the change in gameplay terms only (e.g. "now get 2 sockets by default", not "`defaultSockets` config option").
