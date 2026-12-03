package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.WORLD, description = "Changes how water pushes entities")
public class WaterPush extends Feature {
    @Config(description = "How strong does water push entities. Vanilla is 0.014")
    public static Double force = 0.028d;
    @Config(description = "If true water pushes entities down with the same strength as there are no blocks around")
    public static Boolean pushWhenNoBlocksAround = true;

    public static boolean shouldPushWhenNoBlocksAround() {
        return Feature.isEnabled(WaterPush.class) && pushWhenNoBlocksAround;
    }
}
