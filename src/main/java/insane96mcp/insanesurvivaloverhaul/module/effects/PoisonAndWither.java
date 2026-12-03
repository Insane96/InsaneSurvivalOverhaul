package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.EFFECTS, description = "Changes how fast Poison and Wither deal damage")
public class PoisonAndWither extends Feature {
    @Config(min = 1, description = "Poison and Wither deal damage every this ticks at level I. Vanilla is 25 for Poison and 40 for Wither.")
    public static Integer damageSpeed = 60;

    public static int getDamageSpeed(int original) {
        return isEnabled(PoisonAndWither.class) ? damageSpeed : original;
    }
}
