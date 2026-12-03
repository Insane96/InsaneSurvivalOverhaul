package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.MOBS, description = "Changes when parrots (and other shoulder entities) get knocked off the player's shoulder")
public class ShoulderEntities extends Feature {
    @Config(min = 0d, description = "The fall distance (in blocks) needed before shoulder entities get knocked off the player's shoulder. Vanilla is 0.5")
    public static Double dismountFallDistance = 4d;
}
