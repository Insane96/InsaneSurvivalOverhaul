package insane96mcp.insanesurvivaloverhaul.module.effects.portaloverlaywithnausea;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.EFFECTS, description = "The Nether Portal overlay is rendered even when you have Nausea.")
public class PortalOverlayWithNausea extends Feature {
}
