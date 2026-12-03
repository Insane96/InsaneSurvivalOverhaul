package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MINING, description = "The outline around blocks will be red if the tool in hand will make drops not ... drop.")
public class RedOutlineWithWrongTool extends Feature {
}
