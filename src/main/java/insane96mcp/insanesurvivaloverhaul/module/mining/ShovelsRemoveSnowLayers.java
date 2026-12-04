package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@LoadFeature(module = ISOModules.MINING, description = "Using a shovel on snow layers removes one layer, dropping its Snowball and consuming 1 durability")
public class ShovelsRemoveSnowLayers extends Feature {
	/**
	 * Removes a layer of snow at a time. Runs on both sides, the client only swings the arm.
	 * Low priority so that broken shovels are stopped by Unvanishable Items first.
	 */
	@SubscribeEvent(priority = EventPriority.LOW)
	public void onUseShovelOnSnow(PlayerInteractEvent.RightClickBlock event) {
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		Player player = event.getEntity();
		ItemStack shovel = event.getItemStack();
		if (!(state.getBlock() instanceof SnowLayerBlock)
				|| !this.isEnabled()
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
		//Last, as the stack is empty if the shovel breaks
		shovel.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
	}
}
