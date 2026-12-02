# Fabrication / Forgery — Feature List

Source: https://falsehoodmc.github.io/ (Fabrication for Fabric, Forgery for Forge). 247 features listed on the page; Fabrication's own meta/config-screen options (Config Screen, Config Command, Atlas Viewer, Dark Mode, Reduced Motion, Limit Runtime Configs, category toggles) are left out.

## How sides are mapped

| This report | Fabrication label | Meaning for ISO |
|---|---|---|
| **Client** | Client Only | `<Feature>Client` (`@ConfigType(CLIENT)`) or client-only mixins |
| **Common** | Server & Client, Server & Client (Client Optional), Server or Client | Logic on the server, but the client needs it too (tooltips, prediction, keybinds, rendering of synced data) |
| **Server** | Server Only | Plain SERVER feature, vanilla clients work |

**ISO** column: an existing ISO feature that touches the same mechanic. It's only a hint from a quick name/code search, not a verified overlap.

---

## Server (161)

### Fixes

| Feature | Description | ISO |
|---|---|---|
| Stable Cacti Break Vanilla Compat | Also no breaking when growing next to blocks (breaks cactus farms). | |
| Silverfish Step | Silverfish play their step sound. | |

### Utility

| Feature | Description | ISO |
|---|---|---|
| Ping Privacy | No server list ping data to IPs that didn't log in recently. | |

### Tweaks

| Feature | Description | ISO |
|---|---|---|
| Arrows Work In Water | Less arrow drag underwater. | `Bows` |
| Bush Walk Doesn't Hurt When Sneaking | ... when sneaking. | `Berries` |
| Bush Walk Doesn't Hurt With Armor | ... with leggings and boots. | `Berries` |
| Cactus Brush Doesn't Hurt With Chest | Touching a cactus side doesn't hurt with a chestplate. | |
| Cactus Walk Doesn't Hurt With Boots | Standing on a cactus doesn't hurt with boots. | |
| Cracking Spawn Eggs | Spawn eggs crack with particles and sound. | |
| Ghast Panic | Ghasts outside the Nether play the unused scream. | |
| Nether Cauldron | Water poured into a cauldron in the Nether evaporates. | `Nether` |
| No Sneak Bypass | Blocks that ignore sneaking players (magma, etc.) affect them. | |
| Reverse Note Block Tuning | Sneak-tuning lowers the pitch. | |
| Shulker Bullets Despawn On Death | Bullets vanish when their shulker dies. | |

### Minor Mechanics

| Feature | Description | ISO |
|---|---|---|
| Cactus Punching Hurts | Breaking cactus barehanded hurts. | |
| Exact Note Block Tuning | Right-click with N sticks sets pitch N-1. | |
| Collision Based Landing Pos | More accurate "block below" (e.g. slime block edges). | Already vanilla? |
| Spiders Can't Climb While Wet | Wet spiders can't climb. | `BetterClimbable` |
| Spiders Can't Climb Glazed Terracotta | Spiders can't climb glazed terracotta. | `BetterClimbable` |
| Furnace Minecart Accepts Any Fuel | Any furnace fuel works. | `Minecarts` |
| Gradual Block Breaking | Snow layers and double slabs break one layer at a time. | |
| Invisibility Splash On Inanimates | Invisibility splash makes minecarts/arrows/etc. invisible until wet. | |
| Note Block Notes | Shows the note name and octave when tuning/playing. | |
| Note Blocks Play On Landing | Landing on a note block plays it, louder from higher. | |
| Spreadable Moss | Bone meal on stone near moss spreads moss. | `BoneMeal` isn't this already a thing? |
| Tridents Activate Levers | Thrown tridents toggle levers. | |
| Unsaddle Creatures | Shift+right-click empty hand removes a pig/strider saddle. | |

### Mechanics

