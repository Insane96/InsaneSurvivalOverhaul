package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@LoadFeature(module = ISOModules.MINING, description = "Breaking a double slab while sneaking only breaks the half you're looking at, in half the time")
public class BreakSlabHalves extends Feature {
	@SubscribeEvent
	public void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (isBreakingHalf(event.getState(), event.getEntity()))
			event.setNewSpeed(event.getNewSpeed() * 2f);
	}

	private static boolean isBreakingHalf(BlockState state, Player player) {
		return isEnabled(BreakSlabHalves.class)
				&& player.isSecondaryUseActive()
				&& state.getBlock() instanceof SlabBlock
				&& state.getValue(SlabBlock.TYPE) == SlabType.DOUBLE;
	}

	/**
	 * Returns the half of the double slab the player is breaking, or the same state if the whole block must be broken.
	 */
	public static BlockState getStateToBreak(BlockState state, BlockPos pos, Player player) {
		if (!isBreakingHalf(state, player))
			return state;
		Vec3 eyes = player.getEyePosition();
		Vec3 reach = eyes.add(player.getLookAngle().scale(player.blockInteractionRange() + 1d));
		BlockHitResult hitResult = Shapes.block().clip(eyes, reach, pos);
		//The rotation on the server can be a bit late, so the player may not be looking at the block yet
		double y = hitResult == null ? eyes.y : hitResult.getLocation().y;
		return state.setValue(SlabBlock.TYPE, y - pos.getY() < 0.5d ? SlabType.BOTTOM : SlabType.TOP);
	}

	/**
	 * If the broken state is only a half of the double slab still in the level, leaves the other one in place.
	 * Returns false if the block must be removed as usual.
	 */
	public static boolean leaveOtherHalf(BlockState brokenState, Level level, BlockPos pos) {
		if (!(brokenState.getBlock() instanceof SlabBlock)
				|| brokenState.getValue(SlabBlock.TYPE) == SlabType.DOUBLE)
			return false;
		BlockState state = level.getBlockState(pos);
		if (!state.is(brokenState.getBlock())
				|| state.getValue(SlabBlock.TYPE) != SlabType.DOUBLE)
			return false;
		SlabType otherHalf = brokenState.getValue(SlabBlock.TYPE) == SlabType.TOP ? SlabType.BOTTOM : SlabType.TOP;
		return level.setBlock(pos, state.setValue(SlabBlock.TYPE, otherHalf), Block.UPDATE_ALL_IMMEDIATE);
	}
}
