package insane96mcp.insanesurvivaloverhaul.module.combat;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.COMBAT, description = "The crosshair's 'ready to attack' indicator is shown based on whether the held item actually has bonus attack damage, instead of vanilla's attack-speed threshold (which never shows it for weapons faster than 4 attacks/sec, e.g. some Daggers).")
public class AttackIndicatorBasedOnDamage extends Feature {
}
