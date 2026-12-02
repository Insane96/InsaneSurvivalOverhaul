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

## Common (24)

| Feature | Category | Description | ISO |
|---|---|---|---|
| Adventure Tags In Survival | Fixes | `CanDestroy`/`CanPlaceOn` are honored in survival too. Client optional (smoother prediction). | |
| CanHit | Utility | New `CanHit` item tag restricting which entities melee/bows/crossbows/tridents (and arrows/fireworks) can hit; client shows it in the tooltip. | |
| Hide Armor | Utility | `/hidearmor` and `/showarmor`. Hiding from others works with vanilla clients, hiding from yourself needs the client. | |
| Despawning Items Blink | Utility | Items about to despawn blink; despawn timer synced from the server. | |
| Disable Bees | Utility | No bee nest generation, all bee sounds muted. | |
| Disable Villagers | Utility | No villages and no zombie villagers. | Villager reintegration plan |
| Alt Absorption Sound | Tweaks | Damage fully absorbed by Absorption plays a different sound. | `RegeneratingAbsorption` |
| Less Restrictive Note Blocks | Tweaks | Note blocks play if any adjacent face is non-solid, not only with air above. | |
| Play Note Blocks In Creative | Tweaks | Sneak-punch plays note blocks in Creative instead of breaking them. | |
| Channeling Two | Minor Mechanics | Channeling II, works while raining too (not only thunderstorms). | `Thunderstorms` |
| Crawling | Minor Mechanics | Keybind to enter the crawling stance explicitly. | |
| Feather Falling V | Minor Mechanics | Feather Falling V, fully negates fall damage (optionally damaging boots). | |
| Obsidian Tears | Mechanics | Bottle crying obsidian tears; drinking/dispensing them sets your spawn there, in any dimension, no recharge, but you respawn weakened. | `respawn` module |
| Grindstone Disenchanting | Mechanics | A book in the grindstone's bottom slot receives the removed enchantments. | |
| Colorful Redstone | Mechanics | Redstone dust on different wool colors doesn't connect. (Side not stated.) | |
| Disable Prior Work Penalty | Balance | No anvil prior work penalty. | experiencetweaks anvil |
| Infinity Crossbows | Balance | Infinity on crossbows (plain arrows only). | `Bows` |
| Infinity Crossbows Modded | Balance | Same, also on modded crossbows. | `Bows` |
| Tools in Bundles | Balance | Bundles can hold up to 8 non-stackable items if nothing else is inside. | `Pouch` |
| Faster Obsidian | Balance | Obsidian and related blocks break 3× faster. | `BlockHardness` |
| Dimensional Tools | Weird Tweaks | Mining Nether blocks deals 50× durability damage to non-gold/netherite tools and 1/50 to gold; nether-wood and blackstone tools get the bonus too. Configurable. | |
| Disable Equip Sound | Weird Tweaks | Removes the hand item-change "equip" sound. | `Sound` |
| Endermen Don't Squeal | Weird Tweaks | Angry endermen use normal ambient sounds. | |
| No Experience | What's Old Is New Again | Removes XP entirely; anvils are free, enchanting only costs lapis. | |

---

## Client (62)

### Fixes

| Feature | Description | ISO |
|---|---|---|
| Better Pause Freezing | Animated textures stop while paused. | |
| Boundless Levels | Roman numerals for potion/enchant levels of any size. | |
| Colored Crack Particles | Item crack particles honor item tint (e.g. dyed leather). | |
| Bubble Column Pop | Bubble columns pop with particle and sound at the top. | |
| Fix End Portal Render | End portal renders from every side. | |
| Fix Nether Portal Nausea | Portal overlay still rendered while having Nausea. | `Nausea` |
| Ghast Charging | Restores the ghast "charging" face before shooting. | |
| Inanimates Can Be Invisible | Non-living entities honor the invisible flag. | |
| Multiline Sign Paste | Paste multiple lines into a sign; Shift+copy copies all lines. | |
| No Night Vision Flashing | Night Vision fades out instead of flashing. | `Light` |
| Omniscent Player | Inventory player model follows the cursor outside the window too. | |
| Open Inventories in Nether Portals | Inventories can be opened while standing in a portal. | |
| Uncap Menu FPS | Menus use the normal FPS cap instead of 60. | |
| Use Player List Name In Tag | Name tags use the player list name (nickname mods). | |

### Utility

