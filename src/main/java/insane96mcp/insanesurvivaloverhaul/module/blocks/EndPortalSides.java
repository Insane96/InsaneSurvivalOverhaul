package insane96mcp.insanesurvivaloverhaul.module.blocks;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.BLOCKS, description = "End Portal blocks render their sides when exposed, instead of only the top and bottom faces.")
public class EndPortalSides extends Feature {
}
