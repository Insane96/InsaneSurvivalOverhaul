package insane96mcp.insanesurvivaloverhaul.module.combat;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.COMBAT, description = "Plays a sound effect when a mob is hit by an arrow from far away")
public class ArrowDing extends Feature {
    @Config(min = 0, description = "The sound plays when a mob is hit at least from this distance.")
    public static Integer distance = 40;
}