| Feature | Description | ISO |
|---|---|---|
| Anvil Repair | Right-click an anvil with an iron block to repair one stage. | |
| Bottled Air | Filling a bottle underwater restores 1 air bubble. | `Breathing` |
| Broken Gear Drops Components | Broken gear drops part of its materials (configurable). | `Recycling` |
| Detecting Powered Rails | Comparators/repeaters detect carts on powered rails. | `Minecarts` |
| Directional Detector Rails | Magenta glazed terracotta below makes detector rails directional. | `Minecarts` |
| Directional Powered Rails | Magenta glazed terracotta below pushes carts one way, even from a stop. | `Minecarts` |
| Enhanced Moistness | Entities stay "wet" 5s after leaving water; water splash potions wet; lava dries. | |
| Swap Conflicting Enchants | Conflicting enchants are stored inactive and swappable on the item. | |
| Weaponized Pearls | Pearls teleport the entity they hit and pull nearby ones. | |
| Pursurvers | Observer + purpur detects left-clicks on the watched block. | |
| Slow Fall Splash On Inanimates | Slow Falling splash makes inanimates ignore gravity until wet. | |
| Toggleable Furnace Carts | Unpowered powered rails stop furnace carts and save fuel. | `Minecarts` |
| Wool Protected Sheep | Sheep wool reduces some damage. | |

### Balance

| Feature | Description | ISO |
|---|---|---|
| Anvil No Level Limit | No "Too Expensive". | experiencetweaks anvil |
| Anvil Rename Always Costs One | Renaming costs 1 level. | experiencetweaks anvil |
| Anvils Take Damage Only When Falling | Anvils don't degrade from use. | |
| Anvil Fully Repairs | Any anvil repair restores full durability. | experiencetweaks anvil |
| Anvil No Xp Cost | Anvils are free. | experiencetweaks anvil |
| Bedrock-Like Impaling | Impaling hits anything wet. | |
| Drop More Experience On Death | Players drop 80% of their XP. | `DeathInventoryPenalty` |
| Environmentally Friendly Creepers | Creeper explosions don't break blocks. | |
| Block Lit Mob Spawning | Pre-1.18 spawning: block light < 8. | `Spawning`, `Light` |
| Brittle Shields | Explosions always break shields. | `Shields` |
| Faulty Shields | Shields halve non-projectile damage instead of blocking it. | `Shields` |
| Disable Elytra | Elytra unusable. | `Elytra` |
| Disable Elytra Boost | No firework boosting. | `Elytra` |
| Disable Mending | Mending does nothing. | |
| Disable Mending Trade | New villagers don't sell Mending. | `MerchantTrades` |
| Disable Storing Thrown Ender Pearls | Pearls forget their owner when unloaded (no stasis chambers). | |
| Ender Dragon Always Spawns Dragon Egg | Egg on every kill. | |
| Full Ender Dragon XP | First-kill XP on every kill. | |
| Food Always Edible | Eat even when full. | `HungerAndHealthRegen` |
| Hunger is Easy / Normal / Hard / Peaceful | Hunger behaves as the chosen difficulty. | `Exhaustion` |
| Infinity & Mending | Compatible enchantments. | |
| Interrupting Damage | Taking more than a heart interrupts the current action (eating, drawing, ...). | |
| Lava Causes Fall Damage | Lava halves fall damage instead of removing it. | `Fluids` |
| ChunkLoading Furnace Minecart | Fueled furnace carts load chunks. | `Minecarts` |
| Mobs Drop Less Metal | Ingot mob drops become nuggets. | |
| No Filled Inventories In Shulkers | Only items without inventories go in shulkers; empty shulkers can be nested. | `ShulkerBoxes` |
| Pickup Skeleton Arrows | Skeleton arrows can be picked up. | `StuckArrows` |
| Player Free Spawners | Spawners work without a nearby player. | `Spawners` |
| Spawners Always Tick | Spawner timers run with no player nearby. | `Spawners` |
| Static Dragon Egg | Dragon egg doesn't teleport. | |
| Velocity Based Fall Damage Reset | Fluids reduce fall distance gradually instead of resetting it. | `Fluids` |
| Hyperspeed Furnace Minecart | Very fast furnace carts, burning fuel faster. | `Minecarts` |
| Soul Speed Doesn't Damage Boots | No boot damage from Soul Speed. | |
| Tridents Accept Power | Power on tridents (exclusive with Sharpness/Impaling). | |
| Tridents Accept Sharpness | Sharpness on tridents (exclusive with Power/Impaling). | |

