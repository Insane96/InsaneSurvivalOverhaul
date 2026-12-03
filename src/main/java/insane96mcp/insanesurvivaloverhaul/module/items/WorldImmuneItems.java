package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

@LoadFeature(module = ISOModules.ITEMS, description = "Dropped items in the insanesurvivaloverhaul:world_immune item tag are not destroyed by fire, lava, explosions, etc.")
public class WorldImmuneItems extends Feature {
    public static final TagKey<Item> WORLD_IMMUNE = ISOItemTagsProvider.create("world_immune");
}
