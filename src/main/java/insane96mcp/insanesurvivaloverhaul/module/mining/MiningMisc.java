package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@LoadFeature(module = ISOModules.MINING, description = "Various mining changes")
public class MiningMisc extends Feature {
	@Config(name = "Faster slabs, stairs and walls", description = "Makes slabs, stairs and walls take less time to break")
	public static Boolean fastSlabsStairsWalls = true;
	@Config(description = "In vanilla there's a 5 tick delay (0.25 secs) between breaking blocks (non-instantly broken in survival). The tick delay is reduced by 1 tick every 2.5 mining speed against the broken block (efficiency, haste, etc. included). Doesn't apply to creative.")
	public static Boolean miningSpeedBasedDestroyDelay = true;
	@Config(min = 0, max = 10, description = "Delay in ticks between breaking blocks in creative. Vanilla is 5.")
	public static Integer creativeDestroyDelay = 2;
	@Config(description = "Breaking a double slab while sneaking only breaks the half you're looking at, in half the time")
	public static Boolean sneakToBreakHalfOfDoubleSlabs = true;
	@Config(description = "Using a shovel on snow layers removes one layer, dropping its Snowball. Doesn't consume durability")
	public static Boolean shovelsRemoveSnowLayers = true;

	@Override
	public void readConfig(ModConfigEvent event) {
		super.readConfig(event);
		/*if (ModList.get().isLoaded("caverns_and_chasms") && cavernsChasmsIntegration) {
			CCConfig.COMMON.chainmailArmorIncreasesDamage.set(false);
			CCConfig.COMMON.goldenArmorIncreasesSpeed.set(false);
			CCConfig.COMMON.creeperExplosionNerf.set(false);
		}*/
	}

	@SubscribeEvent
	public void onBreak(PlayerEvent.BreakSpeed event) {
		if (!this.isEnabled())
			return;

		if (isBreakingSlabHalf(event.getState(), event.getEntity()))
			event.setNewSpeed(event.getNewSpeed() * 2f);

		if (!fastSlabsStairsWalls)
			return;

		if (event.getState().getBlock() instanceof SlabBlock && (event.getState().getValue(SlabBlock.TYPE) == SlabType.TOP || event.getState().getValue(SlabBlock.TYPE) == SlabType.BOTTOM))
			event.setNewSpeed(event.getNewSpeed() * 2f);
		if (event.getState().getBlock() instanceof StairBlock)
			event.setNewSpeed(event.getNewSpeed() * 1.3333333f);
		if (event.getState().getBlock() instanceof WallBlock)
			event.setNewSpeed(event.getNewSpeed() * 1.5f);
	}

	/**
	 * Removes a layer of snow at a time. Runs on both sides, the client only swings the arm.
	 */
	@SubscribeEvent
	public void onUseShovelOnSnow(PlayerInteractEvent.RightClickBlock event) {
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		Player player = event.getEntity();
		ItemStack shovel = event.getItemStack();
		if (!(state.getBlock() instanceof SnowLayerBlock)
				|| !this.isEnabled()
				|| !shovelsRemoveSnowLayers
				|| !shovel.canPerformAction(ItemAbilities.SHOVEL_DIG)
				|| event.getFace() == null
				|| !player.mayUseItemAt(pos, event.getFace(), shovel))
			return;

		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
		if (level.isClientSide)
			return;

		int layers = state.getValue(SnowLayerBlock.LAYERS);
		boolean removed = layers > 1
				? level.setBlock(pos, state.setValue(SnowLayerBlock.LAYERS, layers - 1), Block.UPDATE_ALL)
				: level.removeBlock(pos, false);
		//Never drop anything if the layer is still there
		if (!removed)
			return;
		level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
		level.gameEvent(player, layers > 1 ? GameEvent.BLOCK_CHANGE : GameEvent.BLOCK_DESTROY, pos);
		//Drops what a single layer would
		if (!player.hasInfiniteMaterials())
			Block.dropResources(state.setValue(SnowLayerBlock.LAYERS, 1), level, pos, null, player, shovel);
		player.awardStat(Stats.ITEM_USED.get(shovel.getItem()));
	}

	private static boolean isBreakingSlabHalf(BlockState state, Player player) {
		return isEnabled(MiningMisc.class)
				&& sneakToBreakHalfOfDoubleSlabs
				&& player.isSecondaryUseActive()
				&& state.getBlock() instanceof SlabBlock
				&& state.getValue(SlabBlock.TYPE) == SlabType.DOUBLE;
	}

	/**
	 * Returns the half of the double slab the player is breaking, or the same state if the whole block must be broken.
	 */
	public static BlockState getStateToBreak(BlockState state, BlockPos pos, Player player) {
		if (!isBreakingSlabHalf(state, player))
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
	public static boolean leaveOtherSlabHalf(BlockState brokenState, Level level, BlockPos pos) {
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

	/**
	 * Returns the delay before starting to break the next block, based on the mining speed against the block just broken.
	 */
	public static int destroyDelay(Player player, BlockState state) {
		if (!isEnabled(MiningMisc.class)
				|| !miningSpeedBasedDestroyDelay)
			return 5;
		float delay = 5f - (int) (player.getDestroySpeed(state) / 2.5f);
		return (int) Math.max(delay, 1);
	}

	public static int creativeDestroyDelay() {
		if (!isEnabled(MiningMisc.class))
			return 5;
		return creativeDestroyDelay;
	}
}