| Feature | Description | ISO |
|---|---|---|
| Books Show Enchants | Enchanted books show the first letter of their enchants on the icon. | |
| Tools Show Important Enchant | Tools with Silk Touch/Fortune/Riptide show the letter on the icon. | |
| Chat Markdown | Bold, italic, underline, strikethrough in chat. | |
| Linkify Urls | Clickable chat links. | |
| Enter Selects Highlighted Suggestion | Enter accepts the highlighted command suggestion. | |
| RMB Clears Text Fields | Right-click clears text fields. | |
| Item Frames Don't Display Name Tags | Item frames don't show the contained item name. | |
| No Guardian Jumpscare | No elder guardian overlay when getting Mining Fatigue. | |
| Show Bee Count on Items | Bee hive items show the bee count on the icon. | |
| Show Bee Count in Tooltip | Bee hive tooltip shows the bee count. | |
| Show Map ID | Filled maps show their ID. | |
| Mob IDs | In Creative with F3, entities show their ID as name tag. | |
| Toggle Sprint | Extra keybind with the opposite hold/toggle mode of sprint. | `Sprinting` |
| Toggle Stance | Keybind cycling standing/sneaking (/crawling). | |

### Tweaks

| Feature | Description | ISO |
|---|---|---|
| Fullres Banner Shields | Shields use full-res banner patterns. | |
| Legible Signs | Better sign text colors. | |
| Less Annoying Fire | On-fire overlay half as tall, hidden with Fire Resistance. | |
| Long Level Up Sound At 30 | Old long level-up sound at level 30. | |
| Normal Fog With Night Vision | Night Vision doesn't brighten the fog. | `Fog`, `Light` |
| Rainbow Experience | XP orbs in random colors. | |
| Recipe Book Auto Craft | Recipe book crafts directly instead of filling the grid. | |
| See Held Items While Riding | Held items visible while riding. | |
| Silent Minecarts | Minecarts make no sound. | |

### Weird Tweaks

| Feature | Description | ISO |
|---|---|---|
| Disable Nether Fog | Removes the thick Nether fog. | `Fog`, `Nether` |
| Foliage Creepers | Creepers take the biome foliage color. | |
| Use Items While Riding | Use items and attack while riding boats etc. | `Boats` |

### What's Old Is New Again

| Feature | Description | ISO |
|---|---|---|
| Blinking Drops | Drops blink white (Survival Test). | |
| Block Logo | Beta 1.2 animated falling-block title logo. | |
| Classic Block Drops | Block drops use an 8×8 texture portion. | |
| End Portal Parallax | Old end portal texture. | |
| Billboard Drops / Billboard Drops 2D | Flat billboarded item drops. | |
| Dirt Screen | Dirt title screen background. | |
| Flat Items | Indev flat first-person item models. | |
| Janky Arm | Survival Test arm rotation. | |
| No Hand Sway | No first-person hand lag. | |
| No Player Death Animation | Players stay upright when killed. | |
| No Stance Transition | No smooth crouch/crawl camera transition. | |
| Old Lava / Old Lava Scaling | Procedural 1.4 lava texture. | |
| Old Tooltip | Beta-style tooltip. | |
| Oof | Old "Oof" hurt sound for players only. | |
| Void Fog / Void Fog Particles | Pre-1.8 void fog and its particles. | `Fog` |
| More Explosion Particles | Extra smoke/poof particles on explosions. | |
| Old Background Shade | Blue gradient behind menus. | |
| Yellow Button Hover | Yellow text on hovered buttons. | |

### Experiments

| Feature | Description | ISO |
|---|---|---|
| No Set Window Pos | The game doesn't re-center the window. | |

---

## Server (161)

### Fixes

| Feature | Description | ISO |
|---|---|---|
| Stable Cacti | Cacti don't break when a block is placed next to them (still break when growing into one). | |
| Stable Cacti Break Vanilla Compat | Also no breaking when growing next to blocks (breaks cactus farms). | |
| Fix Charm Amethyst Dupe | Charm-specific dupe fix. *(Not relevant.)* | |
| Furnace Minecart Pushing | Right-clicking an out-of-fuel furnace cart with a non-fuel gives a little push. | `Minecarts` |
| Melee Mobs Keep Attacking | Mobs keep searching after reaching the player's last known position. | |
| Silverfish Step | Silverfish play their step sound. | |

### Utility

| Feature | Description | ISO |
|---|---|---|
| All Damage Is Fatal | Any damage kills. | |
| Ping Privacy | No server list ping data to IPs that didn't log in recently. | |
| Weapons Accept Silk | Silk Touch on weapons, incompatible with Looting. | |
| Extract Furnace Experience | Click the empty furnace output slot to get the stored XP. | |
| /i And More | `/i`, `/item`, `/more`, `/fenchant`. | |
| Item Despawn Control | Per-item/tag/enchant/curse/NBT despawn times and invulnerability (ini config). | `UnvanishableItems` |
| KillMessage | `KillMessage` NBT on entities/items for custom death messages. | |
| Legacy Command Syntax | Numeric `/gamemode`, `/toggledownfall`, etc. | |
| Lenient Command Suggestions | Modded IDs suggested without the namespace. | |
| /mods Command | `/mods` lists server mods. | |
| Taggable Players | `/fabrication tag` to give per-player features (fireproof, no hunger, ...). | |
| Yeet Recipes | Remove any recipe via ini. | |

### Tweaks

