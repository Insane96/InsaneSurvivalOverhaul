package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.MOBS, description = "Instead of dealing magic and melee damage, guardians now only deal magic damage equal to their attack_damage attribute")
public class GuardianMagicDamage extends Feature {
}
