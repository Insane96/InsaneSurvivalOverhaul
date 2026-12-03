package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

@LoadFeature(module = ISOModules.MINING, description = "Changes the delay between breaking blocks")
public class BlockBreakDelay extends Feature {
	@Config(description = "In vanilla there's a 5 tick delay (0.25 secs) between breaking blocks (non-instantly broken in survival). The tick delay is reduced by 1 tick every 2.5 mining speed against the broken block (efficiency, haste, etc. included). Doesn't apply to creative.")
	public static Boolean miningSpeedBased = true;
	@Config(min = 0, max = 10, description = "Delay in ticks between breaking blocks in creative. Vanilla is 5.")
	public static Integer creativeDelay = 2;

	/**
	 * Returns the delay before starting to break the next block, based on the mining speed against the block just broken.
	 */
	public static int getDelay(Player player, BlockState state) {
		if (!isEnabled(BlockBreakDelay.class)
				|| !miningSpeedBased)
			return 5;
		float delay = 5f - (int) (player.getDestroySpeed(state) / 2.5f);
		return (int) Math.max(delay, 1);
	}

	public static int getCreativeDelay() {
		if (!isEnabled(BlockBreakDelay.class))
			return 5;
		return creativeDelay;
	}
}
