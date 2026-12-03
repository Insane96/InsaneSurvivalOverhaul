package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.ITEMS, description = "Breaking item particles (e.g. a dyed leather armor breaking) are tinted like the item.")
public class ColoredCrackParticles extends Feature {
}
