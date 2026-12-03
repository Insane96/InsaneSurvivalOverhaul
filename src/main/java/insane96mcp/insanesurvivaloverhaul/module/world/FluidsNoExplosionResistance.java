package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.WORLD, name = "[EXPERIMENTAL] Fluids no explosion resistance", description = "Water and lava will have 0 explosion resistance allowing waterlogged block to be destroyed by explosions")
public class FluidsNoExplosionResistance extends Feature {
}
