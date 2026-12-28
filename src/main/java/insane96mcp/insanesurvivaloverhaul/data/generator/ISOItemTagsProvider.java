package insane96mcp.insanesurvivaloverhaul.data.generator;

import insane96mcp.insanelib.module.base.items.ItemTooltips;
import insane96mcp.insanelib.setup.ILTags;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.combat.AttackSounds;
import insane96mcp.insanesurvivaloverhaul.module.combat.bows.Bows;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingFeature;
import insane96mcp.insanesurvivaloverhaul.module.farming.crops.Crops;
import insane96mcp.insanesurvivaloverhaul.module.hungerhealth.fooddrinks.FoodDrinks;
import insane96mcp.insanesurvivaloverhaul.module.items.CopperEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.flintequipment.FlintEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.WorldImmuneItems;
import insane96mcp.insanesurvivaloverhaul.module.items.dagger.DaggerEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.Pouch;
import insane96mcp.insanesurvivaloverhaul.module.items.stacksizes.StackSizes;
import insane96mcp.insanesurvivaloverhaul.module.items.unvanishableitems.UnvanishableItems;
import insane96mcp.insanesurvivaloverhaul.module.mining.beegoreveins.BigOreVeins;
import insane96mcp.insanesurvivaloverhaul.module.mining.reversiblestonecutting.ReversibleStonecutting;
import insane96mcp.insanesurvivaloverhaul.module.mobs.villager.Villagers;
import insane96mcp.insanesurvivaloverhaul.module.movement.TerrainSlowdown;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Rails;
import insane96mcp.insanesurvivaloverhaul.module.respawn.echopillar.EchoPillar;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.Tiredness;
import insane96mcp.insanesurvivaloverhaul.module.world.CyanFlower;
import insane96mcp.insanesurvivaloverhaul.module.world.Sextant;
import insane96mcp.insanesurvivaloverhaul.module.world.coalfire.CoalFire;
import insane96mcp.insanesurvivaloverhaul.module.world.spawners.Spawners;
import insane96mcp.runeenchanting.data.provider.REItemTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ISOItemTagsProvider extends ItemTagsProvider {
    public static final TagKey<Item> HORSE_ARMORS = create("horse_armors");
    public static final TagKey<Item> MINECARTS = create("minecarts");
    public static final TagKey<Item> WOODEN_HAND_EQUIPMENT = create("equipment/hand/wooden");
    public static final TagKey<Item> MUSHROOMS = create("mushrooms");
    public static final TagKey<Item> DAGGERS = create("daggers");

    public ISOItemTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> completableFuture, CompletableFuture<TagLookup<Block>> tagLookupCompletableFuture, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, completableFuture, tagLookupCompletableFuture, modId, existingFileHelper);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider provider) {
        //Vanilla
        tag(ItemTags.FLOWERS)
                .add(CyanFlower.FLOWER.item().get());
        tag(ItemTags.PICKAXES).add(CopperEquipment.PICKAXE.get(), FlintEquipment.PICKAXE.get());
        tag(ItemTags.AXES).add(CopperEquipment.AXE.get(), FlintEquipment.AXE.get());
        tag(ItemTags.SHOVELS).add(CopperEquipment.SHOVEL.get(), FlintEquipment.SHOVEL.get());
        tag(ItemTags.SWORDS).add(CopperEquipment.SWORD.get(), FlintEquipment.SWORD.get());
        tag(ItemTags.HOES).add(CopperEquipment.HOE.get(), FlintEquipment.HOE.get());

        tag(ItemTags.HEAD_ARMOR).add(CopperEquipment.HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(CopperEquipment.CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(CopperEquipment.LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(CopperEquipment.BOOTS.get());

        tag(DAGGERS)
                .add(DaggerEquipment.WOODEN_DAGGER.get(), DaggerEquipment.STONE_DAGGER.get(), DaggerEquipment.IRON_DAGGER.get(), DaggerEquipment.GOLDEN_DAGGER.get(), DaggerEquipment.DIAMOND_DAGGER.get(), DaggerEquipment.NETHERITE_DAGGER.get(), DaggerEquipment.COPPER_DAGGER.get(), DaggerEquipment.FLINT_DAGGER.get());
        tag(ItemTags.WEAPON_ENCHANTABLE).addTag(DAGGERS);
        tag(ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(DAGGERS);
        //InsaneLib's material equipment tags (e.g. used by Rune Enchanting's per-material sockets)
        tag(ILTags.Items.EQUIPMENT_WEAPONS_WOODEN).add(DaggerEquipment.WOODEN_DAGGER.get());
        //Flint equipment is 1:1 with wooden equipment, so it's in the wooden tags (e.g. same Rune Enchanting sockets)
        tag(ILTags.Items.EQUIPMENT_WEAPONS_WOODEN).add(FlintEquipment.SWORD.get(), DaggerEquipment.FLINT_DAGGER.get());
        tag(ILTags.Items.EQUIPMENT_TOOLS_WOODEN).add(FlintEquipment.PICKAXE.get(), FlintEquipment.AXE.get(), FlintEquipment.SHOVEL.get(), FlintEquipment.HOE.get());
        tag(ILTags.Items.EQUIPMENT_WOODEN).addOptional(FlintEquipment.SHIELD_ID);
        tag(ILTags.Items.EQUIPMENT_WEAPONS_STONE).add(DaggerEquipment.STONE_DAGGER.get());
        tag(ILTags.Items.EQUIPMENT_WEAPONS_COPPER).add(CopperEquipment.SWORD.get(), DaggerEquipment.COPPER_DAGGER.get());
        //InsaneLib lists the minecraft: copper ids, which only alias to ISO's items when no other mod (e.g. Vanilla Backport) registers them
        tag(ILTags.Items.EQUIPMENT_TOOLS_COPPER).add(CopperEquipment.PICKAXE.get(), CopperEquipment.AXE.get(), CopperEquipment.SHOVEL.get(), CopperEquipment.HOE.get());
        tag(ILTags.Items.EQUIPMENT_ARMOR_COPPER).add(CopperEquipment.HELMET.get(), CopperEquipment.CHESTPLATE.get(), CopperEquipment.LEGGINGS.get(), CopperEquipment.BOOTS.get());
        tag(ILTags.Items.EQUIPMENT_WEAPONS_IRON).add(DaggerEquipment.IRON_DAGGER.get());
        tag(ILTags.Items.EQUIPMENT_WEAPONS_GOLDEN).add(DaggerEquipment.GOLDEN_DAGGER.get());
        tag(ILTags.Items.EQUIPMENT_WEAPONS_DIAMOND).add(DaggerEquipment.DIAMOND_DAGGER.get());
        tag(ILTags.Items.EQUIPMENT_WEAPONS_NETHERITE).add(DaggerEquipment.NETHERITE_DAGGER.get());
        //Daggers aren't in #minecraft:swords (that'd drag in unrelated sword-only behavior), so the enchantments
        //that key off enchantable/sword or enchantable/durability instead of enchantable/weapon need daggers
        //added explicitly: Looting/Knockback/Sweeping Edge (all supported_items: enchantable/sword), Fire Aspect
        //(enchantable/fire_aspect), and Unbreaking/Mending (enchantable/durability, which also cascades into
        //enchantable/vanishing for Curse of Vanishing).
        tag(ItemTags.SWORD_ENCHANTABLE).addTag(DAGGERS);
        tag(ItemTags.DURABILITY_ENCHANTABLE).addTag(DAGGERS);
        tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).addTag(DAGGERS);


        //Mod's
        tag(HORSE_ARMORS)
                .add(Items.LEATHER_HORSE_ARMOR, Items.IRON_HORSE_ARMOR, Items.GOLDEN_HORSE_ARMOR, Items.DIAMOND_HORSE_ARMOR);
        tag(MINECARTS)
                .add(Items.MINECART, Items.CHEST_MINECART, Items.FURNACE_MINECART, Items.HOPPER_MINECART, Items.TNT_MINECART, Items.COMMAND_BLOCK_MINECART);

        tag(MUSHROOMS)
                .add(Items.BROWN_MUSHROOM, Items.RED_MUSHROOM)
                .addOptional(ResourceLocation.parse("quark:glow_shroom"));

        tag(WorldImmuneItems.WORLD_IMMUNE)
                .add(Items.NETHERITE_BLOCK, Items.NETHERITE_INGOT)
                .addOptionalTag(ResourceLocation.parse("insanelib:equipment/netherite"));

        tag(WOODEN_HAND_EQUIPMENT)
                .add(Items.WOODEN_AXE, Items.WOODEN_HOE, Items.WOODEN_PICKAXE, Items.WOODEN_SHOVEL, Items.WOODEN_SWORD);

        tag(FoodDrinks.RAW_FOODS)
                .add(Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH, Items.PORKCHOP, Items.MUTTON, Items.BEEF, Items.CHICKEN, Items.RABBIT, Items.ROTTEN_FLESH)
                .addOptional(ResourceLocation.parse("autumnity:turkey_piece"))
                .addOptional(ResourceLocation.parse("berry_good:sweet_berry_mince"))
                .addOptional(ResourceLocation.parse("environmental:venison"));

        tag(FoodDrinks.DRINKING_FOODS)
                .add(Items.SUSPICIOUS_STEW, Items.MUSHROOM_STEW, Items.RABBIT_STEW)
                .add(FoodDrinks.FUNGI_STEW.value())
                .add(FoodDrinks.COD_CHOWDER.value(), FoodDrinks.PUFFERFISH_CHOWDER.value());

        tag(TerrainSlowdown.SNOW_SLOWDOWN_IGNORE)
                .add(Items.LEATHER_BOOTS)
                .addOptional(ResourceLocation.parse("tconstruct:travelers_boots"));

        tag(Crops.CHICKEN_FOOD_ITEMS)
                .add(Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.TORCHFLOWER_SEEDS);

        tag(Rails.IGNORE_ITEMS)
                .addOptional(ResourceLocation.parse("create:cart_assembler"));

        tag(UnvanishableItems.NOT_UNVANISHABLE)
                .add(CoalFire.FIRESTARTER.get())
                .addOptionalTag(ResourceLocation.parse("chalk:chalks"));

        tag(Tiredness.ENERGY_BOOST_ITEM_TAG)
                .add(Items.COOKIE)
                .addOptional(ResourceLocation.parse("farmersdelight:chocolate_pie_slice")).addOptional(ResourceLocation.parse("create:bar_of_chocolate")).addOptional(ResourceLocation.parse("create:chocolate_glazed_berries"));

        tag(Villagers.CURE_ITEMS)
                .add(Items.GOLDEN_CARROT);
        tag(ISOVillagerTradesProvider.DYED_TERRACOTTA)
                .add(Items.WHITE_TERRACOTTA, Items.ORANGE_TERRACOTTA, Items.MAGENTA_TERRACOTTA, Items.LIGHT_BLUE_TERRACOTTA, Items.YELLOW_TERRACOTTA, Items.LIME_TERRACOTTA, Items.PINK_TERRACOTTA, Items.GRAY_TERRACOTTA,
                        Items.LIGHT_GRAY_TERRACOTTA, Items.CYAN_TERRACOTTA, Items.PURPLE_TERRACOTTA, Items.BLUE_TERRACOTTA, Items.BROWN_TERRACOTTA, Items.GREEN_TERRACOTTA, Items.RED_TERRACOTTA, Items.BLACK_TERRACOTTA);
        tag(ISOVillagerTradesProvider.FARMER_FLOWERS)
                .add(Items.DANDELION, Items.POPPY, Items.BLUE_ORCHID, Items.ALLIUM, Items.AZURE_BLUET, Items.RED_TULIP, Items.ORANGE_TULIP, Items.WHITE_TULIP, Items.PINK_TULIP,
                        Items.OXEYE_DAISY, Items.CORNFLOWER, Items.LILY_OF_THE_VALLEY);
        tag(ISOVillagerTradesProvider.SHEPHERD_BANNER_PATTERNS)
                .add(Items.FLOWER_BANNER_PATTERN, Items.CREEPER_BANNER_PATTERN, Items.SKULL_BANNER_PATTERN, Items.MOJANG_BANNER_PATTERN);
        tag(ISOVillagerTradesProvider.COMPLEX_FOODS)
                .add(Items.RABBIT_STEW, FoodDrinks.FUNGI_STEW.value(), FoodDrinks.PUFFERFISH_CHOWDER.value());
        tag(ISOVillagerTradesProvider.CORAL_BLOCKS)
                .add(Items.TUBE_CORAL_BLOCK, Items.BRAIN_CORAL_BLOCK, Items.BUBBLE_CORAL_BLOCK, Items.FIRE_CORAL_BLOCK, Items.HORN_CORAL_BLOCK);
        tag(Spawners.SPAWNER_REACTIVATOR_TAG)
                .add(Items.ECHO_SHARD);
        tag(EchoPillar.ECHO_PILLAR_CATALYST)
                .add(Items.ECHO_SHARD);

        tag(BigOreVeins.ORE_ROCKS_ITEM)
                .add(BigOreVeins.COPPER_ORE_ROCK.item().get(), BigOreVeins.IRON_ORE_ROCK.item().get(), BigOreVeins.GOLD_ORE_ROCK.item().get());

        tag(StackSizes.NO_FOOD_STACK_SIZE_CHANGES)
                .add(Items.GOLDEN_CARROT)
                .add(Items.SPIDER_EYE);

        tag(AttackSounds.AXE_ATTACK_SOUND)
                .addTag(ItemTags.AXES);
        tag(AttackSounds.SWORD_ATTACK_SOUND)
                .addTag(ItemTags.SWORDS)
                .addTag(DAGGERS);
        tag(AttackSounds.PICKAXE_ATTACK_SOUND)
                .addTag(ItemTags.PICKAXES);
        tag(AttackSounds.SHOVEL_ATTACK_SOUND)
                .addTag(ItemTags.SHOVELS);

        //Rune Enchanting integration (only relevant if the mod is installed, harmless otherwise)
        //REItemTagProvider.WEAPONS is keyed off #minecraft:swords/#minecraft:axes, which daggers deliberately
        //aren't part of, so extend it directly here instead - this covers every rune that uses it as its
        //applicable-to tag (Sharpness, Knockback, Smite, Impaling, Flame, curses, etc.), not just Critical/Armor Piercer.
        tag(REItemTagProvider.WEAPONS)
                .addTag(DAGGERS);
        tag(create("rune_applicable_to/critical"))
                .addTag(REItemTagProvider.WEAPONS);
        tag(create("rune_applicable_to/armor_piercer"))
                .addTag(REItemTagProvider.WEAPONS);
        //The Shortbow must accept the same runes as the Bow: most use #runeenchanting:ranged_weapons, others
        //#minecraft:enchantable/durability, while Luck and Telekinesis list the Bow explicitly.
        tag(REItemTagProvider.RANGED_WEAPONS)
                .add(Bows.SHORTBOW.get());
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("runeenchanting", "rune_applicable_to/luck")))
                .add(Bows.SHORTBOW.get());
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("runeenchanting", "rune_applicable_to/telekinesis")))
                .add(Bows.SHORTBOW.get());
        //Also lets loot tables enchant the Shortbow like a Bow, which Rune Enchanting then converts to runes
        tag(ItemTags.BOW_ENCHANTABLE)
                .add(Bows.SHORTBOW.get());
        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(Bows.SHORTBOW.get());

        //Experience Tweaks integration (only relevant if the mod is installed, harmless otherwise)
        //The Amethyst Repair pack's tag is an explicit list of metal equipment, so the metal daggers must be added here.
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("experiencetweaks", "repairable_with_amethyst")))
                .add(DaggerEquipment.COPPER_DAGGER.get(), DaggerEquipment.IRON_DAGGER.get(), DaggerEquipment.GOLDEN_DAGGER.get(), DaggerEquipment.DIAMOND_DAGGER.get(), DaggerEquipment.NETHERITE_DAGGER.get());

        //Shields+ integration (the Flint Shield is registered only if the mod is installed)
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("shieldsplus", "enchantable/shields")))
                .addOptional(FlintEquipment.SHIELD_ID);
        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .addOptional(FlintEquipment.SHIELD_ID);

        //Item & Block Info Hud integration (only relevant if the mod is installed, harmless otherwise)
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("itemblockinfohud", "biome")))
                .add(Sextant.ITEM.get());
        tag(TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("itemblockinfohud", "searchable_containers")))
                .add(Pouch.ITEM.get());

        tag(ItemTooltips.HAS_TOOLTIP)
                .add(Items.ARROW, Items.SPECTRAL_ARROW, FletchingFeature.QUARTZ_ARROW_ITEM.get(), FletchingFeature.DIAMOND_ARROW_ITEM.get(),
                        FletchingFeature.EXPLOSIVE_ARROW_ITEM.get(), FletchingFeature.TORCH_ARROW_ITEM.get(), FletchingFeature.ICE_ARROW_ITEM.get());

        //Bows/crossbows only accept ammo in this tag as valid projectiles.
        tag(ItemTags.ARROWS)
                .add(FletchingFeature.QUARTZ_ARROW_ITEM.get(), FletchingFeature.DIAMOND_ARROW_ITEM.get(),
                        FletchingFeature.EXPLOSIVE_ARROW_ITEM.get(), FletchingFeature.TORCH_ARROW_ITEM.get(), FletchingFeature.ICE_ARROW_ITEM.get());

        //Blocks that must not join a Reversible Stonecutting family: cracked and smooth blocks are smelted, so cutting
        //them back and forth would skip smelting. Modded ones are mostly caught by the feature's "Blacklisted keywords" config.
        //Bridges between unrelated families added by mods (e.g. Cobblestone ↔ Stone) are found with the dump command.
        tag(ReversibleStonecutting.BLACKLIST)
                .add(Items.CRACKED_STONE_BRICKS, Items.CRACKED_DEEPSLATE_BRICKS, Items.CRACKED_DEEPSLATE_TILES, Items.CRACKED_NETHER_BRICKS, Items.CRACKED_POLISHED_BLACKSTONE_BRICKS)
                .add(Items.SMOOTH_STONE, Items.SMOOTH_SANDSTONE, Items.SMOOTH_RED_SANDSTONE, Items.SMOOTH_QUARTZ, Items.SMOOTH_BASALT);
    }

    public static TagKey<Item> create(String tagName) {
        return TagKey.create(Registries.ITEM, InsaneSO.id(tagName));
    }
}
