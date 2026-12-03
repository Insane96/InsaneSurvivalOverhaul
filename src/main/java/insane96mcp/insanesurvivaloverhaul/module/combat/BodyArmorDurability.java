package insane96mcp.insanesurvivaloverhaul.module.combat;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;

@LoadFeature(module = ISOModules.COMBAT, description = "Armor worn on the body by mobs (e.g. Horse Armor) loses durability when the mob is hurt, like the player's armor. In vanilla only Wolf Armor does. Only affects body armor that has durability, e.g. Horse Armor with the armor rework data pack.")
public class BodyArmorDurability extends Feature {
}
