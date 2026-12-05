package insane96mcp.insanesurvivaloverhaul.module.movement;

import insane96mcp.runeenchanting.runes.DoubleJumpRune;

/**
 * Rune Enchanting integration: players climbing a ledge are treated like on ladders by Double Jump, so they can't double jump and their double jumps are reset.
 * Only loaded if Rune Enchanting is installed.
 */
public class LedgeClimbingRuneEnchanting {
	public static void init() {
		DoubleJumpRune.registerClimbingCondition(player -> !Double.isNaN(((ILedgeClimber) player).insanesurvivaloverhaul$getLedgeTopY()));
	}
}
