package insane96mcp.insanesurvivaloverhaul.module.combat;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.COMBAT, description = "Tools no longer take 2 damage when used to hurt entities, but only 1")
public class ToolAttackDurability extends Feature {
}
