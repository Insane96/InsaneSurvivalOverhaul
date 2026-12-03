package insane96mcp.insanesurvivaloverhaul.module.hungerhealth;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.HUNGER_HEALTH, description = "Health will not shake if player's max health is below 4")
public class NoHealthShakeWithLowMaxHealth extends Feature {
}
