package insane96mcp.insanesurvivaloverhaul.module.movement.minecarts;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.MOVEMENT, description = "Changes to rails")
public class Rails extends Feature {
	public static final TagKey<Item> IGNORE_ITEMS = ISOItemTagsProvider.create("rail_placement_ignore");
	public static final TagKey<Block> IGNORE_BLOCKS = ISOBlockTagsProvider.create("rail_placement_ignore");

	public static final String TOO_FAR_LANG = "insanesurvivaloverhaul.rail_placement.too_far";

	/**
	 * Heights checked in each column, relative to the last rail of the line. Going up comes first, so that on stairs the
	 * rail is placed on the higher step: vanilla then turns the previous rail into a slope.
	 */
	private static final int[] HEIGHTS = {1, 0, -1};

	@Config(description = "If true, using a rail on another rail places it at the end of the line, in the direction you're looking, like Scaffolding. Sneak to place rails as in vanilla.")
	public static Boolean extendLine = true;
	@Config(min = 1, max = 64, description = "How far, in blocks from the clicked rail, the end of the line can be with 'Extend line'.")
	public static Integer extendLineRange = 12;

	public static boolean canExtendLine() {
		return Feature.isEnabled(Rails.class)
				&& extendLine;
	}

	/**
	 * Runs on both sides: the client predicts the placement, the server does it.
	 * Not sneaking, the feature always takes over the click, so a rail is never placed next to the clicked one as in vanilla.
	 */
	@SubscribeEvent
	public void onRightClickRail(PlayerInteractEvent.RightClickBlock event) {
		Player player = event.getEntity();
		ItemStack stack = event.getItemStack();
		if (!this.isEnabled()
				|| !extendLine
				|| player.isSecondaryUseActive()
				|| !(stack.getItem() instanceof BlockItem blockItem)
				|| !(blockItem.getBlock() instanceof BaseRailBlock)
				|| stack.is(IGNORE_ITEMS))
			return;
		Level level = event.getLevel();
		BlockState clickedState = level.getBlockState(event.getPos());
		if (!isRail(clickedState))
			return;

		event.setCanceled(true);
		event.setCancellationResult(this.extendLine(level, player, event.getHand(), stack, blockItem, event.getPos()));
	}

	/**
	 * Follows the line of rails in the direction the player is looking, then places the rail right after its last one.
	 */
	private InteractionResult extendLine(Level level, Player player, InteractionHand hand, ItemStack stack, BlockItem blockItem, BlockPos clickedPos) {
		Direction direction = player.getDirection();
		BlockPos lastRail = clickedPos;
		for (int i = 0; i < extendLineRange; i++) {
			BlockPos column = lastRail.relative(direction);
			BlockPos nextRail = findRail(level, column);
			if (nextRail != null) {
				lastRail = nextRail;
				continue;
			}
			BlockPlaceContext context = findPlacement(level, player, hand, stack, blockItem, column);
			if (context == null)
				return InteractionResult.FAIL;
			return blockItem.place(context);
		}
		//Only the server sends the message, the client would show it a second time
		if (!level.isClientSide)
			player.displayClientMessage(Component.translatable(TOO_FAR_LANG), true);
		return InteractionResult.FAIL;
	}

	/**
	 * Returns the position of the rail continuing the line in this column, if any.
	 */
	@Nullable
	private static BlockPos findRail(Level level, BlockPos column) {
		for (int height : HEIGHTS) {
			BlockPos pos = column.above(height);
			if (isRail(level.getBlockState(pos)))
				return pos;
		}
		return null;
	}

	/**
	 * Returns the context to place the rail in this column, at the highest height where it can be placed, or null if there's none.
	 * Validated with the rail held, as rails from other mods might have different rules.
	 */
	@Nullable
	private static BlockPlaceContext findPlacement(Level level, Player player, InteractionHand hand, ItemStack stack, BlockItem blockItem, BlockPos column) {
		for (int height : HEIGHTS) {
			BlockPos pos = column.above(height);
			//Checked for each position, as it can be up to 'Extend line range' blocks away from the clicked one
			if (!level.mayInteract(player, pos)
					|| !player.mayUseItemAt(pos, Direction.UP, stack))
				continue;
			BlockPlaceContext context = new BlockPlaceContext(player, hand, stack, new BlockHitResult(Vec3.atBottomCenterOf(pos), Direction.UP, pos, false));
			if (!level.getBlockState(pos).canBeReplaced(context))
				continue;
			BlockState placementState = blockItem.getBlock().getStateForPlacement(context);
			if (placementState != null && placementState.canSurvive(level, pos))
				return context;
		}
		return null;
	}

	private static boolean isRail(BlockState state) {
		return state.getBlock() instanceof BaseRailBlock
				&& !state.is(IGNORE_BLOCKS);
	}
}
