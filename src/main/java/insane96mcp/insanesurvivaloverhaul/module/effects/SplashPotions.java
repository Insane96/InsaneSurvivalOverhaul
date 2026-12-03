package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.EFFECTS, description = "Various changes to Splash Potions")
public class SplashPotions extends Feature {
    @Config(description = "The strength used to throw splash potions. Vanilla is 0.5")
    public static Double throwStrength = 0.8d;
    @Config(description = "Splash potions will always be 2/3 effective compared to drinkable ones but will also apply the full effect duration when thrown regardless of the distance.")
    public static Boolean streamline = true;

    public static final float STREAMLINE_MULTIPLIER = 0.667f;

    public static boolean areStreamlined() {
        return isEnabled(SplashPotions.class) && streamline;
    }
}
