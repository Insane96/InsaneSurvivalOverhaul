# 5.19.1.2
* Fixed Blindness and Darkness not reducing visibility in the Nether

# 5.19.1.1
* Fixed mobs equipped by Mobs Properties Randomness (e.g. with Enhanced AI's data pack) still spawning with Wooden tools instead of Flint ones
* Fixed Enhanced AI's miners sometimes spawning with a Stone Pickaxe instead of a Copper one

# 5.19.1.0
* Holding a Lodestone Compass now shows on which axes you are aligned with its Lodestone, from any distance
* Glowing Lodestones are now disabled by default
  * Old Glow Blocks still become Lodestones

# 5.19.0.0
* Simplified early game coal and fire
  * The Firestarter is now made with 2 Flint (no more Iron Ingot) and breaks after a single use
  * Removed lighting fires with a Flint in each hand, craft a Firestarter instead
  * Campfires and Soul Campfires now drop themselves when broken, instead of Charcoal or Soul Soil
* Added Flint tools, Dagger and Shield (with Shields+), with the same stats as Wooden ones
  * Wooden tools, Dagger and Shield can no longer be crafted, Flint ones replace them in chests and on mobs
  * Golden tools, Dagger and Shield are now forged from Flint ones instead of Wooden ones
  * Added the Flint Repair Kit, crafted from a single Flint
* Reworked the early game advancements
* A Balanced Diet no longer requires eating Golden Apples, Enchanted Golden Apples and Golden Carrots (Food Changes data pack)
* Fixed Copper equipment and Copper Nugget recipes not being unlocked in the recipe book
* Fixed Horse Armor not losing durability and not fitting in the Grindstone (e.g. to remove its Runes)
* Fixed broken Gliders from Reliable Gliders still gliding
* Fixed items breaking in the "wrong" hand (e.g. a Shield in the main hand, a Glider in the offhand) deleting the item in the other hand

# 5.18.10.0
* EMI can now fill the Anvil with the ingredients of anvil recipes ("+" button), and shows the craftable ones in the Craftables sidebar while the Anvil is open
* Copper equipment sockets are now set by Rune Enchanting, which now requires 1.6.13.0 or newer
* Fixed Copper equipment not getting Rune Enchanting's Copper sockets when another mod (e.g. Vanilla Backport) adds the vanilla Copper equipment
* Further lowered the material cost of villager trades
  * Iron and Gold costs are lower (e.g. Iron Chestplate 21 -> 18 Iron Nuggets, Anvil 9 -> 7 Iron Ingots)
  * Diamond costs are lower (e.g. Diamond Leggings 4 -> 3 Diamonds)

# 5.18.9.0
* Fixed Solanum Neorossii and Cyan Flower not being transparent in Flower Pots
* Fixed the name of Solanum Neorossii (was Solanum Nerossii)
* Teleporting with an Ender Pearl now deals 1 damage (was 5)
* Villagers now restock only if they slept in a bed the night before
* Cured villagers now recover after their first night's sleep in a bed, instead of after a day, and are no longer slowed. Removed the Convalescence effect
  * Trying to trade with a recovering villager now tells you it needs to sleep
* Zombie Villagers now spawn without a profession
* Villagers killed by Zombies now lose their profession, level and trades, so they can take a new job once cured
* Villagers need less experience to level up (-40%)
* Villager trades that can be used only once per restock now give twice the experience, the ones that can be used twice give 50% more
* Lowered the material cost of villager trades
  * Copper equipment and items now cost only the Emerald
  * Iron and Gold costs are less than half (e.g. Iron Chestplate 54 -> 21 Iron Nuggets, Anvil 23 -> 9 Iron Ingots)
  * Diamond costs are lower (e.g. Diamond Chestplate 6 -> 4 Diamonds)
  * Villagers can now gift copper equipment to the Hero of the Village

# 5.18.8.0
* Lowered Nether Block Hardness multiplier (1.5 -> 1.25)
* EMI info pages can now be all hidden from the client config
* Blocks can now be used while holding a broken item (e.g. opening chests), instead of using the item in the off hand
* The Firestarter now breaks when it runs out of durability, instead of staying broken at 1 durability

# 5.18.7.0
* Removed the Glow Block, Lodestones can now glow instead
  * Use Glow Berries on a Lodestone to make it glow: it's outlined through walls like glowing mobs, even from far away
  * It keeps glowing when broken, a Water Bottle washes the glow off
  * Looking at a glowing Lodestone still shows on which axes you're aligned with it
  * Glow Blocks already in the world, or placed from the item, become glowing Lodestones
* Early Game Shulker Boxes Data Pack
  * Shulker Boxes are now immune to fire and lava when dropped, like Netherite
* Fixed the half absorption icon of mounts being shown on the wrong side
* Fixed bone meal never growing the upper half of double block crops (e.g. Supplementaries' Flax)

# 5.18.6.0
* Slabs and stairs can now be crafted in the inventory, mods' ones included
  * 2 blocks side by side make 4 slabs
  * 3 blocks in a corner make 3 stairs (was 6 blocks for 4 stairs)
* Misc Tweaks Data Pack
  * Carpets and Moss Carpets are now crafted with 3 blocks in a row, giving 12 (was 2 blocks for 8)
  * 3 Snow Blocks now make 12 layers of Snow (was 6)

# 5.18.5.0
* Lodestone Compasses can now be cloned by crafting them with blank Compasses, like maps
* Repairing an item with Repair Kits now plays a sound
* Removed pressing Enter applying the highlighted command suggestion
* Chickens can no longer be bred, new ones only hatch from Eggs
  * Feeding them now makes them well fed, laying Eggs faster
* Chickens lay Eggs slower when there are more than 5 Chickens in a 16 blocks radius

# 5.18.4.1
* Fixed crash on world load caused by the Phantoms spawned by tiredness

# 5.18.4.0
* Armor Rework Data Pack
  * Decreased Golden Armor durability (Helmet / Chestplate / Leggings / Boots): 44 / 64 / 60 / 52 -> 33 / 48 / 45 / 39
* Tools and Weapons Rework Data Pack
  * Decreased Golden tools and weapons durability from 102 to 64 (Axe from 82 to 51)

# 5.18.3.0
* Renamed Max Tired advancement
* Reworked Phantoms spawned by tiredness
  * Each level of Tired above I gives 25% chance for Phantoms to spawn (always from Tired V)
  * Each level of Tired above I spawns 10% more Phantoms
  * Phantoms can now be bigger: 25% chance at Tired II (+5% per level above), rolled again after each size gained

# 5.18.2.0
* The Nether to Overworld block ratio is now 1:3 (was 1:2)
  * "Subspace Bubble" advancement now requires travelling 3 km instead of 7 km
* Daggers are now held by the handle again, as their textures got shorter

# 5.18.1.1
Requires InsaneLib 2.5.10.1
* Fixed disabling Tiredness not removing its advancement
* Fixed disabling Spawning not removing the Echo Lantern recipe
* Disabling Piercing Damage or Critical Rework now also removes the Armor Piercer and Critical enchantments and runes

# 5.18.1.0
* Misc Tweaks
  * Quartz Blocks recipe now outputs 2 blocks
  * Leather Horse Armor is now crafted with 6 Leather around 1 Wool
  * Iron, Golden and Diamond Horse Armors can now be crafted the same way, with 6 Iron Ingots / Gold Ingots / Diamonds around 1 Wool
  * Azaleas, Flowering Azaleas, Moss Blocks and Moss Carpets can no longer be composted
* Repair Kits
  * Added Repair Kits for Stone, Leather, String, Feather, Phantom Membrane, Turtle Scute, Armadillo Scute, Breeze Rod, Prismarine Shard, Prismarine Crystals and Blaze Powder
  * Repair Kits for Copper and non-metal materials (including Planks) are now crafted with Flint instead of an Amethyst Shard
  * The Stone Repair Kit can't be crafted when stone tools are disabled
  * Fixed Repair Kits made from tags showing odd names (e.g. "Ingots Iron Repair Kit" is now "Iron Ingot Repair Kit")
* Tiredness
  * When the tiredness kept after death is still high enough, you now respawn already Tired, instead of having to get hungry before being able to sleep again
  * Fixed "You start feeling tired" showing up after respawning
* Shortbows can now be repaired with String in an anvil (Experience Tweaks)
* Daggers have new, shorter textures

# 5.18.0.0
* Using a rail on another rail now places it at the end of the line, in the direction you're looking (up to 12 blocks away), like Scaffolding. Slopes are followed. Sneak to place rails as in vanilla

# 5.17.4.0
* Tools and Weapons Rework
  * Iron tools and weapons durability increased (588 -> 688, Axe 470 -> 550)
  * Shears durability increased (138 -> 178)

# 5.17.3.0
* Mobs.Equipment
  * Armor drop chance lowered to 30% (3% from spawners and trials)
  * Hand Items drop chance increased to 70% (7% from spawners and trials)

# 5.17.2.0
* Using Shears on a Chest, Furnace, Hopper or TNT Minecart now drops the block and leaves an empty Minecart on the rails
* Fixed a crash on startup with Railcraft Reborn. With it installed, Furnace Minecarts use Railcraft's fuel instead of ISO's

# 5.17.1.2
* Explorer maps sold by Cartographers and Wandering Traders keep their name when Supplementaries turns them into a Cartographer's Quill

# 5.17.1.1
* Rune Enchanting: Double Jump can no longer be used while climbing a ledge (like on ladders)
* Quark: Beacon Redirection now works with the Beacon too: Amethyst (or Corundum) Clusters turn its beam and Tinted Glass makes it more transparent

# 5.17.1.0
* Removing a layer of snow with a Shovel now consumes 1 durability
* Fixed the EMI info page of Shulker Shells saying that Part Breaker can still drop them: it drops Shulker Boxes
* Fixed Creepers not being credited in the death message when their explosion kills someone by throwing them against a wall

# 5.17.0.0-beta
Requires InsaneLib 2.5.6.0 or newer
WARNING, configs changed!
* **Config overhaul**
  * The changes grouped in generic features (Tweaks, Nerfs, Misc, Client Fixes, Potions and Effects, etc) are now separate features, each one can be enabled or disabled on its own
  * Added the Blocks and Effects modules, and moved some features from Misc to the module they belong to
  * Discrete Name Tags can now also be disabled from the config, not only with the game rule
  * **The moved features are reset to their default values, so if you changed them you must do it again.** The previous config files are kept as backups in the same folder, e.g. `server-1.toml.bak`
* Ore Generation Overhaul
  * Ores now form bigger veins with twice the ore in some biomes: iron in Taigas and Lush Caves, coal in Deserts, copper in Savannas, diamonds in Jungles, lapis in Plains and Meadows, redstone in Oceans
  * Buried (the ones that never generate exposed to air) and medium diamond veins no longer generate, making diamonds around 75% rarer overall, 50% in Jungles
  * Big Ore Veins are now disabled by default
  * Added advancements for collecting 64 of each ore, telling where it can be mostly found
* Added the Sextant (ported from IguanaTweaks Reborn), crafted with a Spyglass, an Iron Ingot and a Gold Nugget. Using it tells the biome you're in
  * If Item & Block Info Hud is installed, the biome is shown in the HUD just by carrying the Sextant
* Players and mobs now stay wet for 5 seconds (configurable in InsaneLib) after touching water, rain or being hit by a Splash or Lingering Water Bottle (inspired by Fabrication/Forgery mod)
  * If they catch fire while wet, the fire goes out and they dry
  * Wet mobs don't burn in daylight
  * Wet Spiders can't climb
* Minecarts
  * Furnace Minecarts now accept anything that burns in a Furnace as fuel, and can hold more of it. The better the fuel, the longer it lasts (from Fabrication/Forgery mod)
  * All minecarts (except Furnace Minecarts) now move at the same speed, whether they're empty, full or carrying someone
    * Minecarts with someone in them are faster on powered rails (Golden: 16 -> 20 blocks per second, Copper: 6.4 -> 8)
    * Empty, Chest, Hopper and TNT Minecarts travel much farther without powered rails
  * Fixed fast minecarts going back when climbing slopes, stopping at curves with blocks around them and sometimes derailing on curves. Golden Powered Rails can now be used on slopes
* Note Blocks (ideas from Fabrication/Forgery mod)
  * Note Blocks play as long as any of their sides is not covered by a full block, not only when the block above is air. The note comes out of the free side
  * Note Blocks now play, and trigger the Observers facing them, when something lands on them. The higher the fall, the louder the note
  * Sneaking and punching a Note Block in Creative now plays it instead of breaking it
  * Tuning a Note Block while sneaking (with empty hands) now goes to the previous note
  * Using Sticks on a Note Block tunes it to an exact note: 1 Stick is the lowest note, 25 the highest. Sticks are not consumed
  * Tuning or punching a Note Block shows its note and instrument above the hotbar
    * Notes are called C, D, E... or Do, Re, Mi... based on the language of the system (not the one of the game). Can be changed in the client config
* Cacti (ideas from Fabrication/Forgery mod)
  * Cacti no longer break when next to other blocks or lava
    * Farms that rely on cacti breaking when growing next to a block no longer work
  * Cacti no longer hurt when touching their sides with a chestplate or when standing on them with boots
  * Cacti no longer destroy items and experience
* Blocks (ideas from Fabrication/Forgery mod)
  * Sneaking no longer prevents the effects of walking on blocks
    * Magma Blocks hurt, Turtle Eggs can break, Slime Blocks slow down and Redstone Ores light up even when sneaking
    * Blocks in the `insanesurvivaloverhaul:no_sneak_bypass_blacklist` block tag are not affected
  * Breaking a double slab while sneaking only breaks the half you're looking at, in half the time
  * Using a Shovel on snow now removes one layer at a time, without consuming durability
  * Water and Powder Snow poured into cauldrons now evaporate in the Nether
* Items (ideas from Fabrication/Forgery mod)
  * Thrown Ender Pearls now break after 30 seconds or when the chunk they're in is unloaded, so they can no longer be stored to teleport later, e.g. in bubble columns
  * Thrown Tridents now toggle the Levers they hit
  * Arrows are slowed down much less by water
  * Splash Potions of Invisibility now also make Item Frames, Armor Stands, Minecarts, Boats and other objects invisible, until they get wet from water, rain or a Splash Water Bottle
  * Items about to despawn blink during their last 10 seconds, faster and faster as despawn approaches
* Mobs (ideas from Fabrication/Forgery mod)
  * Spiders can't climb Glazed Terracotta, a single row in a wall is enough to stop them
    * The `insanesurvivaloverhaul:spiders_cant_climb` block tag can be used to change the blocks
  * Shulker bullets stop following their target and fall when the Shulker that shot them dies
  * Shears can now be used on saddled Pigs and Striders to take the Saddle back
  * Ghasts outside the Nether now scream, with a sound unused in vanilla
  * Silverfish now play their step sound, unused in vanilla
* Ledge Climbing speed now scales with the player's speed: faster when sprinting, slower when sneaking or slowed down, but never slower than ladders
* Ledge Climbing now also works in mid-air: jump against a wall to grab its edge and climb it, up to 2 blocks high (fences and walls included)
  * Edges can't be grabbed when falling from high enough to take damage
* Reduced the duration of Ghostly on respawn (150 -> 120 seconds)
* Mobs that turn into another mob now keep the name tag and drop it on death, instead of losing it. Villagers turned into Zombie Villagers no longer drop it when they're killed
* Arrows stuck in mobs and name tags are now dropped with the mob's other drops, so other mods can change or collect them (e.g. Rune Enchanting's Telekinesis)
* Item & Block Info Hud now also finds items inside Pouches
* Mob Loot Changes Data Pack
  * Blazes now drop 1~2 Blaze Rods instead of 1
  * Boggeds now drop 1~2 Arrows and Bones instead of 0~2, like Skeletons and Strays
  * Looting now increases the chance to get Spider Eyes (Spiders and Cave Spiders) and Magma Cream by 15% per level, instead of the amount dropped
  * Reduced Wither Skeleton Skull drop chance (15% -> 10%, still +5% per level of Looting)
  * Snow Golems no longer drop reduced loot if not killed by a player
  * Zombies no longer drop Iron Ingots
* Crops Data Pack
  * Zombies no longer drop Iron Ingots in place of Carrots and Potatoes
* Food Changes Data Pack
  * Golden Carrots are no longer in the Food & Drinks creative tab if they're not edible. They're still in the Ingredients tab
* Added some visual changes (client side), each can be toggled. Ideas are re-implemented from Fabrication/Forgery mod:
  * Shields with a banner use the full resolution banner patterns
  * Dyed sign text uses the actual dye color instead of a darkened one, making it easier to read
  * The on-fire overlay is lower and is hidden while immune to fire (e.g. Fire Resistance)
  * Night Vision no longer brightens the fog
  * Creepers take the foliage color of the biome they're in
* Added some utilities (client side), each can be toggled. Ideas are re-implemented from Fabrication/Forgery mod:
  * Player chat messages support markdown: `**bold**` or `__bold__`, `*italic*` or `_italic_`, `~underline~` and `~~strikethrough~~`
  * Links in player chat messages can be clicked
  * Pressing Enter applies the highlighted command suggestion before sending the command
  * Right clicking a text field clears it
  * Bee Nests and Beehives show how many bees they contain in the tooltip
* Added some fixes (client side), each can be toggled. Ideas are re-implemented from Fabrication/Forgery mod:
  * Animated textures no longer animate while the game is paused
  * Enchantment and effect levels above X are shown as roman numerals instead of the raw translation key, and effects above level X show their level in the inventory
  * Item breaking particles are tinted like the item (e.g. dyed leather armor)
  * Upwards bubble columns pop with particles and sounds at the water surface
  * End Portals render their sides when exposed
  * The Nether Portal overlay is shown even with Nausea
  * Ghasts swell up while charging a fireball, like in Beta
  * Minecarts, boats and other non-living entities flagged as invisible are no longer rendered
  * Pasting multiple lines in a sign fills the following lines, and Ctrl+Shift+C copies all the sign lines
  * The player in the inventory keeps following the cursor outside the game window
  * Inventories can be opened while standing in a Nether Portal
  * Menus are no longer capped at 60 FPS
* Fixed Attack Speed Based Invincibility making the Ender Dragon stop hurting and pushing away players in contact with it after being hit by an arrow, until hurt by something else
* Fixed Iron Golems not dropping Iron Ingots when killed by a player with arrows, thrown tridents or other projectiles
* Fixed Bone Meal being wasted on plants that can't grow, like Cacti and Sugar Canes at max height or Cave Vines with berries
* Fixed the hand sometimes not swinging when using Bone Meal on Cacti, Sugar Canes, Dirt and Farmland
* Fixed Bundles' tooltip showing a max of 64 items even with increased stack sizes (now shows the max calculated from Stack Sizes feature)
* Fixed Rune Enchanting's Sweeping Edge Rune not being disabled by the Sweep Overhaul data pack: it could still be found, even if it can't be applied to any item
* Fixed the hearts gained with Crystal Hearts being lost when coming back from the End, or on death if losing max health on death is disabled
* Fixed the max health change being lost when leaving the game at the death screen

# 5.16.11.0
* Daggers now count as equipment of their material, like Swords
  * Golden Daggers now have 5 sockets and can have 2 curses, like other Golden equipment (Rune Enchanting integration)
  * Netherite Daggers are now immune to fire, lava and explosions as items, like other Netherite equipment
* Copper Tools and Weapons (Daggers included) now have 5 sockets instead of 4, like Copper Armor (Rune Enchanting integration)
  * Copper Armor sockets no longer require the Armor Rework Data Pack
* The durability lost on death no longer breaks items, they're left at 1 durability instead (broken, if unvanishable)
* Tiredness is now fully kept on death, instead of being lowered to Tired I
* Enchanted Shears can now be used to craft Saplings from Leaves
* Reduced Stuck Arrows dropped (50% -> 25%)
* Food Changes Data Pack
  * Golden Carrots found in loot now have an 80% chance to be replaced by 4-5 Gold Nuggets each
* Fixed Saplings and Mangrove Propagules growing at vanilla speed instead of slower
* Fixed Cave Vines growing slower underground, instead of above sea level or when exposed to the sky
* Fixed unvanishable items being destroyed when dying while using them (e.g. to Rune Enchanting's Curse of Blood Pact while shooting) if the durability lost on death broke them

# 5.16.10.0
* Tools and Weapons Rework Data Pack
  * Increased knockback dealt with Hoes (65% -> 70%) and Daggers (50% -> 65%)
* Armor Rework Data Pack
  * Copper Armor durability increased (Chestplate 80 -> 96)
  * Copper Armor now has 5 sockets instead of 4 (Rune Enchanting integration)
* Fixed the tools' Mining Speed tooltip sometimes appearing below the runes or other mods' tooltips instead of with the other attributes

# 5.16.9.1
* Fixed the "Getting an Upgrade" and "Small traces in stone" advancements unlocking on any inventory change instead of when getting a Hoe or an Iron Nugget
* Fixed Ledge Climbing going past the top of the ledge instead of landing smoothly on it

# 5.16.9.0
* Requires Rune Enchanting 1.6.0.0-beta or newer
* Added Ledge Climbing in the Movement module: players can now step up to 1.1 blocks, but ledges higher than 0.6 blocks are climbed, like a ladder, instead of being stepped up instantly
* Added the `Enchanted Items Restrictions` feature in the Items module: enchanted items, and items with runes, can no longer be used in crafting recipes (e.g. an enchanted bow to craft a Dispenser), smelted (e.g. an enchanted Golden Sword into nuggets) or used as fuel. Repairing is not affected
* Armor worn on the body by mobs (e.g. Horse Armor) now loses durability when they're hurt, like the player's armor. In vanilla only Wolf Armor did
* Horse Armor is now unvanishable, like Wolf Armor: it no longer breaks, sits at 1 durability and stays on the horse, but no longer gives armor until repaired
* Weighted Armor no longer slows down animals wearing Horse or Wolf Armor
* The regenerating absorption of the ridden mount is now shown above its health
* Armor Rework Data Pack
  * Copper Armor increased from 9 to 10 total armor (Chestplate 3 -> 3.5, Leggings 2.5 -> 3)
  * Chainmail Armor durability increased (Chestplate 96 -> 128)
  * Iron Armor increased from 11 to 12 total armor (Chestplate 4 -> 4.5, Boots 1.5 -> 2) and durability increased (Chestplate 176 -> 208). The full set now reduces sprint speed by 15% instead of 25%
  * Netherite Armor increased from 18 to 20 total armor (+0.5 per piece)
  * Horse Armor now has the stats of a full player armor set of the same material, with a movement speed penalty instead of the sprint speed one
    * Leather: 5 armor, 4 regenerating absorption
    * Golden: 9 armor
    * Iron: 12 armor, 2 regenerating absorption, -2% movement speed
    * Diamond: 16 armor, 0.2 knockback resistance, -6% movement speed
  * Horse Armor now has durability, the same as the Chestplate of the same material, and can be repaired with its material. It no longer stacks
  * Enduring and Curse of Fragility can now be applied to Horse Armor (Rune Enchanting integration)
* Animals no longer die of old age: once they become elders they stay elders forever (can be re-enabled)
* Elder animals are now less slow: -25% movement speed instead of -35%
* Elder Sheep now drop 30% more wool when sheared, instead of double
* Feeding a Poisonous Potato to an animal no longer stops its aging (can be re-enabled). Animals that already stopped aging start aging again
* Taming an Ocelot no longer turns it into a Cat (can be re-enabled)
* Livestock Data Pack
  * Donkeys, Mules and Camels now age, with a lifespan as long as Horses and Llamas
  * Elder animals are now more likely to fail breeding (+25%, previously +20%) and Elder Chickens take longer to lay eggs (+25% time, previously +20%)
  * Elder animals now drop 30% more loot, instead of double
* Phantoms spawned by tiredness now only attack tired players, more likely the ones with higher levels of Tired
* The Shortbow now has 4 sockets instead of 3 (Rune Enchanting integration)
* Reversible Stonecutting can now include non-full blocks (disabled by default)
* Honeycombs from sheared Beehives and Bee Nests now drop out of the front face instead of the clicked one, both when sheared by players and by dispensers. If the front face is obstructed, they drop out of the first free face
* EMI can now fill Fletching Table recipes from the inventory, and shows them among the craftables while the Fletching Table is open
* Fixed elder animals losing their slowness after reloading the world

# 5.16.8.0
* Parrots now follow the Animals module rules, like other pets: they die of old age, and with mods that make them breedable (e.g. Vibrant Parrots) they can't be bred manually, but fall in love on their own, more often when fed
* Livestock Data Pack
  * Parrots are tamed (and bred) only with Melon and Pumpkin Seeds, which are easy to renew
* Added EMI info pages for a few features
* Fixed tamed Parrots not getting passive regeneration like other pets (the `insanesurvivaloverhaul:parrots` tag contained Cats)
* Fixed the "Spark of Genius" advancement unlocking together with Charcoal instead of when holding 2 Flints
* Fixed several advancements (Charcoal, Copper Tools, Iron Nugget, weapon advancements, Upgrade Tools, Use Lodestone) missing from the advancements screen and not showing the toast and chat message when completed

# 5.16.7.0-beta
* Added the `Reversible Stonecutting` feature in the Mining module: full blocks of the same family can be cut into each other in the Stonecutter. E.g. Stone Bricks and Chiseled Stone Bricks can be cut back into Stone, and into each other
  * Families are built from every 1 to 1 stonecutting recipe between full blocks, including the ones from data packs and other mods. Slabs, stairs, walls and the like are not part of them
  * Cracked and smooth blocks are excluded, so smelting can't be skipped (`insanesurvivaloverhaul:stonecutter_reverse_blacklist` item tag and `Blacklisted keywords` config option). Blocks removed by `insanelib:recipe_removal` are excluded too
  * `Log only` config option: writes the families found to the log instead of adding the recipes
  * `/insanesurvivaloverhaul stonecutter_families dump` writes every family to `logs/insanesurvivaloverhaul/`
  * With other mods installed, check the families with the dump command or `Log only`: a single 1 to 1 stonecutting recipe from a mod can bridge two unrelated families (e.g. Cobblestone and Stone, letting players skip smelting). Add the offending blocks to the blacklist tag to split them
* Fixed Turtle and Armadillo Scute blocks z-fighting: each layer was rendered 4 times, rotated and overlapping. Now each layer is rendered once, rotated based on its height

# 5.16.6.0-beta
* Added back the `Explosive Barrel` feature in the Items module (ported from IguanaTweaksExpanded): the Explosive Barrel explodes instantly, without a fuse, when powered by redstone, set on fire, hit by a burning projectile or caught in another explosion
  * Same power as TNT and drops all the blocks it destroys
  * Crafted with 1 Barrel and 1 TNT
* Added the `Mining Charge` feature in the Mining module (ported from IguanaTweaksExpanded): the Mining Charge is placed on the face of a block and ignited like TNT. After a 2.5 seconds fuse it digs a 3x3 tunnel, 8 blocks long, into the block it's attached to
  * Only destroys blocks with an explosion resistance lower than 10, so Stone and Deepslate but not Obsidian
  * Drops all the blocks it destroys and deals 10 damage to entities in the tunnel
  * Works underwater, but fizzles out if the block it's attached to is no longer there (e.g. air or water)
  * 2 Mining Charges are crafted with 1 TNT, 1 Slime Ball and 3 Iron Nuggets
* Added the Skipping Hours resource pack: the "Sleeping through this night" message is now "Skipping x hours", showing the hours that will be skipped based on the highest Tired level of the sleeping players
  * The message is now shown in singleplayer too

# 5.16.5.0-beta
* Broken (unvanishable) items' runes are now inactive until the item is repaired, curses still apply (Rune Enchanting integration, `Unvanishable Items` feature)
  * Requires Rune Enchanting 1.5.4.0-beta or newer
* Honeycombs from sheared Beehives and Bee Nests now drop out of the clicked face instead of spawning inside the block and being pushed out in a random direction (`Honeycombs drop from face` config option in Tweaks)
  * If that face is obstructed by a full block, or when sheared by a dispenser, they drop out of the first free face (up, sides, down), so a hopper below collects them only when the other faces are obstructed

# 5.16.4.0-beta
* The `Turtles` feature (Mobs module) is now the `Scutes` feature in the Animals module (config options must be set again)
* Added the Potion of Resistance, brewed with an Armadillo Scute in an Awkward Potion (`Resistance potion` config option in Scutes)
  * Resistance I for 3:00, extendable to 6:00 with Redstone, or Resistance II for 1:30 with Glowstone (with the default 2x potion duration multiplier)
  * Sold by Clerics
* Wolf Armor is now unvanishable (`Unvanishable Items` feature): it no longer breaks, sits at 1 durability and stays on the wolf, but no longer absorbs damage nor gives armor until repaired
* The Turtle Helmet now gives +2 Oxygen Bonus instead of Water Breathing (`Helmet oxygen bonus` config option in Scutes, replaces `Helmet water breathing time`). Works like Respiration levels and stacks with it. Set to 0 to get back the vanilla Water Breathing
  * Water Breathing could be refreshed by surfacing for a moment, bypassing the slower air refill
* Armadillos now shed their scutes as a stackable block, like turtles (`Scute drops as block` config option in Scutes)
* Armadillos can no longer be brushed for scutes, by players or dispensers (`Disable armadillo brushing` config option in Scutes)
* Fixed turtles shedding a 2-layer scute block (dropping 2 scutes when broken), replacing water without waterlogging it, and losing the scute when the block couldn't be placed
* Turtles now have the breeding fail chance and consume Well Fed when breeding, like other animals (they lay eggs instead of spawning babies, so it was skipped)

# 5.16.3.0-beta
* Added the Cheaper Smithing Templates data pack (`Cheaper smithing templates` config option in Packs): duplicating Armor Trim and Netherite Upgrade Smithing Templates requires 1 Diamond instead of 7
* Eyes of Ender no longer break when thrown (`Unbreakable eyes of ender` config option in Tweaks)
* Added the `Warden` feature in the Mobs module: the Warden is easier to summon
  * Summoned at warning level 2 (was 4, `Summon warning level` config option)
  * Shrieks increase the warning level every 5 seconds (was 10, `Warning cooldown` config option)
  * The warning level decreases every 20 minutes (was 10, `Warning decrease interval` config option)
* Added the `Falling Blocks Damage` feature in the World module: all falling blocks (sand, gravel, concrete powder, etc.) hurt the entities they fall on, 1 damage per block fallen, up to 20 (`Damage per distance` and `Max damage` config options)
  * Damage can be changed per block or block tag in `falling_blocks_damage.json`
  * Anvils, Pointed Dripstone and Scaffolding are not changed (`insanesurvivaloverhaul:falling_block_damage_blacklist` block tag)
* Added the `Equine Attributes` feature in the Animals module: horses, donkeys, mules, llamas and undead horses no longer have random attributes or genetics, every animal of the same type has the same stats. Configurable in `equine_attributes.json` (health, movement speed, jump strength, step height), where values can also be random ranges
  * Horses: 20 health, 0.3375 speed (the max for vanilla horses), 0.7 jump strength
  * Donkeys and Mules: 20 health, 0.225 speed, 0.5 jump strength
  * Skeleton Horses: 20 health, 0.4 speed, 0.7 jump strength
  * Zombie Horses: 30 health, 0.3 speed, 0.5 jump strength
  * Llamas and Trader Llamas: 20 health, vanilla speed and jump strength. Llamas spawn with 3 strength (9 chest slots); bred llamas get the strongest parent's strength, with a 50% chance of +1, up to 5 (`strength` and `extra_strength_chance`)
  * Animals already in the world get the new stats when loaded
* Sculk Shriekers that can summon the Warden now have 24 hardness (was 3).
* Enhanced spawner sound volume
* Sounds that reused vanilla ones now have their own sound events and subtitles (e.g. Spawners no longer show "Fireball whooshes"). They still play the vanilla sounds, but can now be replaced with resource packs without affecting the vanilla ones
  * Spawner spawning, Empowered Spawner depleting, disabled and broken armor unequipping, attacks missed with Nausea, Crystal Heart, falling from mount, milking cooldown, turtles shedding scutes, Firestarter, Echo Pillar and Recall
* Added the missing subtitles for the Unfair One-Shot, Absorption hit, pickaxe and shovel attack sounds
* Fixed Spider Eyes and Golden Carrots not getting the item stack multiplier (stacked to 64 instead of 128)
* Fixed Rich Farmland not showing growth particles

# 5.16.2.0-beta
* Pouches are now enabled by default
  * Crafted with Cloth instead of Leather (Leather if Cloth is disabled)
  * Up to 3 can be carried without slowdown (was 2). The slowdown is now 1% with 1 extra Pouch, 4% with 2, 9% with 3, ... (was 3% per extra Pouch, squared)
* Early Shulker Boxes are now unlocked in the Nether instead of with Cloth
  * Crafted with 2 Pouches, 6 Crimson or Warped Planks and a Blaze Rod. The contents of the Pouches end up in the Shulker Box. If Pouches are disabled, 2 Chests are used instead
  * Renamed from Sack to Nether Pouch (resource pack, the `Rename shulker box to sack` config option is now `Rename shulker box to nether pouch`). Shulker Boxes now use the vanilla textures
  * The "Not a Shulker Box" advancement is now in the Nether tab, after obtaining a Blaze Rod, and requires crafting a Shulker Box
* Fixed Shulker Shells, Prismarine Shards and Prismarine Crystals not being removed from the creative tabs by the Early Shulker Boxes and Prismarine Rework data packs
* Players in creative mode now need to be Tired to sleep, like in survival

# 5.16.1.0-beta
* Villagers
  * Villagers restock once per day (was 2), so the demand also changes once per day (`restocks_per_day` config option)
  * Trades used before a new day starts now count towards the demand: vanilla counted them as unused when the villager restocked less than twice that day, so their price went down instead of up (`catch_up_demand_counts_uses` config option)
  * Demand no longer goes below 0 (was -max uses). Replaced the `clamp_negative_demand` config option with `negative_demand_limit`: the minimum demand as a multiple of the trade's max uses, -1 for no limit (vanilla)
  * The extra emerald ore in every overworld biome now generates between y -32 and 32, 2 veins per chunk (was 25 between y -16 and 480, so most of it ended up in the air outside mountains)
* Sponges now dry in the sun and get wet in the rain again
* Fixed some changes still being applied when their feature is disabled:
  * Bows: arrow damage multiplier and decimal damage
  * Fluids: water push force
  * Tweaks: damage to break vehicles and long-range arrow hit sound
  * Spawning: mobs spawning near the world spawn
  * Hunger and Health Regen: no regeneration in peaceful difficulty

# 5.16.0.0-beta
* Added the `Villagers` feature in the Mobs module: villagers can only be obtained by curing zombie villagers. Only works when the new `Villagers Overhaul` data pack is enabled
  * Villagers can no longer breed. Zombie villagers are cured with a Golden Carrot (`insanesurvivaloverhaul:zombie_villager_cure_items` item tag) instead of a Golden Apple
  * Villagers killed by zombies always become zombie villagers, whatever the difficulty; cured nitwits become unemployed villagers
  * Cured villagers get the new Convalescence effect for a day: they don't trade, work or restock, and are slowed
  * Prices never drop below the base price: no discounts from curing, trading or Hero of the Village, only hitting or killing villagers raises them. Expensive trades go back to the base price more slowly
  * Villagers keep their job and trades once they take a job
  * Villages are abandoned: all zombie villages, much rarer (spacing 80, separation 50), with a few fire-resistant zombie villagers and no golems, cats, animals, beds, bells, job sites or food. Chests are poor, most of the loot is in suspicious gravel and sand buried in the houses' floors
  * Pillager outposts no longer spawn pillagers: they have a one-time garrison with a captain. Woodland mansions generate again
  * Emeralds: emerald ore generates rarely in every overworld biome; pillagers killed by a player drop 0-1 emerald (more with Looting); fishing in open water can rarely catch one; advancements that give experience also give 1 emerald every 25 experience
  * New trades replace every vanilla and mod trade: villagers only sell, everything costs 1 emerald with fixed quantities and few uses per restock, items made of metals or diamonds also cost 75% of the material they recycle into, diamond equipment is at the last level, the only enchanted items are the librarian's books. See the `Villagers Overhaul` data pack for the full list
  * The Wandering Trader buys 2 items, then sells 6 plants and blocks from other biomes and 2 maps to surface structures
  * Local Flavours: every villager also buys 1 random complex food (`insanesurvivaloverhaul:complex_foods` item tag) for 1 emerald, as its first trade
  * Hero of the Village gifts scale with the effect level: villagers gift 1 random item they sell up to the hero's level (`gameplay/hero_of_the_village/<profession>_gift_level_<n>` loot tables)
  * EMI: added an info page on the zombie villager cure
* Potion Stack Size Data Pack
  * Lingering Potions now stack up to 4, like Splash Potions
* Removed the `Disable Long Noses` data pack: villages, pillager outposts and woodland mansions generate again, changed by the `Villagers Overhaul` data pack
* Zombie villagers are no longer replaced with normal zombies
* Added back the `Merchant trades` feature in the Mobs module: Villager and Wandering Trader trades can be added, removed and replaced via data packs, with the 26.1 format ([wiki](https://github.com/Insane96/InsaneSurvivalOverhaul/wiki/%5B1.21.1%5D-Villager-Trades))
  * Trade sets can remove the vanilla trades or every trade, mods' included, before adding theirs. The Wandering Trader has a new `buying` pool
  * Added the `set_random_item` and `set_random_potion` loot functions and the `random_item` field in trade costs, to sell or ask for a random item
* Added the `villager_trades dump` command, which writes every trade, mods' included, as data pack files in `logs/insanesurvivaloverhaul/`
* Spider eyes no longer have reduced stack size
* Death Inventory Penalty
  * Enabled by default
  * Added the `insanesurvivaloverhaul:death_keep_equipment` game rule (enabled by default): worn armor, the offhand and hotbar items with durability are kept on death, losing `death_durability_penalty`% durability, while everything else drops normally (works with grave mods, e.g. Gravestone). Items with Curse of Vanishing (enchantment or rune) are still destroyed
  * `death_durability_penalty` now defaults to 15%
  * No longer changes the vanilla `keepInventory` game rule: if it's manually enabled it takes precedence and the feature does nothing
  * **Existing worlds**: game rules and config values already saved keep their old values. To get the new defaults:
    * Set `"Enable Death inventory penalty" = true` in `config/insanesurvivaloverhaul/server.toml` (and in `<world>/serverconfig/insanesurvivaloverhaul/server.toml` if present), or delete the line to have it regenerated
    * Run `/gamerule insanesurvivaloverhaul:death_durability_penalty 15`
    * Run `/gamerule keepInventory false` if it was enabled by the previous version of the feature
* Mob Loot Changes Data Pack
  * Piglins now barter 1~2 Ender Pearls instead of 2~4
  * Fixed Looting being able to lower mob drops: it added -1~1 per level, so drops could be lost and on average nothing was gained. Now Looting gives +1 drop with a 33.3% chance per level (Ender Pearls 20% per level)
    * Blaze Rods, String, Spider Eyes, Gunpowder (Creepers), Phantom Membranes, Arrows and Bones (Skeletons, Strays, Wither Skeletons), Coal, Slime Balls
* Tools and Weapons Rework Data Pack
  * Decreased Golden tools and weapons damage, they no longer deal the same damage as Wooden ones. Golden now has about the DPS of Copper, lower than Iron, instead of more than Iron
    * Sword 2.3 -> 1.8, Axe 5.4 -> 4.4, Pickaxe 3.2 -> 2.6, Shovel 3.6 -> 2.95, Hoe 1.55 -> 1.2, Dagger 1.3 -> 0.925
* Main Bed
  * The player's arm now swings when setting the main bed

# 5.15.2.0
* Hardcore Torches Data Pack
  * Redstone Torches are no longer changed and use the vanilla recipe
* EMI
  * Added info pages for new blocks and items and for changes to vanilla ones (only shown when the related feature is enabled): Echo Lantern, Daggers, Shortbow, Beacon, Rich Farmland, Beds, Hoes, Wooden equipment, Copper Ore, Conduit, Fishing Rod, Sweet Berries, Cake, Sponges, Campfires, Spawners, Bone Meal, blocks that break when falling onto them and Totem of Undying
  * Repair Kit repairs are now shown as crafting recipes, with the Repair Kits needed to fully repair each item
* Auto breeding
  * The animal falling in love now picks as partner the closest animal it can actually mate with, instead of the closest one of the same type. Horses and Donkeys can now auto breed with each other (making Mules), and Horses, Donkeys and Llamas now need to be tamed (and at full health) to be picked as partner
  * Animals of any type are now counted for `autoBreedCrowdStart` and `autoBreedCrowdMax`, instead of only the ones of the same type, to also prevent crowds of mixed animals
* Recycling's `outputMultiplier` now also applies to items without durability (e.g. Hoppers, Minecarts, Rails), not only in recipe viewers
  * Recycling Data Pack
    * Added recycling for the Crafter (5 iron ingots, with the 75% rule)
    * Items without durability now give back 100% of the material used to craft them (rounded down) instead of 75%, `outputMultiplier` takes care of making recycling lossy
  * `outputMultiplier` reduced: 1 -> 0.75. Recycling now always gives back at most 75% of the material, also for damageable items
* Disable Stone Tools Data Pack
  * Shields+'s Stone Shield is now also removed from the creative inventory (its recipe was already disabled)

# 5.15.1.0
* Leash changes moved from `Tweaks` to the new `Leash` feature in the Mobs module (`leashMaxDistance` is now `maxDistance`)
  * Leashed mobs are now pulled towards the holder from 10 blocks instead of 6 (`elasticDistance`)
* Netherite rebalanced to be closer to Diamond but much more durable
  * Tools and Weapons Rework Data Pack
    * Netherite tools and weapons durability increased: 2437 -> 3650 (Axe 1950 -> 2920), ~1.9x Diamond
    * Netherite attack speed penalty reduced: 12.5% -> 5%. Netherite now has 2% to 9% more DPS than Diamond, instead of up to 6% less
  * Armor Rework Data Pack
    * Netherite Armor durability increased: 429 / 624 / 585 / 507 -> 635 / 924 / 866 / 751, ~1.75x Diamond
    * Netherite Armor points reduced: 4 / 7 / 6 / 3 -> 3.5 / 6 / 5.5 / 3 (20 -> 18 total). Netherite now takes 13% less damage than Diamond instead of 25%
    * Netherite Armor sprint slowdown reduced: 70% -> 60%
* Quartz Arrows reworked: they now deal more damage, but 40% of it is converted into Piercing Damage (`quartzArrowPiercingRatio`) instead of dealing low damage plus a bonus Piercing hit
  * Base damage increased: 0.5 -> 2.5 (Normal Arrows deal 2)
  * The conversion applies to the final damage, so Power and the bows damage multiplier now affect the Piercing part too
  * With a fully charged bow: ~1.05 + 3 piercing damage -> ~3.15 + 2.1 piercing damage
  * Recipe is now more expensive: 1 Arrow + 1 Quartz -> 1 Quartz Arrow (was 2 Arrows + 1 Quartz -> 2)
* Enchanted items (and runed items, if Rune Enchanting is installed) can no longer be recycled in the Blast Furnace (`allowEnchantedItems` in `Recycling`)
* Cloth drop reduced: Rotten Flesh is now converted to Cloth at 25% instead of 35%
  * Hardcore Torches Data Pack
    * Torches crafted with Cloth now give 4 instead of 3
* Wardens, Elder Guardians and bosses (`c:bosses` entity type tag) that kill a player no longer get the Player Killer bounty
* Elder animals now get the same bonuses as adults
  * Elder Sheep drop double wool when sheared
  * Livestock Data Pack
    * Elder animals drop double loot
* Livestock Data Pack
  * Meat drop chance from Cows, Sheep, Mooshrooms, Pigs, Hoglins, Chickens and Rabbits reduced: 50% -> 40% (with Looting: 70% -> 60%, +20% per level above the first)
* Main Bed info message is no longer displayed if you already have a main bed set
* Fixed babies and animals without livestock data being considered elders (e.g. applying elder modifiers from livestock data to babies)

# 5.15.0.0
* Ported the Beacon overhaul from 1.20.1 (new `Beacon` feature)
  * The vanilla recipe now gives a new Beacon (`better_beacon` data pack), with a single selectable effect and a level for it
  * 15 effects by default, controlled via `effects.json`, with the pyramid layers required by each effect level set via `layers_required` (e.g. Strength I and II require 3 layers, Strength III requires 4). Vigour is available if Stamina is installed
  * Added Block Reach and Entity Reach effects
  * Range is 16 blocks (`baseRange`) + a bonus based on the blocks of the pyramid (`blocks_ranges.json`), reduced by higher effect levels. Up to 181 blocks with a full Netherite pyramid
  * Affects players, villagers and tamed animals
  * If the pyramid gets smaller, the effect level is lowered and the effect is suspended if the pyramid is too short. The selection is kept and works again once the pyramid is rebuilt
  * No longer has payments, the Beacon just requires the pyramid
  * The pyramid is limited to 4 layers
* Food Changes Data Pack
  * Golden Carrots can no longer be fed to Horses, Donkeys and Mules, and no longer attract them
  * Horses, Donkeys and Mules are now attracted by Apples and Carrots
* Mob Loot Changes Data Pack
  * Fixed Pillager Captains not dropping Ominous Bottles
* Fixed Regenerating Absorption effect having no name and icon

# 5.14.5.0
* Auto breeding chance now decreases linearly when there are more than 10 animals of the same type within 16 blocks (itself included), down to stopping at 16. Previously it had full chance until suddenly stopping at 18
  * Added `autoBreedCrowdRange`, `autoBreedCrowdStart` and `autoBreedCrowdMax` config options
* Fixed Air Affinity (Rune Enchanting) making mining off ground faster than on ground (x1.67). The off ground mining penalty now uses InsaneLib's `insanelib:off_ground_mining_speed` attribute
* `offGroundSpeedDivider` can no longer be lower than 1
* Fixed Glow Blocks (and their alignment HUD) disappearing from some angles when behind walls, as they were culled along with their chunk section

# 5.14.4.0
* Requires InsaneLib 2.5.2.0
* Food formulas (`foodHungerFormula`, `foodSaturationFormula`, `foodEatSecondsFormula`) are now calculated from the food values after data packs (`item_components`) are applied, instead of the original ones. Previously data packs changing a food's nutrition overwrote the formulas' result, leaving saturation and eating time computed from the original values (e.g. Pumpkin Pie restored 7 hunger with the saturation and eating time of 10)
  * Data packs changing `minecraft:food` now set the base values the formulas are applied to (e.g. with the default formulas `"nutrition": 10` becomes 12)
  * `foodEatSecondsFormula` default changed to `MIN(MAX((1.6 * (nutrition + saturation)) * 0.125, MIN(eat_seconds, 0.8)), 5)`: foods with a base eating time lower than 0.8 seconds keep it, so Dried Kelp in the Food Changes data pack is still eaten in 0.4 seconds. Existing configs must be updated manually, otherwise Dried Kelp takes 0.8 seconds
* When an animal falls in love on its own (auto breeding), the closest animal of the same type within 8 blocks that can breed also falls in love. Previously two animals had to fall in love on their own within the same 30 seconds, making auto breeding really rare with few animals and really fast with many
* Livestock Data Pack
  * Fixed Looting lowering the meat drop chance instead of increasing it (e.g. Cow beef went from 30% to 10% with Looting I)
  * Cow, Mooshroom, Sheep, Chicken and Rabbit meat drop chance increased to 50% (adults drop 1 on average), +20% per Looting level (previously 30%, Rabbits 60%)
    * Rabbits also have a second meat roll at 0% +20% per Looting level above the first
  * Pigs and Hoglins now have a 50% chance (+20% per Looting level) to drop 1-3 porkchops (2 on average for adults, double the other animals). Previously 0-2 (Hoglins 0-1), with Looting adding -1~1 per level, which could remove porkchops
  * Chicken feathers drop reduced from 1-3 to 1-2
  * Mooshrooms can now be stewed (or milked) every 60 minutes instead of 20
  * Well Fed nerfs
    * Chickens lay eggs every ~11 minutes on average instead of ~7.5
    * Milking (and stewing) cooldown is reduced by 25% instead of 10 minutes (Cows 15 minutes instead of 10, Mooshrooms 45 minutes)
  * Young animals now produce like Elders. The penalty is now a percentage instead of a flat value: +20% egg laying time (previously Elders +0.5 flat) and +50% milking cooldown (previously Elders +10 minutes, so Mooshrooms now take 90 minutes instead of 70)
  * Auto breeding chance every 30 seconds changed from 1.5% (+10% Well Fed, -2% Elders) to 0.4% (+0.2% Well Fed, -0.4% Elders), to compensate the partner now falling in love too. 2 animals take ~1 hour (~42 minutes Well Fed) on average to fall in love, 10 animals ~12.5 minutes (~8 minutes Well Fed)
  * Cod, Salmon and Pufferfish: 25% +10% per Looting level
  * Rabbit Foot: 10% +3% per Looting level
* Food Changes Data Pack
  * Foods now have their saturation lowered along with nutrition. Final values (nutrition / saturation / eating time):
    * Pumpkin Pie and Apple Pie: 7 / 5.04 / 1.92s (previously 7 / 6.72 / 2.56s)
    * Cookie: 1 / 0.28 / 0.8s
    * Spider Eye: 1 / 2.24 / 0.8s (previously 1 / 4.48)
    * Rotten Flesh: 2 / 0.56 / 0.8s
  * Fixed Honey Bottle nutrition not being lowered to 1 (the definition pointed to a non-existing item). Now 1 / 0.28 / 0.8s
* Fixed Shortbows not usable as furnace fuel (smelt 1 item, like Wooden Daggers)
* Fixed EMI showing Recycling recipes' output without Recycling's `outputMultiplier` applied. They now show the output of an undamaged item
* Fixed `preventBreeding` not working on animals using the Brain AI (Hoglins, Goats, Axolotls, Frogs, Camels, Sniffers, Armadillos), which could still be bred manually

# 5.14.3.1
* Camels, Sniffers and Armadillos can no longer be bred manually and follow the same breeding rules as other animals
* Fixed Netherite equipment not being immune to fire, lava, explosions, etc. when dropped: Tweaks' `world_immune` tag used an old tag, now it uses InsaneLib's `insanelib:equipment/netherite`

# 5.14.3.0
* Armor Rework Data Pack
  * Increased Diamond Armor durability (Helmet / Chestplate / Leggings / Boots): 209 / 304 / 285 / 247 -> 363 / 528 / 495 / 429
  * Increased Netherite Armor durability: 204 / 296 / 278 / 241 -> 429 / 624 / 585 / 507. Netherite now outlasts Diamond, same as tools
  * Decreased Golden Armor durability: 72 / 104 / 98 / 85 -> 44 / 64 / 60 / 52. Golden is now the least durable metal, same as tools
* Tools and Weapons Rework Data Pack
  * Increased Golden tools and weapons durability from 64 to 102 (Axe from 51 to 82)

# 5.14.2.3
* Shortbows can now have the same Runes as Bows and can be enchanted like them
* Fixed Ominous Trial Vaults never dropping the Divine Fragment (now 80% chance)

# 5.14.2.2
* Fixed Bows feature overriding damage from other mods (e.g. Rune Enchanting)

# 5.14.2.1
* Minecarts
  * Fixed RAM usage growing while exploring: chest minecarts (e.g. the ones generated in Mineshafts) kept their chunk and the ones around it loaded even when not moving
  * Minecarts with entities and chest minecarts now force load chunks only while moving, a minecart stopped in an unloaded chunk won't move until that chunk is loaded again

# 5.14.2.0
* Brought back the Potion of Recall
  * Brewed by adding a Wither Rose to a Potion of Regeneration II (Potion of Withering Regeneration), then an Echo Shard
  * After 15 seconds, sends the player and any pets affected by it back to the player's respawn point. Does nothing if the player has no valid respawn point
* Potions and Effects
  * Added `potionDurationMultiplierBlacklist` config option: effects in the list ignore `potionDurationMultiplier` (the Potion of Recall effect by default)

# 5.14.1.0
* Craftable Saplings
  * Leaves now check for the `c:tools/shear` item tag instead of just Shears, so modded shears work too
  * Saplings now require shears in the recipe. Shears are not consumed, they lose 1 durability instead
* No Food in Furnace Data Pack
  * Fixed Eggs still being smeltable into Over Easy Eggs in the Furnace
* Fletching
  * Disabled the vanilla Spectral Arrow crafting recipe, Spectral Arrows are now made only in the Fletching Table
  * Spectral Arrow Fletching Table recipe now takes 2 Arrows and 1 Glowstone Dust and makes 2 Spectral Arrows

# 5.14.0.0-beta
Requires InsaneLib 2.5.0.2-alpha or newer
* Ported Block Hardness (Mining module) from older versions
  * `hardnessMultiplier` config option to make all blocks harder (or easier) to break, e.g. 2.0 makes blocks take twice as long to break
  * `dimension_hardness.json` to override the multiplier per dimension (by default blocks in the Nether are 1.5x harder)
  * `depth_multipliers.json` to make blocks harder the deeper they are (empty by default)
  * Blocks in `insanesurvivaloverhaul:hardness_blacklist` and `insanesurvivaloverhaul:depth_multiplier_blacklist` block tags are not affected (Ender Chests and Obsidians by default)
* Added a server config (`config/insanesurvivaloverhaul/server.toml`), synced to clients and overridable per world in `<world>/serverconfig/insanesurvivaloverhaul/server.toml`
  * Most features have been moved to the server config (old values must be set again)
  * Data and resource pack toggles stay in `common.toml`, as packs are loaded before the server config. Features with both have been split in two, e.g. Crops (server) and Crops Common (common), and disabling one no longer disables the other
  * Client side options (Disabled Items and Unvanishable Items tooltips, Mining Misc mining speed tooltip) have been moved to `client.toml`
* The Client module has been removed, client features have been moved to their thematic modules (still in `client.toml`, old values must be set again)
  * Fog, Light and World Border are now in the World module
  * Sounds & Music and Misc are now in the Misc module
* Added the Animals module, Livestock (Farming module) has been split into its features (old config values must be set again)
  * Breeding: prevent manual breeding, auto breeding, slower breeding, breeding fail chance and twins
  * Well Fed: `duration`, `leftToFeedAgain` and `consumedOnBreed`
  * Aging: animals aging, scale, old age death and poisonous potato. Disabling the feature replaces the old `aging$enable` config option
  * Growth: slower growing of baby animals
  * Animal Products: egg laying, wool regrowth, milking cooldown and chicken from egg chance
  * The Livestock data pack toggle has been moved to Packs (Misc module)
  * Removed starvation death
* Tiredness, Regenerating Absorption and Livestock milk cooldown are now stored in NeoForge data attachments and synced automatically to clients (existing tiredness and regenerating absorption are migrated, milk cooldowns in progress are reset)
* Recycling Data Pack
  * Added recycling for iron items without durability, giving back 75% of the iron used to craft them (rounded down): Iron Bars, Chain, Lantern, Soul Lantern, Bucket, Iron Door, Iron Trapdoor, Cauldron, Hopper, Minecarts (all variants), Heavy Weighted Pressure Plate, Tripwire Hook, Compass, Smithing Table, Blast Furnace, Stonecutter, Pistons, Lodestone, Anvils and Rails
  * Added recycling for Light Weighted Pressure Plate, Clock, Golden Powered Rail, Enchanting Table, Lightning Rod, Copper Doors, Copper Trapdoors (all oxidation and waxed variants), Spyglass and Copper Powered Rail, with the same 75% rule
  * Horse Armors can now be recycled into 5 Ingots (5 Diamonds for Diamond Horse Armor) instead of 1 Nugget
  * Vanilla smelting and blasting recipes that turn iron, golden and chainmail equipment into 1 nugget are now disabled, use recycling in the Blast Furnace instead
  * Iron Door recycling has been moved here from Misc Tweaks Data Pack (now gives 13 Iron Nuggets instead of 1 Iron Ingot)
* Spawners
  * Spawner status is now synced only to players that have the spawner's chunk loaded
  * Fixed the client resetting the spawn delay to the minimum one each time the spawner was delayed, making empowered spawners particles not match the actual delay

# 5.13.2.0
* Thrown tridents item based damage has been moved to InsaneLib (now always enabled and also takes into account multiplied attack damage modifiers), the `thrownTridentItemBasedDamage` config option has been removed

# 5.13.1.0
* Armor Rework Data Pack
  * Golden Armor total armor increased from 5 to 9 (2 / 3 / 2.5 / 1.5)
  * Chainmail Armor total armor decreased from 15.5 to 13 (3 / 4.5 / 3.5 / 2)
* Mining Misc
  * The delay between breaking blocks is now based on the actual mining speed against the broken block (Efficiency, Haste, etc. included) instead of the tool tier, and works with any item, not just tools
  * Creative now has its own fixed delay between breaking blocks (configurable, 2 ticks by default, vanilla is 5)
  * Fixed faster slabs, stairs and walls ignoring other mining speed modifiers (e.g., off-ground and prone)
* Better Hardcore Death has been moved from Misc Tweaks to its own feature in the Death module (the old config option is gone, use the feature toggle)
  * Fixed it deleting whatever block was at the player's feet (doors, rails, containers, etc.); now only liquids at the player's feet and head are removed
  * Fixed respawn facing direction using the pitch instead of the yaw
* Death Inventory Penalty
  * Fixed items being duplicated (dropped and kept) when `death_lose_items_percentage` is 100, and not destroyed when `death_destroy_items` is true
  * Fixed total experience being miscalculated from level 17 onwards, dropping less experience than expected between levels 17 and 26 and more than the player had from level 28 onwards
* Pouch
  * Fixed items duplication when the pouch was moved (e.g. by a hopper or another player) while its menu was open
  * Right-clicking a full pouch with an item no longer consumes the click
  * Fixed Pouch slowdown still applying with the feature disabled (e.g. with items in `pouch_like_weight` tag)
* Fixed custom arrows (Fletching) shot with Multishot, Infinity or in creative being able to be picked up, multiplying arrows
* Fixed name tags possibly being duplicated when renaming a mob failed or was cancelled by another mod
* Fixed crash on respawn when the main bed has been destroyed
* Fixed respawning on the main bed swapping the original pitch and yaw
* Fixed main bed message appearing when setting the main bed in the same spot as before
* Fixed food values (Food & Drinks) and stack sizes (Stack Sizes) being multiplied again on each `/reload`
* Potions and Effects
  * Fixed potions duration being multiplied again each time the config is reloaded
  * Changing the potion duration multiplier no longer requires a restart
  * Fixed "Prevent fire with resistance" depending on the Misc Tweaks feature being enabled instead of Potions and Effects
* Block Definitions
  * Fixed original block values not being restored properly on `/reload` and when changing world/server, leaving blocks with modified (or other server's) values
  * Fixed tag based definitions restoring every block in the tag to the same values
  * Fixed definitions possibly being lost in single player when synced
  * Fixed sync failing for definitions with more than 127 block states
* Minecarts
  * Fixed chunks force loaded by minecarts staying loaded forever after a server restart or crash. Chunks already stuck in existing worlds can be released with `/forceload remove all`
  * Minecarts no longer interfere with chunks force loaded with `/forceload`
  * Improved performance of minecarts force loading chunks
* Tiredness
  * Fixed tired players being able to sleep with monsters nearby, too far from the bed or with the bed obstructed
  * Fixed Tired levels being gained halfway through the required tiredness (e.g. Tired II at 625 tiredness instead of 750 with default config)
  * Fixed Tired level never decreasing and "tired enough" message being spammed in chat when tiredness is reduced by Energy Boost
  * Fixed fake mob and footstep sounds having no cooldown at Tired VII and higher
  * "Set at effect" on death behaviour now sets tiredness to Tired I, as described
  * Fixed fake sounds also being processed for other players in multiplayer
  * Fixed tiredness showing 0 client side after logging in, respawning or changing dimension
* Livestock
  * Fixed age stage changes (size, elder slowness, starvation) being applied one aging cycle late
  * Fixed adult animals never fed dying right away with starvation death enabled
  * Fixed twins triggering breeding again (possibly chaining into triplets and more), consuming well fed time and giving breeding stats, advancements and experience twice
  * Fixed milk cooldown often being wrong client side
  * Fixed well fed config descriptions saying ticks instead of minutes
* Anvil Crafting
  * Fixed anvil recipes still working with the feature disabled
  * Fixed items crafted in the anvil not stacking with normal ones and giving experience again each time they were used in an anvil
  * Anvil recipes now work with more than the required amount of material in the right slot
* Repair Kits
  * Fixed any other item in the crafting grid being consumed when repairing
  * Fixed undamaged items in the grid possibly being picked as the item to repair
  * Repair kits not needed for the repair are no longer consumed
* Stuck Arrows
  * Fixed arrows drop chance being 100 times lower than configured (0.5% instead of 50%)
  * Any arrow type (custom, tipped, spectral) now counts, dropping back as a normal arrow
  * Arrows with Piercing are no longer counted, as they go through the mob and can still be picked up
* Fixed mobs equipment drop chance being reset each time their chunk was loaded, making items picked up by mobs (e.g. lost by players) no longer guaranteed to drop
* Spawning
  * Fixed zombie villagers replaced by normal zombies losing their equipment, including items picked up from players
  * Fixed zombies replacing zombie villagers possibly spawning as chicken jockeys
* Fixed Echo Lanterns not removed by a player (e.g. explosions, pistons) still preventing monsters from spawning, and Echo Lanterns not placed by an entity not working
* Zombie Siege
  * Fixed zombies difficulty and equipment being calculated at world origin instead of where they spawn
  * Siege zombies are now processed by other mods' spawn events
  * Sieges no longer try to start every tick in dimensions without a day/night cycle
* Armor Rework
  * Fixed the armor formula possibly dealing negative damage (e.g. with more than 40 armor)
  * Improved performance: the armor formula (and Weighted Armor slowdown formula) is no longer parsed again on each hit
* Fixed Attack Speed Based Invincibility also applying to projectiles, based on the weapon held by the shooter
* Fixed Totem of Undying Resistance (Misc Tweaks) possibly preventing the removal of Resistance from other entities, especially if another mod cancelled the totem use
* Player Killer Bounty
  * Fixed experience multiplier being applied multiple times when the mob killed multiple players in the same tick
  * Fixed the "vindicated" message not appearing when the mob killed just one player
* Hunger and Health Regen
  * Config changes are now applied right away instead of requiring players to log in again
  * Fixed config values being applied to players with the feature disabled
* Fixed "Drown speed" (Breathing) being ignored when "Increase drown damage the more drowning" is disabled
* Exhaustion
  * Fixed exhaustion when breaking blocks also being given when other mods (or the game) check the mining speed, e.g. in HUDs
  * Fixed a small memory leak on servers when players log out
* Bone Meal
  * Fixed bone mealing a stem to full growth never trying to grow its fruit
  * Fixed nerfed bone meal working on Nether Wart and other plants that can't be bone mealed in vanilla
* Low Fish
  * Fixed fishing spots being shared between dimensions (e.g. fishing in the Nether slowing down fishing at the same coordinates in the Overworld)
  * Fixed fishing slowdown still applying with the feature disabled
  * Fixed a fishing spot expiring while waiting for a fish keeping its old count instead of starting over
* Fixed thunderstorm intensity sometimes getting stuck at minimum intensity for a long time
* Backwards Slowdown
  * Fixed the slowdown staying if starting to fly or riding a vehicle while walking backwards
  * Improved performance: a packet is sent to the server only when starting or stopping walking backwards instead of every tick
* Fixed snowballs freezing entities that can't freeze (e.g. players wearing leather armor, strays)
* Fixed short bow use slowdown still applying with the Bows feature disabled
* Fixed Quartz Arrows shot by players dealing the mob piercing damage type
* Torch Arrows
  * Fixed torch arrows placing torches in protected areas (spawn protection, claims, adventure mode)
  * Torch arrows that place a torch no longer also trigger the block hit effects (sound, target blocks, bells, etc.)
* Fixed Hoes scythe ignoring protections (spawn protection, claims, adventure mode) and dropping items in creative
* Fixed Two Flint Fire Starter and Firestarter placing fire in protected areas and in adventure mode
* Fixed `percentage_slowness_per_level` being ignored in Weighted Armor enchantments weights json
* Spawners
  * Fixed the spawner reactivator working with the feature disabled
  * Fixed the spawner reactivator also being used normally and consumed client side when reactivating a spawner
* Ecologic Wood
  * Fixed sunlight-based mining speed bonus being desynced between client and server, making broken blocks reappear
  * Fixed mining speed bonus ignoring other mining speed modifiers
* Fixed regenerating absorption showing 0 client side after logging in, respawning or changing dimension
* Fixed Critical damage advanced tooltip debug info showing a base bonus 100% higher than the actual one
* Fixed malformed entries in Unfair One Shot effects and Stone Tools Gone config crashing the game; they're now skipped with a warning in the log

# 5.13.0.1
* Fixed regenReductionInCombatTime not working properly
* Fixed compatibility with latest InsaneLib

# 5.13.0.0
* Misc Tweaks Data Pack
  * Lava now smelts 256 items instead of 100
* New Fireworks feature (with integrated data pack)
  * Firework Rockets recipes now output 5 instead of 3 and Firework Stars 2 instead of 1
  * Firework Stars can now be added to already crafted Firework Rockets
  * Added `insanesurvivaloverhaul:crafting_special_firework_rocket` and `insanesurvivaloverhaul:crafting_special_firework_star` recipe types, like vanilla ones but with a `count` field to set the output count
  * Added `insanesurvivaloverhaul:firework_star_shape`, `insanesurvivaloverhaul:firework_star_trail` and `insanesurvivaloverhaul:firework_star_twinkle` item tags, listing the ingredients usable in Firework Stars (informative only, e.g. for EMI)
* Chickens can no longer auto breed
* Fixed Shulker Boxes losing auto pick-up when placed and broken
* Fixed zombies replacing zombie villagers getting their equipment after joining the world, bypassing mods that process mob equipment on spawn (e.g. Rune Enchanting not converting enchantments to runes)

# 5.12.6.0
* Name Tags
  * Mobs named with a Name Tag now show a death message in chat when they die (configurable)
  * Renamed `insanesurvivaloverhaul:shouldnt_drop_nametag` entity type tag to `insanesurvivaloverhaul:no_name_tag_drop`
* Fixed Chainmail armor not recyclable like other metal armors

# 5.12.5.0-beta
* Death screen changes have been moved out of the client module
  * It requires statistics from the server, so it's required server side too
  * Has been simplified and renamed to "Time since last death"
* Spawning
  * Changed 'No zombie villager' to 'Replace zombie villagers with normal zombies'

# 5.12.4.0-alpha
* Hud Infos have been moved to a standalone mod: Item & Block Info Hud
  * Tags have been moved from `insanesurvivaloverhaul:hud/*` to `itemblockinfohud:*`

# 5.12.3.0
* Shulker Boxes auto pick-up must now be enabled by pressing 'S' on the Shulker in the inventory

# 5.12.2.0
* Glow Block is now easier to look at: it counts as looked at when within 5° of the crosshair (configurable), instead of requiring the crosshair to be exactly on it
* New Shulker Boxes Feature
  * Picked up items now go directly in Shulker Boxes in the inventory that already contain that item
  * Early Shulker Boxes (Sacks) have been moved from Cloth
    * If Cloth is disabled, Sacks are crafted with Leather instead of Cloth
* Misc Tweaks data pack
  * Logs now smelt 4 items instead of 1.5
  * Moved "Less burn time for Kelp Block" from Nerfs to the data pack (Dried Kelp Blocks still smelt 16 items instead of 20)
* Increased daggers reach (2.25 -> 2.5)
* Removed Cloth's "Data Pack" config option, the data pack is now enabled with the feature
* Fixed daggers not usable as furnace fuel
* Fixed daggers not breaking some blocks faster like sword
* Fixed daggers not repairable with amethysts (Experience Tweaks)
* Fixed rain fog disappearing when inside a block (e.g. mud or when riding a minecart uphill)

# 5.12.1.0
* Added missing sockets (Rune enchanting) to Shortbows
* Added chains repair kits
* Increased Repair Kits' material ratio (each repair kit now repairs 20% more)
* Fixed ISO's arrows not affected by Enchantments/Runes
* Fixed Repair Kits still using vanilla repair method if experience tweaks is installed

# 5.12.0.0
* Added Scarce Copper
  * Makes copper ores drop 1\~2 copper instead of 2\~5 (about 58% less)
  * Copper blocks recipes have been adjusted accordingly
* Tweaks
  * Added Teleport Dragon Egg Only On Right Click
* Bone Meal
  * Crafting Bones now yields less Bone Meal. Bone Blocks are cheaper
  * Lowered chance to fail on crops and cave vines. Increased chance on sweet berry bushes. Heavily increased chance on Saplings.
  * Bone Meal can now fail on Cactus and Sugar Canes too
* Halved Tired penalties
* New Tiredness hidden advancement
* Regenerating absorption
  * Now shows up in Jade while looking at a mob
  * Simplified how in-combat regeneration works. Now entering combat will stop the regeneration

# 5.11.2.0-beta
* Renamed gamerule `insanesurvivaloverhaul:thunderstormIntensity` to `insanesurvivaloverhaul:thunderstorm_intensity` for consistency with all other gamerules (snake_case)
* Repair Kits can now be crafted from and repair with item tags (e.g. any planks, not just oak), not just a single item
  * Material amount and max repair can be defined via item components (defaulting to the config options)
  * Max repair bumped 80% -> 100%

# 5.11.1.0-beta
* Added Fletching and Repair Kits advancements

# 5.11.0.0-beta
* The Fletching Table is back!
  * Craft Quartz, Diamond, Explosive, Torch and Ice arrows from vanilla arrows and a catalyst
  * EMI support
* Repair Kits are back!
  * Crafted with 1 material and an amethyst shard, repair your items directly from the crafting grid.
* Main bed info message is now displayed only once ... unless you die
* Fixed daggers not accepting runes
* Fixed crash with Stamina mod

# 5.10.1.0
* Tiredness
  * Phantoms can now spawn even at Tired II, but much less often
  * Tired effect is now unbound (actually is at Tired X)
    * Tired above III will spawn more Phantoms
* Rounded sprint speed on armor
* Moved Copper items out of Minecraft namespace
  * This should fix incompatibilities with other mods that add Copper items
* Fixed Glow Block missing recipe and added an advancement

# 5.10.0.1-beta
* Minor fixes

# 5.10.0.0-beta
* Added Daggers
  * A new fast, low-damage weapon type, available in every material tier (including Copper)
* Added Stuck Arrows
  * Mobs hit with arrows will now have a chance to drop on death (only normal arrows)
  * I recommend adding a mod that shows stuck arrows on the mob
* Added Glow Block
  * A block crafted with amethyst, glow berries and a block of copper that can be seen through walls. Useful to align yourself with the world without coordinates.
* Tools and Weapons Rework
  * Added advancements giving infos on the weapon
  * Hoes are now slower but hit much harder per swing. Also durability has been decreased to match swords, pickaxes etc. Also increased knockback
  * Swords and Pickaxes now have similar DPS
  * Axes hit harder at higher tiers, keeping them ahead of Swords all the way to Netherite instead of falling behind
  * Pickaxes and Shovels now hit harder at higher tiers, so Netherite feels like a real upgrade over Wooden instead of a marginal one
  * Daggers are now balanced within the same DPS table as the other weapons: very fast, low single-hit damage, no critical hits, reduced knockback and shorter reach
  * Pickaxes now have shorter attack reach and slighty lower damage
  * Various minor balancements
  * Material attack speed bonuses/penalties are now percentage-based instead of a flat value, so they scale fairly regardless of a weapon's base speed
* Added an advancement for when an Empowered Spawner deactivates near a player
* Snow golems now drop the pumpkin on their head on death
* Split Sweep Overhaul to its own feature with many config options
* Repair merging in the crafting grid can now combine more than 2 items at once (up to 9, configurable via Tweaks)
* Fixed missing trees to craftable saplings

# 5.9.0.0
* Added Main Bed feature
  * You can crouch-right-click on a bed with an empty hand to set it as your main bed. If you lose the respawn point of another bed, your spawn point will be set to your main bed.  
    This is useful if you set your respawn point far away and then break the bed and when home you forget to set your respawn point there.
* Tiredness: added fake mobs step sounds
* Craftable Saplings
  * A new Data Pack that removes sapling drops from tree and makes them craftable from leaves
  * Removed Sapling Drop Fix data pack
* Death Max Health penalty now only works on extra hearts past 10, and reverted crafting recipe to 27 diamonds
* Renamed Max Health Death Penalty to Death Max Health Penalty
* Renamed Death Penalty to Death Inventory Penalty
* Moved some features to new Module: Respawn
* Possibly fixed game crashing when other mods try to add items to creative inventory which were removed with Creative Removal
* Fixed Golden Apple removal not in the food_changes data pack
* Moved Creative Removal to InsaneLib

# 5.8.0.1-beta
* Nerfed apple pie
* Fixed bone meal on dirt near grass not working with non light-blocking blocks above
* Bone meal on dirt now checks in the same range as grass spreading
* Fixed Max Health Death Penalty resetting on world join
* Fixed missing infos from runes
* Fixed Runes using wrong item tag
* Fixed regenerating absorption rendering on the wrong side

# 5.8.0.0-beta
* Tweaks
  * Added 'Ocelots to Cats'
  * Split into six standalone features, each individually toggleable/configurable: Sponges, Nausea, Breathing, Turtles, Collide With Walls and Painful World Border. Some have been moved to other modules
* Armor rework data pack
  * Increased Wolf Armor durability by 3x
* Added back Conduit feature: greatly increases the conduit's protection range and damage against nearby enemies, and can optionally remove Conduit Power's haste effect
* Moved the Item Tooltips feature to InsaneLib: the `has_tooltip` item tag is now `insanelib:has_tooltip` (was `insanesurvivaloverhaul:has_tooltip`), and it gained a companion `insanelib:has_hidden_tooltip` tag whose tooltip only shows while holding SHIFT
* Increased armor sprint slowdown in the Armor Rework data pack: Iron 15% -> 25%, Diamond 30% -> 45%, Netherite 50% -> 70%
* Added Critical enchantment (max level V) data pack: +10% critical chance and +5% critical damage per level, incompatible with other damage enchantments (Sharpness, Smite, Bane of Arthropods, Impaling, Density, Breach)
  * Includes Rune Enchanting's Rune version
* Added Armor Piercer enchantment (max level V) data pack: per level, grants bonus piercing damage scaled by the weapon's Attack Damage (0.2 every 5 points, configurable), so weaker/faster weapons like hoes get less bonus than swords or axes. Incompatible with other damage enchantments (Sharpness, Smite, Bane of Arthropods, Impaling, Density, Breach, Critical)
  * Includes Rune Enchanting's Rune version
* All tools, swords and the Trident now always show their Critical Chance/Damage and Piercing Damage in the tooltip (if different from the default value)
* Changed Crystal Heart's recipe to require 8 diamonds instead of 27
* Increased TnT output from 2 to 4
* Duplicated anvil recipes are now logged and skipped
* Fixed crash without Rune enchanting installed

# 5.7.4.0
* Nerfed hoes to the ground
  * They were way too powerful, DPS only was twice as powerful as the other tools.
* Increased Trident damage per hit to 6
* Reduced Pickaxe and Shovel attack range by 0.25
* Removed Trident's extra attack range bonus

# 5.7.3.0
* Potions' duration is now doubled
  * Configurable!
* Disable Long Noses data pack now also disables Woodland Mansions
* Fix rare possible crash on world join

# 5.7.2.0
* Increased tool and sword durability, with weaker materials gaining proportionally more (Golden excluded, remains fragile)
* Increased Trident durability to 912
* Fixed Respiration enchantment increasing air consumption instead of reducing it
* Ominous Trial Vaults now have a chance to drop a Divine Fragment (Heart of the Sea)
* Fixed Elder Guardian and Spawner Divine Fragment drops not working due to a mismatched loot modifier reference

# 5.7.1.0
* Removed 'Render on Right' in Regenerating Absorption
* Heart of the Sea is now renamed to Divine Fragment and retextured accordingly (resource pack, can be disabled)
* Mob loot changes data pack
  * Piglin Brutes now drop Netherite Scrap (65% + Looting) and a Divine Fragment (Heart of the Sea, 25% + Looting)
  * Endermen now always drop an Ender Pearl instead of a 50% chance
  * Bogged now also have a chance to drop Glowstone Dust and/or a Mushroom
* Spawners no longer drop the Crystal Heart, instead they always drop the Heart of the Sea (Divine Fragment)
* You can now reach 15 hearts with Crystal Hearts instead of 10
* Moved InCombat to InsaneLib
* Fixed Quark's chests not working to craft Shulker Box (Sack)

# 5.7.0.0-beta - The Matcha Flavored update
Thanks [Klei_Wright](https://www.youtube.com/watch?v=zyRH8W58fRI) for leaving the Matcha Flavored data pack with CC license. This update implements many ideas from the data pack, adapted to ISO.

* New feature 'Max Health Death Penalty'
  * Players now lose 1 max heart on death, down to min 3 hearts.
  * With a Heart of the Sea and 3 Diamond Blocks, craft a Crystal Heart (or find them by breaking spawners), to gain back lost health.
* Death Penalty
  * Players no longer lose part of the inventory, xp or durability. This feature is now disabled by default.
* Echo Pillar
  * Now disabled by default
* New Early Shulker Boxes data pack
  * Shulker Box recipe now uses Cloth instead of Shulker Shells
  * Shulkers now drop Shulker Boxes instead of Shulker Shells, 50% less often
  * Shulker Boxes are now renamed to Sack and retextured accordingly (resource pack, can be disabled)
  * Added an advancement after Cloth, awarded for getting a Sack
  * Removed Shulker Shell from the creative inventory
* Pouch
  * Now disabled by default
* Misc Tweaks data pack
  * Added Wool to String and Moss Carpet to Moss Block recipes
  * Moss Block to Carpet recipe now outputs 8 instead of 3
  * Banner recipes now output 3 instead of 1
  * Carpet recipes now output 8 instead of 3
  * Bricks recipe now outputs 2 instead of 1
  * TNT recipe now outputs 2 instead of 1 and also accepts Paper as an alternative to Sand/Red Sand
  * Target recipe now outputs 2 instead of 1
* New Prismarine Rework data pack
  * Prismarine is now made with Copper and Calcite, Dark Prismarine is easier to craft, and Sea Lantern out of Prismarine and Glowstone Dust
  * Guardians no longer drop Prismarine Shards/Crystals, they now drop Wet Sponge (if killed by a player) and (Cooked) Cod instead
  * Elder Guardians no longer drop Prismarine Shards/Crystals, they now roll the fishing loot table 3 times instead, still on top of the Tide Armor Trim Smithing Template (if killed by a player)
  * Sea Lantern no longer drops Prismarine Crystals when broken, it now always drops itself
  * Any remaining Prismarine Shard drop is now replaced with 40% as many Turtle Scutes, and any remaining Prismarine Crystals drop is now replaced with 40% as many Nautilus Shells
* Added back most advancements
* Mob spawners can no longer be reactivated with Echo Shards
* Glow berries now give Glowing effect for 5 seconds and can always be eaten
* Thrown tridents damage is now calculated based off the item thrown, instead of a fixed 8 (configurable)
* Lowered tridents damage
* Lowered Honey Nutrition
* Increased Wither Skeletons Head Drop chance (~~4% + 1%~~ -> 15% + 5% per looting)
* Dried kelp no longer gives nutrition
* Entities are no longer affected by discrete name tags
* Sweet berry bushes now grow faster in any cold biome, not only taigas
* Renamed Sprint Slowdown attribute to Sprint Speed
* Fixed burnt log minable with shovel instead of axe
* Fixed snowballs still stacking to 99 instead of 128
* Fixed iron tools (axe, pickaxe, shovel, hoe) missing their base critical damage reduction (-0.25), like swords already had
* Fixed Knockback's no-weapon/spam/projectile penalties not applying correctly on sweep attack hits (relies on InsaneLib's new `CurrentAttacker` fix)
* Fixed Ore Rocks showing flat/edge-on in the inventory instead of their normal angled view
* Probably more fixes I forgot to note

# 5.6.3.1
* Lowered default equipment drop chance for mobs spawned from spawners
* Fixed Respiration (oxygen_bonus attribute) not working
* Fixed horse riding consuming hunger

# 5.6.3.0
* Tiredness
  * Time skipped on sleep with Tired I is now 9h instead of 12h (still +3h per higher level of Tired)
    * Now configurable!

# 5.6.2.0
* Sprinting slowdown
  * Is now a -1\~0 value instead of 0\~1 value
  * Fixed not working as intended
* Lowered fungi stew nutrition

# 5.6.1.0
* Sprinting slowdown is now percentage based 0~1
  * With this, heavily increased the armor_reworks sprint slowdown
* Fixed Regenerating absorption and Hud Infos rendering with hidden UI
* Armor Rework
  * Knockback resistance reworked: removed from Iron and Chainmail, added to Diamond (5%) and Netherite (10%) per piece
  * Chainmail no longer grants knockback resistance; it now gives Regenerating Absorption instead
  * Retuned Regenerating Absorption on Leather, Iron and Chainmail; Copper's now matches Iron's
  * Significantly increased armor durability on all materials, with weaker materials gaining proportionally more durability than stronger ones

# 5.6.0.0-beta
* Added Recycling: damaged metal items can now be recycled in the Blast Furnace, giving back raw material proportional to their remaining durability
  * Also works with Shields+'s shields if installed
* Armor Rework's movement speed penalty now only applies while sprinting, via the new `insanesurvivaloverhaul:sprint_slowdown` attribute
* Parrots now only dismount if falling more than 4 blocks
* Item stacks are no longer limited to 99, thanks to InsaneLib, so now item stacks go up to 128
* Added textures for new foods
* Removed red and brown mushroom stews
  * You can craft normal mushroom stew with any mushroom (also quark's glow shrooms)
* Increased poison duration from Pufferfish Chowder
* Halved time it takes for blasting items
* Saturation is no longer capped to hunger
* Added item tags for attack sounds
* Naturally spawning guardians no longer spawn above a certain Y level and have less health and are smaller
* Fixed horse armors, minecarts and saddles not stacking
* Fixed unfair one-shot animation

# 5.5.1.2-alpha
* Lowered iron armor regenerating absorption
* `insanesurvivaloverhaul:no_stack_size_changes` has been split into `insanesurvivaloverhaul:no_block_stack_size_changes`, `insanesurvivaloverhaul:no_item_stack_size_changes` and `insanesurvivaloverhaul:no_food_stack_size_changes`
* Fixed missing copper nugget in creative inventory
* Fixed copper powered rail recipes
* Fixed golden carrots still edible

# 5.5.1.1-alpha
* Added name tag recipe to Misc Tweaks data pack
* Sweeping edge rune is now disabled with Sweeping Overhaul enabled
* Fixed power enchantment not working
* Fixed missing lang entries for new attributes

# 5.5.1.0-alpha
* Added Copper Nugget
* Added placeholder texture for new foods
* Tools and Weapons data pack now allow weapon runes (from Rune Enchanting mod) to be applied to pickaxes, shovels and hoes
* Saplings now grow slower
* Players can no longer place more than the items required to craft a recipe in the anvil
* Removed Quark's actual redstone components integration

# 5.5.0.2-alpha
* Fixed crash if items in anvil recipes are not registered
* Fixed crash with latest InsaneLib

# 5.5.0.1-alpha
* Fixed crash if items in anvil recipes are not registered

# 5.5.0.0-alpha - The Food update Part 1
* Food & Drinks
  * Added Apple Pie, Cod Chowder and Pufferfish chowder
  * Removed Golden Apples
  * Golden carrots are no longer edible
  * Reduced single mushroom stews and over easy eggs saturation
  * Netherized stews (renamed to Fungi Stew) now give more nutrition and effect has been changed (~~80% chance for 30s of poison~~ -> 45s of slowness and mining fatigue)
* Players now starve again at (~~1~~ -> 0) hunger, taking damage every (~~8~~ -> 5) seconds
* Shields+ recipes are now changed with equipment forging enabled
* Fixed rain not advancing on sleeping
* Fixed ghostly not synced in multiplayer
* Fixed anvil crafting not synced in multiplayer
* Fixed too tired message not showing anymore
* Hopefully fixed tired message spam

# 5.4.4.0
* Added a new Creative Removal feature
  * The `insanesurvivaloverhaul:creative_removal` item tag can be used to remove items from the creative inventory
* Undead now burn in daylight even if there's a block above them
* Enchanted items (and Runed items with Rune Enchanting mod) can no longer be used for anvil crafting
* Fixed Sunlight modifier not taking into account the day time (it only checked for sky light)

# 5.4.3.1
* Sprinting consumes much more hunger (5x)
  * Also heavily increased sprint jumping exhaustion
  * Reduced non-sprint jumping exhaustion
* Fixed disabling the Minecart feature still breaking other mods changes to minecarts

# 5.4.3.0
* Added Anvil Crafting
  * Allows adding crafting recipes to the anvil via data pack
  * Adds a data pack that makes so iron, gold and diamond equipment must be forged in an anvil, from copper, wood/leather and gold respectively
  * Includes EMI integration
* Added a new attribute for Exhaustion
  * `insanesurvivaloverhaul:exhaustion_multiplier`: Multiplies the exhaustion applied to the player. Defaults to 1.
  * Effective hunger now uses this attribute
* Lowered single mushroom stews saturation modifier
* Added back EMI integration
  * Yes, EMI good, I will support it only
* Fixed pouch tooltip being too high

# 5.4.2.2
* Tiredness
  * Fixed not being able to sleep during the day
  * Removed 'Should prevent spawn point' config option
* Fixed pumpkins not being able to be crafted to seeds

# 5.4.2.1
* Fixed iron taking not enough time to smelt

# 5.4.2.0
* Ghostly
  * Moved to its own feature
  * Players now render translucent
  * Increased duration by 30 seconds
* Disable stone tools feature now also disables stone shields from Shields+

# 5.4.1.2
* Sweet Berries Patches are now 3x rarer
* Fixed Nether Fog changes not working

# 5.4.1.1
* Ore rock now require the correct pickaxe tier to be mined
* Fixed setting insanesurvivaloverhaul:fire_speed_multiplier gamerule to 0 crashing the game
* Fixed melon dropping block without silk touch

# 5.4.1.0
* Tweaks
  * Added two Nausea features:
    * Hunger when eating: if nauseous, eating will apply hunger
    * Chance to fail to hit: if nauseous, there's a chance for an attack to miss
* Big ore veins are now twice as rare
* Fixed log spam when generating big ore veins

# 5.4.0.1
* Added bundle to creative inventory when cloth is enabled
* Fixed copper anvil repairs not working
* Fixed no ignite sound with two flints

# 5.4.0.0
* "New" feature: Sprinting
  * Split from 'Health Regen & Hunger'
* Renamed 'Health Regen & Hunger' to 'Hunger and health regen'
  * When in combat, health regen is now reduced by 80% for 10 seconds. In combat means taking or dealing damage.
  * Added 5 new attributes to control the health regen and hunger system
    * `insanesurvivaloverhaul:passive_regen_per_second`: How much health each second is regenerated without consuming hunger
    * `insanesurvivaloverhaul:regen_per_second`: How much health each second is regenerated by consuming hunger. Hunger is consumed at `insanesurvivaloverhaul:hunger_consumed` rate each half heart regenerated.
    * `insanesurvivaloverhaul:max_exhaustion`: How much exhaustion is required to consume hunger
    * `insanesurvivaloverhaul:hunger_consumed`: Hunger consumed per half heart healed. Decimal values are treated as chances to consume one more (e.g. this set to 0.5 means that there's 50% chance to consume one hunger)
    * `insanesurvivaloverhaul:hunger_required_to_regen`: How much hunger is required to regenerate health
* Foods
  * Now restores 20% more hunger (for foods that have enough to be increased, so e.g. berries have not been increased)
  * Now take more time to be eaten, and lower effectiveness foods take less
  * Eating speed now uses item components
  * Raw foods have been moved to a data pack with item components
    * The data pack also includes minor adjustments to foods, such as cookies, honey, pumpkin pie, rotten flesh and spider eyes. Also makes golden apples give regenerating absorption instead of absorption
* Farmable iron data pack is now disabled by default
* Fixed missing some lang entries
* Fixed possible lag caused by Echo Lanterns feature

# From 1.20.1
* Combat
  * Unfair one-shot
    * Increased Resistance II duration after Unfair oneshot
  * Critical Rework
    * Enchantment is still missing
  * Bows
    * Now includes No Arrow Invincibility Frames
  * Snowballs
    * Slightly increased freeze time
    * Added 4 ticks cooldown
    * Now stack up to 64 with an integrated data pack thanks to InsaneLib's Item Components feature
  * Misc Combat
    * Renamed from "Misc Stats"
* Farming
  * Bone meal
    * Rich farmland has been disabled by default
    * Crops can now grow with bone meal when farmland is not moist
* Hunger & Health
  * Exhaustion
    * Jumping while sprinting now consumes much more hunger (2.5x)
* Items
  * Stack sizes
    * Items and blocks (not food) now stack up to 99 (max stack size is increased by ~54.7%)
  * Stone tools gone
    * Now also replaces items in entities equipment slots
  * Copper equipment
    * The items now registered in the minecraft namespace to be able to (hopefully) update a modded world to newer versions
  * Unvanishable Items (renamed from Unbreakable Items)
* Mining
  * Materials and Ores
    * Ore generation data pack changed to
      * Removes the vanilla feature of discarding ores that are exposed to air. This applies to coal, diamond, gold and lapis.
      * Biome-based ore generation has been removed. _Might_ come back in the future
    * Ore Smelting data pack changed to:
      * Smelting Raw Copper and Raw Iron takes 2x time
      * Blasting raw minerals takes 2x time
      * Blasting ores now takes 4x time but yields more materials from minerals (2x the normal drops without Fortune), and yields 3x raw minerals for iron, gold and copper
      * You can no longer smelt anything other than Raw Copper and Raw Iron. A Blast Furnace is required
      * Heavily increased experience from smelting ores
  * Misc
    * Insta-break heads and silverfish blocks are now part of the `block_data` data pack
  * Big Ore Veins
    * Ported from ISE
    * Now generate in a sphere, with more ores closer to the center
    * Gold, Copper and Iron now generate respectively in hot, temperate and cold biomes
    * No poor or rich ores
* Misc
  * Potion and Effects
    * Potion and Effects now enables a data pack that changes potions stack sizes
  * Tweaks
    * Turtle Scute can now be placed by players on the ground and pick-block can be used on it
    * Vehicles now require less damage to break (configurable, default is 2, vanilla is 4) (partially ported from Boats)
* Mobs
  * Mobs Buffs
    * MPR Integration data pack has been merged in Enhanced AI's MPR Integration data pack
  * Mob loot changes
    * Looting extra drops have been reduced (+50% -> +33% per level)
* Movement
  * Minecarts
    * Minecarts with passengers and chests now force load chunks they are in, allowing them to travel through unloaded chunks
  * Boats
    * The feature (that wasn't configurable) to make boats easier to break has been moved to Tweaks as it affects vehicles in general
  * Better climbable
    * No longer disable themselves if quark is present
  * Elytra
    * Now reduces Firework Rockets strength 
    * Allows you to take off from the ground with fireworks without having to jump
    * Renamed from "Elytra Nerf"
* Sleep module has been split from Sleep & Respawn and contains Cloth and Tiredness features
* Death module has been split from Sleep & Respawn
  * Death Penalty
    * On death the player will now lose 15% of durability on the items in the inventory and will drop 30% of their inventory items. Will also drop 30% of their experience
  * Player killer bounty
    * Player killer bounty now accounts for multiple unique players killed, increasing the experience multiplier
  * Loose Respawn (Split from Respawn)
  * Echo Pillar (Split from Respawn, renamed from Respawn Obelisk)
    * Now 2 block tall
    * No longer stores the bed spawn point, so it works similarly to Respawn Anchors.
    * Prevents item loss when respawning.
    * Force loads the chunk it's activated in
* World
  * Coal & Fire
    * Burnt Logs now correctly fall like gravel and sand
* Added command to get and set food stats (nutrition, saturation and exhaustion)
* What happened to the other features? If a feature is not listed here, it's still in the "do I want to keep it or not" limbo
  * Graves: there are a sh*t ton of mods that do graves, corpses and more, so there's really no need. Plus the death penalties have been changed so it's really no longer needed.
  * Player Stats: No damage when spamming has been moved into Misc Combat. Player attributes instead have been moved to InsaneLib as they can work server-side only.
  * Experience module: moved to Insane's Experience Overhaul. Not sure about the future of that mod if I find some other mod that satisfies me in terms of Enchanting overhaul.
  * Flint expansion: flint tools weren't used anymore so have been discarded and gravel isn't that hard to find so ground flint has also been discarded
  * Gold: not really needed anymore. The good thing about gold equipment is the high enchantability. No need for fortune. Still need to change the mining level via data packs.
  * Solarium, Durium, etc.: Already disabled in 1.20.1, these only added further clunckyness to the system. I think something like Caverns and Chasms with Silver, Necormium and the other is enough. Will not be supported by the mod tho.
  * Debuffs: don't like how it works and I don't think it's used. If anyone needs it I will re-add it remaking it from scratch
  * Stats Buffs: Merged the MPR data pack to Enhanced AI
  * Villagers: Data Packable Villager trades are painful to port, and they're coming in 26.1 anyway, and I will 100% just remove villagers from the modpack I'm making
  * Wandering traders: same as above
  * No Pillaring: not liked and unused
  * Sleeping and sleeping effects: unused
  * Sextant: not needed anymore as was made for biome based ores
  * Explosion Overhaul: moved to standalone mod
  * Fast leaf decay: many mods already do it, probably better
  * Seasons: as much as I like seasons, I'm trying to keep the mod as vanilla and as other mods dependency free as possible
  * Timber trees: HC's TreeChop is good enough with a few config changes
  * Foggy Weather: foggy weather was quite neat, but not a fan of it anymore
  * Third-person death: was buggy and not that cool

# 5.3.1.0-beta
* Added back data packs 
  * Copper furnace
  * Hardcore torches
  * Misc Tweaks
    * Merged Cheaper chains in it
  * Actual Redstone Components
  * Mob loot changes
    * Looting is now less impactful
  * Sapling drop fix
  * Dark forest vegetation
  * Increase end cities
* Cake buffs now stack with diminishing returns, up to 2 minutes
* Fixed crossbows having no base attack damage and speed
* Fixed items keeping components when dropped on death

# 5.3.0.2-alpha
* Critical damage now once again defaults to 50%
* Updated burnt log texture
* Fixed ore rocks not broken faster with pickaxes and added advancement
* Fixed Echo Pillar advancement
* Fixed sweet berries loot table
* Fixed vanilla cutting the selected-slot highlight texture for ... reasons 
* Crash fix with latest InsaneLib

# 5.3.0.1-alpha
* Removed Sweeping Edge enchantment
* Snowballs now stack to 99
* Fixed Echo Pillar advancement
* Fixed unable to turn on campfires with two flints
* Fixed livestock loot tables
* Fixed many recipes and advancements having wrong folders thus not working

# 5.3.0.0-alpha
* Added back Farming features: Crops, Bone Meal, Livestock, Hoes, Plants Growth
  * Bone meal
    * Rich farmland has been disabled by default
    * Crops can now grow with bone meal when farmland is not moist
* Added back Sleep (split from Sleep & Respawn) features: Cloth, Tiredness
* Added back Death (split from Sleep & Respawn) features: Death Penalty (renamed from Death), Player killer bounty (split from Death), Respawn Penalties
  * Death Penalty
    * On death the player will now lose 15% of durability on the items in the inventory and will drop 30% of their inventory items. Will also drop 30% of their experience
  * Player killer bounty
    * Player killer bounty now accounts for multiple unique players killed, increasing the experience multiplier
  * Removed Grave
* Added back Item features: Unvanishable Items (aka Unbreakable Items), Pouch, Item tooltips (renamed from Misc items)
* Added back Movement features: Minecarts
  * Minecarts with passengers and chests now forceload chunks they are in, allowing them to travel through unloaded chunks
* Added back Mining features: Big Ore Veins (from ISE)
* Added back World features: Coal & Fire, Cyan Flower, Berries, Nether, Thunderstorm Intensity
* Exhaustion when jumping is now configurable
  * Jumping while sprinting now consumes much more hunger (2.5x)
* Added command to get and set food stats (nutrition, saturation and exhaustion)
* Added back Armor Rework and Tools and Weapons Rework (split from Combat rework)
* Burnt Logs now correctly fall like gravel and sand
* Absorption armor is disabled by default
* Re-added Armor Rework formula
* Fixed Water Fall Damage feature not working properly

# 5.2.0.0-alpha
* Added back Mobs features: Equipment, Misc Mobs, Spawning, Zombie Siege
  * Not sure if and when Villager feature will come back.
* Added back Movement features: Boats, Better climbable, Tagging, Swimming, Terrain Slowdown, Elytra (renamed from Elytra Nerf), Backwards slowdown, Weighted Armor
  * The feature (that wasn't configurable) to make boats easier to break has been moved to Tweaks as it affects vehicles in general
  * Better climbing features no longer disable themselves if quark is present
  * Expanded Elytra Nerf to reduce Firework Rockets strength and allow to take off from ground with fireworks
* Added back Misc features: Packs, Nerfs, Tweaks, Potions and Effects, Low Fish
  * Potion and Effects now enables a data pack that changes potions stack sizes
  * Turtle Scute can now be placed by players on the ground and pick-block can be used on it
  * Vehicles now require less damage to break (configurable, default is 2, vanilla is 4)
* Added back Items features: Stack Sizes, Name Tags, Disabled Items, Stone Tools, Copper equipment gone and Ecologic Wood
  * Items and blocks (not food) now stack up to 99 (max stack size is increased by ~54.7%)
  * Stone tools gone now also replaces items in entities equipment slots
  * Copper items are now registered in the minecraft namespace to be able to (hopefully) update a modded world to newer versions
* Added back Mining features: Materials and Ores, Misc
  * Ore generation data pack changed to: removes the vanilla feature of discarding ores that are exposed to air. This applies to coal, diamond, gold and lapis.
    Biome based ore gen has been removed. _Might_ come back in the future
  * Ore Smelting data pack changed to:
    * Smelting Raw Copper and Raw Iron takes 2x time
    * Blasting raw minerals takes 2x time
    * Blasting ores now takes 4x time but yields more materials from minerals (2x the normal drops without Fortune), and yields 3x raw minerals for iron, gold and copper
    * You can no longer smelt anything other than Raw Copper and Raw Iron. A Blast Furnace is required
    * Heavily increased experience from smelting ores
  * Insta-break heads and silverfish blocks are now part of the `block_data` data pack
* Added back Hunger & Health features: Foods Drinks, Health Regen & Hunger, Exhaustion
* Added back World features: Fluids
* Mobs buffs data pack has been merged in Enhanced AI's MPR Integration data pack

# 5.1.0.0-alpha
* Added back Absorption Armor, Armor rework, regen absorption, Bows, Snowballs, Piercing Damage, Unfair oneshot and Misc Stats
  * Absorption armor is now enabled by default (for now)
  * Bows feature now includes No Arrow Invincibility Frames 
  * Snowballs
    * Slightly increased freeze time
    * Added 4 ticks cooldown
    * Now stack up to 64 with an integrated data pack thanks to InsaneLib's Item Components feature
  * Increased Resistance II duration after Unfair oneshot
  * Misc Stats is not complete yet, missing combat data pack and attribute tooltips
* Added back Client features: Hud Infos, Death, Fog, Light, Sounds & Music, Misc and World Border
  * Removed Third person death
* Ported Attack Speed Based Invincibility from InsaneLib

# 5.0.0.0-alpha
* Ported Knockback and Critical Hits features
  * Crit damage attribute is now 0 by default instead of 50%
