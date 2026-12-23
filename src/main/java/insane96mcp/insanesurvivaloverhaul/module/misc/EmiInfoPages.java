package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

/**
 * Toggle checked by {@code ISOEmiPlugin}: when disabled, none of ISO's EMI info pages are shown, both the ones
 * registered by code and the static ones in {@code assets/emi/recipe/additions/}.
 */
@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, name = "EMI info pages", description = "EMI shows info pages about the mod's items, blocks and mechanics. Disable to hide all of them. Changes apply when joining a world or reloading resources (F3+T).")
public class EmiInfoPages extends Feature {
}
