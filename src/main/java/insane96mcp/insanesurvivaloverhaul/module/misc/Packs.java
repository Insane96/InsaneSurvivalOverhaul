package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredHolder;

@ConfigType(ModConfig.Type.COMMON)
@LoadFeature(module = ISOModules.MISC, description = "Resource and data packs")
public class Packs extends Feature {

    public static final DeferredHolder<RecipeSerializer<?>, DamageToolShapelessRecipe.Serializer> DAMAGE_TOOL_SHAPELESS_SERIALIZER =
            ISORegistries.RECIPE_SERIALIZERS.register("crafting_shapeless_damage_tool", DamageToolShapelessRecipe.Serializer::new);

    @Config(description = "If true, no integrated data pack will be loaded")
    public static Boolean disableAllDataPacks = false;

    @Config(description = "If true a data pack will be enabled that makes furnaces require copper. Copper ingots can be obtained from raw copper on campfires.")
    public static Boolean copperFurnace = true;

    @Config(description = """
            Changes vanilla torch recipes.
            * Torches can be only made on Campfires early on in the game
            * With shears you can make 4 torches out of coal
            * With Fire Charges you can make more of them later in the game without needing grass.""")
    public static Boolean hardcoreTorches = true;

    @Config(description = """
            Minor changes:
            * Cakes now drop when broken and not eaten
            * Clay balls can be crafted from blocks
            * Leads and Sticky Pistons can also be made with Honey
            * Iron Doors can be blasted back to Iron Ingots
            * Dispensers can be made from droppers
            * Levers and glass can now be broken faster with pickaxes, cactus with hoes
            * Chains are easier to craft with just nuggets
            * Wool can be crafted back to strings
            * Carpets, Snow layers, Bricks, Quartz Blocks, Banners, Targets and Tnt recipes now outputs more
            * Carpets are now crafted with 3 blocks in a row
            * Tnt recipe now also accepts paper instead of sand
            * Leather Horse Armor is now crafted with 6 leather and 1 wool, Iron, Golden and Diamond ones can be crafted the same way
            * Moss carpets can be crafted back to moss blocks
            * Azaleas and Moss can no longer be composted
            * Logs smelt 4 items instead of 1.5 when used as furnace fuel
            * Dried Kelp Blocks smelt 16 items instead of 20 when used as furnace fuel
            * Lava smelts 256 items instead of 100""")
    public static Boolean miscTweaks = true;

    @Config(description = """
            Reworks Prismarine, Dark Prismarine and Sea Lantern recipes to no longer need Prismarine Shards/Crystals:
            * Prismarine is now made with Copper and Calcite
            * Dark Prismarine is made easier, out of Prismarine blocks instead of shards
            * Sea Lantern is now made out of Prismarine and Glowstone Dust
            Guardians no longer drop Prismarine Shards/Crystals (they drop Wet Sponge and (Cooked) Cod instead), Elder Guardians roll the fishing loot table instead, and Sea Lanterns always drop themselves when broken.
            Any leftover Prismarine Shard drop from other sources is replaced with 40% as many Turtle Scutes, and any leftover Prismarine Crystals drop is replaced with 40% as many Nautilus Shells.""")
    public static Boolean prismarineRework = true;

    @Config(description = "Makes redstone components require redstone in their recipe (e.g. Levers, pressure plates, etc).")
    public static Boolean actualRedstoneComponents = true;
    @Config(description = "Makes saplings no longer drop from trees. Instead, you can craft them from leaves and shears")
    public static Boolean craftableSaplings = true;
    @Config(description = "Lowers the giant mushrooms generated in a Roofed forests forests as well as removes the non-dark oak trees")
    public static Boolean darkForestVegetation = true;
    @Config(description = "If true, a data pack will be enabled that makes End Cities more common.")
    public static Boolean increaseEndCities = true;
    @Config(description = "If true, a data pack will be enabled that changes animal loot (reduced food drops) and adds livestock data that slows down growing, breeding, egg laying, etc. Parrots are tamed only with Melon and Pumpkin Seeds.")
    public static Boolean livestock = true;
    @Config(description = "If true, a data pack will be enabled that makes Armor Trim and Netherite Upgrade Smithing Templates cheaper to duplicate (1 Diamond instead of 7).")
    public static Boolean cheaperSmithingTemplates = true;

    @Override
    public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
        super.init(module, enabledByDefault, canBeDisabled);
        InsaneSO.addServerPack("hardcore_torches", "Insane's Survival Overhaul Hardcore Torches", () -> this.isEnabled() && !Packs.disableAllDataPacks && hardcoreTorches);
        InsaneSO.addServerPack("misc_tweaks", "Insane's Survival Overhaul Misc Tweaks", () -> this.isEnabled() && !Packs.disableAllDataPacks && miscTweaks);
        InsaneSO.addServerPack("prismarine_rework", "Insane's Survival Overhaul Prismarine Rework", () -> this.isEnabled() && !Packs.disableAllDataPacks && prismarineRework);
        InsaneSO.addServerPack("actual_redstone_components", "Insane's Survival Overhaul Actual Redstone components", () -> this.isEnabled() && !Packs.disableAllDataPacks && actualRedstoneComponents);
        //Higher priority than Disable Stone Tools, as both override the "Acquire Hardware" (story/smelt_iron) advancement
        InsaneSO.addServerPack(1, "copper_furnace", "Insane's Survival Overhaul Copper Furnace", () -> this.isEnabled() && !Packs.disableAllDataPacks && copperFurnace);
        InsaneSO.addServerPack("craftable_saplings", "Insane's Survival Overhaul Sapling Drop Fix", () -> this.isEnabled() && !Packs.disableAllDataPacks && craftableSaplings);
        InsaneSO.addServerPack("dark_forest_vegetation", "Insane's Survival Overhaul Roofed Forest Vegetation", () -> this.isEnabled() && !Packs.disableAllDataPacks && darkForestVegetation);
        InsaneSO.addServerPack("increased_end_cities", "Insane's Survival Overhaul Increased End Cities", () -> this.isEnabled() && !Packs.disableAllDataPacks && increaseEndCities);
        InsaneSO.addServerPack("livestock", "Insane's Survival Overhaul Livestock", () -> this.isEnabled() && !Packs.disableAllDataPacks && livestock);
        InsaneSO.addServerPack("cheaper_smithing_templates", "Insane's Survival Overhaul Cheaper Smithing Templates", () -> this.isEnabled() && !Packs.disableAllDataPacks && cheaperSmithingTemplates);
    }
}