### Weird Tweaks

| Feature | Description | ISO |
|---|---|---|
| Blaze Powder Grows Nether Wart | Blaze powder works as bone meal on nether wart. | `BoneMeal` |
| Chaining Creepers | Creepers hit by explosions explode. | |
| Drop Experience With keepInventory | With keepInventory, XP is dropped losslessly. | `DeathInventoryPenalty` |
| Endermen Don't Grief | Endermen don't pick up/place blocks. | |
| Creepers Explode When On Fire | Burning creepers light their fuse. | |
| Curable Piglins | Piglins/hoglins: golden apple makes them immune to zombification, or cures them if they have Weakness. | |
| Disable Lightning Fire | Lightning doesn't start fires. | `Thunderstorms` |
| Disable Night Skip | Beds don't skip the night. | `Tiredness` |
| Encroaching Emeralds | Emerald ore in every biome with ores. | `MaterialsAndOres` |
| Entities Sink In Falling Fluids | Entities sink fast in downward-flowing fluids. | `Fluids` |
| Flimsy Tripwire | Tripwire breaks after triggering. | |
| No Dolphin Theft | Dolphins don't pick up items. | |
| Photoallergic Creepers | Creepers burn in sunlight. | |
| Photoresistant Mobs | Mobs don't burn in sunlight. | |
| Source Dependent Invulnerability Frames | I-frames are per damage source. | `AttackSpeedBasedInvincibility` |
| Thrown Buckets Empty Lava Cauldrons | Thrown buckets pick lava up from cauldrons. | |
| Underwater Explosions | Explosions break blocks underwater. | |
| Villager Trades Reset | Villagers reroll trades instead of restocking, one per level. | `MerchantTrades` |
| Villagers Follow Emerald Blocks | Villagers follow players holding emerald blocks. | `Villagers` |
| Instant Pickup | Block/entity drops go straight into the inventory. | |
| Item Safe Cactus | Cactus doesn't destroy items. | |
| Leaves Grow Grass | Grass can be placed on leaves; bone meal on leaves grows grass. | |
| Déjà Void | Falling in the void teleports you back to your last ground position with 6 hearts of damage. | |

### What's Old Is New Again

| Feature | Description | ISO |
|---|---|---|
| Dropped Items Don't Stack | Dropped items don't merge. | |
| Full Enchanting Cost | Enchanting consumes all the required levels. | |
| Instant Bow | Bows fire instantly. | `Bows` |
| Instant Eat | Eating is instant. | `FoodDrinks` |
| No Sprint | Sprinting disabled. | `Sprinting` |
| No Swim | Swimming disabled. | `Swimming` |
| Old Sheep Shear | Punching sheep drops wool. | |
| Old Armor | All armor has the same protection. | `ArmorRework` |
| Old Armor Scale | Armor value drops with durability. | `ArmorRework` |

### Unsafe

| Feature | Description | ISO |
|---|---|---|
| Disable Breaking Check | Server skips the "broke too fast" check. | |
| Disable Moved Too Quickly | Server skips the "moved too quickly" check. | |

### Pedantry

| Feature | Description | ISO |
|---|---|---|
| Creepers Can't Climb | Creepers can't use ladders/vines. | `BetterClimbable` |
| Entities Can't Climb | No entity can climb. | `BetterClimbable` |
