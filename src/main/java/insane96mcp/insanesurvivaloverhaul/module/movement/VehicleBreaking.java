package insane96mcp.insanesurvivaloverhaul.module.movement;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.MOVEMENT, description = "Changes how much damage vehicles (boats, minecarts, ...) require to be broken")
public class VehicleBreaking extends Feature {
    @Config(min = 0, description = "How much damage vehicles require to be broken, vanilla is 4")
    public static Integer damageRequired = 2;
}
