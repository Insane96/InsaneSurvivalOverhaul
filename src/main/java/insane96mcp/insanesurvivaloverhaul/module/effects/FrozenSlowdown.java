package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.EFFECTS, description = "Changes how much entities are slowed down when frozen")
public class FrozenSlowdown extends Feature {
    @Config(min = -1, max = 0, description = "The speed modifier when frozen. Vanilla is -0.05")
    public static Double speedModifier = -0.1d;
}