| Feature | Description | ISO |
|---|---|---|
| Arrows Work In Water | Less arrow drag underwater. | `Bows` |
| Bush Walk Doesn't Hurt | Berry bushes don't hurt. | `Berries` |
| Bush Walk Doesn't Hurt When Sneaking | ... when sneaking. | `Berries` |
| Bush Walk Doesn't Hurt With Armor | ... with leggings and boots. | `Berries` |
| Cactus Brush Doesn't Hurt With Chest | Touching a cactus side doesn't hurt with a chestplate. | |
| Cactus Walk Doesn't Hurt With Boots | Standing on a cactus doesn't hurt with boots. | |
| Campfires Cook Entities | Campfires cook mobs without setting them on fire. | `CoalFire` |
| Campfires Ignite Entities | Campfires set mobs on fire. | `CoalFire` |
| Campfires Place Unlit | Campfires are placed unlit, light with flint and steel. | `CoalFire` |
| Cracking Spawn Eggs | Spawn eggs crack with particles and sound. | |
| Ender Pearl Sound | Pearls play the enderman teleport sound on landing. | |
| Can Breathe Water | Players don't lose air underwater. | `Breathing` |
| Fireproof | Players take no fire damage. | |
| Invisible To Mobs | Mobs never target players. | |
| No Hunger | No hunger, food heals directly. | `HungerAndHealthRegen` |
| No Phantoms | No phantom spawning. | `Tiredness` |
| No Wandering Trader | No wandering trader spawning. | `MerchantTrades` |
| Permanent Conduit Power | Players always have Conduit Power. | `Conduit` |
| Permanent Dolphins Grace | Players always have Dolphin's Grace. | `Swimming` |
| Scares Creepers | Creepers flee from players. | |
| Feather Falling No Trample | No farmland trampling with Feather Falling. | `Crops` |
| No Trample | No farmland trampling at all. | `Crops` |
| Flammable Cobwebs | Cobwebs burn. | |
| Ghast Panic | Ghasts outside the Nether play the unused scream. | |
| Nether Cauldron | Water poured into a cauldron in the Nether evaporates. | `Nether` |
| No Dinnerlava | No 1-block hidden lava pockets in the Nether. | `Nether` |
| No Heavy Minecarts | Chest/hopper carts aren't slowed by their contents. | `Minecarts` |
| No Sneak Bypass | Blocks that ignore sneaking players (magma, etc.) affect them. | |
| Reverse Note Block Tuning | Sneak-tuning lowers the pitch. | |
| Shulker Bullets Despawn On Death | Bullets vanish when their shulker dies. | |
| Tridents In Void Return | Loyalty tridents return from the void. | |

### Minor Mechanics

| Feature | Description | ISO |
|---|---|---|
| Cactus Punching Hurts | Breaking cactus barehanded hurts. | |
| Exact Note Block Tuning | Right-click with N sticks sets pitch N-1. | |
| Collision Based Landing Pos | More accurate "block below" (e.g. slime block edges). | |
| Fire Resistance II | Fire Resistance only protects from fire; glowstone version needed for lava. | `PotionsAndEffects` |
| Launching Pistons | Pistons launch players like slime blocks. | |
| Observers See Entities (+ Living Only) | Observers with nothing in front detect moving entities. | |
| Spiders Can't Climb While Wet | Wet spiders can't climb. | `BetterClimbable` |
| Spiders Can't Climb Glazed Terracotta | Spiders can't climb glazed terracotta. | `BetterClimbable` |
| Feather Falling V Damages Boots | Absorbed fall damage damages the boots. | |
| Fire Aspect Is Flint And Steel | Right-click with a Fire Aspect tool acts as flint and steel. | |
| Fire Protection On Any Item | Fire Protection on any enchantable item, making it fire/lava proof. | `UnvanishableItems` |
| Protection On Any Item | Protection on any item: I cactus, II fire, III lava, IV explosions. | `UnvanishableItems` |
| Furnace Minecart Accepts Any Fuel | Any furnace fuel works. | `Minecarts` |
| Gradual Block Breaking | Snow layers and double slabs break one layer at a time. | |
| InfiBows | Infinity bows don't need an arrow. | `Bows` |
| Invisibility Splash On Inanimates | Invisibility splash makes minecarts/arrows/etc. invisible until wet. | |
| Mechanism Muffling | Wool next to dispensers/droppers/pistons silences them. | |
| Note Block Notes | Shows the note name and octave when tuning/playing. | |
| Note Blocks Play On Landing | Landing on a note block plays it, louder from higher. | |
| Spreadable Moss | Bone meal on stone near moss spreads moss. | `BoneMeal` |
| Tridents Activate Levers | Thrown tridents toggle levers. | |
| Unsaddle Creatures | Shift+right-click empty hand removes a pig/strider saddle. | |
| Water Fills On Break (+ Strict) | Breaking a block surrounded mostly by water fills it with water. | `Fluids` |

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
