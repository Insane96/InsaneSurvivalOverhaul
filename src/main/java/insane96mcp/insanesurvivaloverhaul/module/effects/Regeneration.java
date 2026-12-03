package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.EFFECTS, description = "Changes how fast Regeneration regenerates health")
public class Regeneration extends Feature {
    @Config(min = 1, description = "Regeneration regenerates health every this ticks at level I. Vanilla is 50.")
    public static Integer healSpeed = 50;

    public static int getHealSpeed(int original) {
        return isEnabled(Regeneration.class) ? healSpeed : original;
    }
}
