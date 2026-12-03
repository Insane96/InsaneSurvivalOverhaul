package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.ITEMS, description = "More than 2 matching items can be merged together in a crafting grid to combine their durability")
public class RepairMerging extends Feature {
    @Config(min = 3, max = 9, description = "Max amount of matching, repairable items that can be merged together. Vanilla is 2.")
    public static Integer maxItems = 9;
}
