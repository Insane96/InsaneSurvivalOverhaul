package insane96mcp.insanesurvivaloverhaul.module.movement.minecarts;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.SimpleBlockWithItem;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.common.world.chunk.TicketController;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@LoadFeature(module = ISOModules.MOVEMENT)
public class Minecarts extends Feature {

	public static final SimpleBlockWithItem GOLDEN_POWERED_RAIL = SimpleBlockWithItem.register("golden_powered_rail", () -> new ISOPoweredRail(BlockBehaviour.Properties.ofFullCopy(Blocks.POWERED_RAIL), 1f, 0.18f));
	public static final SimpleBlockWithItem COPPER_POWERED_RAIL = SimpleBlockWithItem.register("copper_powered_rail", () -> new ISOPoweredRail(BlockBehaviour.Properties.ofFullCopy(Blocks.POWERED_RAIL).sound(SoundType.COPPER), 0.4f, 0.05f));

	/**
	 * Vanilla's max speed. Minecarts moving more than ~0.5 blocks at once hit the blocks holding up the next rail of a
	 * slope, going back, or the walls around curves, or skip the rail after a curve.
	 */
	private static final double MAX_STEP_LENGTH = 0.4d;

	/**
	 * In vanilla, coal burns for 1600 ticks in furnaces and for 3600 in Furnace Minecarts.
	 */
	private static final double FURNACE_MINECART_FUEL_MULTIPLIER = 3600d / 1600d;
	/**
	 * Enough for a Lava Bucket even with the increased burn time of the Misc Tweaks data pack. Vanilla is 32000.
	 */
	private static final int FURNACE_MINECART_MAX_FUEL = 144000;

	@Config(description = "If true, moving minecarts with entities in them and moving chest minecarts will force load chunks, allowing them to travel in unloaded chunks. Chunks are released as soon as the minecart stops, so a minecart stopped in an unloaded chunk won't move until that chunk is loaded again.")
	public static Boolean entityAndChestMinecartsForceLoadChunks = true;
	@Config(description = "If true, all minecarts move on rails at the same speed, whether they're empty, carrying an entity or containing items. In vanilla, minecarts with an entity move 25% slower but lose much less speed over time. Furnace Minecarts are not affected.")
	public static Boolean uniformSpeed = true;
	@Config(min = 0d, max = 1d, description = "How much speed minecarts keep each tick on rails, if 'Uniform speed' is enabled. Higher = they travel farther without powered rails. Vanilla is 0.997 with an entity, 0.96 when empty and from 0.98 (full) to 0.995 (empty) for Chest and Hopper Minecarts.")
	public static Double uniformSpeedRetention = 0.997d;
	@Config(description = "If true, Furnace Minecarts accept everything that burns in a Furnace, instead of only Coal and Charcoal, and can hold more fuel. The better the fuel, the longer it lasts. Has no effect with Railcraft Reborn, which already makes them accept any fuel.")
	public static Boolean furnaceMinecartsAcceptAnyFuel = true;
	@Config(description = "If true, using Shears on a Chest, Furnace, Hopper or TNT Minecart drops the block, leaving an empty Minecart on the rails. Chest and Hopper Minecarts also drop their content. Doesn't work on primed TNT Minecarts.")
	public static Boolean shearsRemoveBlocks = true;

	/**
	 * Tickets are owned by the minecart's UUID, so they never interfere with vanilla's forced chunks (e.g. /forceload).
	 * NeoForge saves them, but the tracking map below is in memory only, so all of them are removed when the level loads.
	 */
	private static final TicketController TICKET_CONTROLLER = new TicketController(InsaneSO.id("minecarts"),
			(level, ticketHelper) -> new ArrayList<>(ticketHelper.getEntityTickets().keySet()).forEach(ticketHelper::removeAllTickets));

	/**
	 * Tracks minecarts that are currently keeping a chunk force-loaded, and the chunk they're forcing.
	 */
	private static final Map<ResourceKey<Level>, Map<UUID, Long>> forcingMinecarts = new HashMap<>();

	public static void registerTicketControllers(RegisterTicketControllersEvent event) {
		event.register(TICKET_CONTROLLER);
	}

	/**
	 * Furnace Minecarts are excluded as they have their own push and speed cap.
	 */
	public static boolean hasUniformSpeed(AbstractMinecart minecart) {
		return Feature.isEnabled(Minecarts.class)
				&& uniformSpeed
				&& !(minecart instanceof MinecartFurnace);
	}

	/**
	 * Returns for how many ticks the item fuels Furnace Minecarts, 0 if it's not a fuel. Coal and Charcoal always last as in vanilla.
	 */
	public static int getFurnaceMinecartFuel(ItemStack stack, boolean isVanillaFuel, int vanillaTicks) {
		if (isVanillaFuel)
			return vanillaTicks;
		if (!Feature.isEnabled(Minecarts.class)
				|| !furnaceMinecartsAcceptAnyFuel)
			return 0;
		return (int) (stack.getBurnTime(null) * FURNACE_MINECART_FUEL_MULTIPLIER);
	}

	/**
	 * An empty Furnace Minecart always accepts the fuel, even if it lasts longer than the limit (e.g. from other mods).
	 */
	public static int getFurnaceMinecartMaxFuel(int original, int fuelTicks) {
		if (!Feature.isEnabled(Minecarts.class)
				|| !furnaceMinecartsAcceptAnyFuel)
			return original;
		return Math.max(FURNACE_MINECART_MAX_FUEL, fuelTicks);
	}

	/**
	 * In how many steps the movement on rails in a single tick must be split, so that none is longer than {@link #MAX_STEP_LENGTH}.
	 */
	public static int getMovementSteps(AbstractMinecart minecart) {
		if (!Feature.isEnabled(Minecarts.class))
			return 1;
		double speed = Math.min(minecart.getDeltaMovement().horizontalDistance(), minecart.getCurrentCartSpeedCapOnRail());
		return Math.max(1, Mth.ceil(speed / MAX_STEP_LENGTH));
	}

	private boolean qualifies(AbstractMinecart minecart) {
		return this.isEnabled()
				&& entityAndChestMinecartsForceLoadChunks
				&& minecart.getDeltaMovement().lengthSqr() > 1.0E-4
				&& (minecart.getFirstPassenger() != null || minecart instanceof AbstractMinecartContainer);
	}

	/**
	 * After the minecart ticks (moves), force the chunk it is now in if it qualifies, releasing the previous one.
	 * Tickets are only changed when the minecart changes chunk or stops qualifying.
	 */
	@SubscribeEvent
	public void onMinecartTickPost(EntityTickEvent.Post event) {
		if (!(event.getEntity().level() instanceof ServerLevel serverLevel)
				|| !(event.getEntity() instanceof AbstractMinecart minecart))
			return;

		Map<UUID, Long> dimMap = forcingMinecarts.computeIfAbsent(serverLevel.dimension(), k -> new HashMap<>());
		Long forcedChunk = dimMap.get(minecart.getUUID());
		if (!qualifies(minecart)) {
			if (forcedChunk != null) {
				unforceChunk(serverLevel, minecart, forcedChunk);
				dimMap.remove(minecart.getUUID());
			}
			return;
		}

		ChunkPos chunk = minecart.chunkPosition();
		if (forcedChunk != null && forcedChunk == chunk.toLong())
			return;
		if (forcedChunk != null)
			unforceChunk(serverLevel, minecart, forcedChunk);
		TICKET_CONTROLLER.forceChunk(serverLevel, minecart, chunk.x, chunk.z, true, true);
		dimMap.put(minecart.getUUID(), chunk.toLong());
	}

	/**
	 * When a minecart leaves the level (removed/killed/dimension change/unloaded), unforce the chunk it was forcing.
	 */
	@SubscribeEvent
	public void onMinecartLeaveLevel(EntityLeaveLevelEvent event) {
		if (!(event.getLevel() instanceof ServerLevel serverLevel)
				|| !(event.getEntity() instanceof AbstractMinecart minecart))
			return;

		Map<UUID, Long> dimMap = forcingMinecarts.get(serverLevel.dimension());
		if (dimMap == null)
			return;

		Long forcedChunk = dimMap.remove(minecart.getUUID());
		if (forcedChunk != null)
			unforceChunk(serverLevel, minecart, forcedChunk);
	}

	/**
	 * Shears used on a Chest, Furnace, Hopper or TNT Minecart drop its block (and content) and replace it with an empty Minecart.
	 */
	@SubscribeEvent
	public void onUseShearsOnMinecart(PlayerInteractEvent.EntityInteract event) {
		if (!this.isEnabled()
				|| !shearsRemoveBlocks
				|| !(event.getTarget() instanceof AbstractMinecart minecart)
				|| !minecart.isAlive()
				|| (minecart instanceof MinecartTNT tntMinecart && tntMinecart.isPrimed()))
			return;
		ItemStack shears = event.getItemStack();
		Item block = getRemovableBlock(minecart);
		if (block == null
				|| !shears.canPerformAction(ItemAbilities.SHEARS_REMOVE_ARMOR))
			return;

		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));
		if (!(event.getLevel() instanceof ServerLevel level))
			return;

		Player player = event.getEntity();
		if (minecart instanceof AbstractMinecartContainer container) {
			container.unpackChestVehicleLootTable(player);
			Containers.dropContents(level, minecart, container);
			PiglinAi.angerNearbyPiglins(player, true);
		}
		minecart.spawnAtLocation(block);
		minecart.playSound(SoundEvents.SHEEP_SHEAR, 1f, 1f);
		minecart.gameEvent(GameEvent.SHEAR, player);
		shears.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));

		Minecart emptyMinecart = new Minecart(level, minecart.getX(), minecart.getY(), minecart.getZ());
		emptyMinecart.setYRot(minecart.getYRot());
		emptyMinecart.setXRot(minecart.getXRot());
		emptyMinecart.setDeltaMovement(minecart.getDeltaMovement());
		emptyMinecart.setCustomName(minecart.getCustomName());
		emptyMinecart.setCustomNameVisible(minecart.isCustomNameVisible());
		minecart.discard();
		level.addFreshEntity(emptyMinecart);
	}

	/**
	 * Returns the block dropped by shearing the minecart, null if it can't be sheared. Only vanilla minecarts, as other
	 * mods' minecarts might extend them.
	 */
	@Nullable
	private static Item getRemovableBlock(AbstractMinecart minecart) {
		EntityType<?> type = minecart.getType();
		if (type == EntityType.CHEST_MINECART)
			return Items.CHEST;
		if (type == EntityType.FURNACE_MINECART)
			return Items.FURNACE;
		if (type == EntityType.HOPPER_MINECART)
			return Items.HOPPER;
		if (type == EntityType.TNT_MINECART)
			return Items.TNT;
		return null;
	}

	private static void unforceChunk(ServerLevel level, AbstractMinecart minecart, long chunk) {
		TICKET_CONTROLLER.forceChunk(level, minecart, ChunkPos.getX(chunk), ChunkPos.getZ(chunk), false, true);
	}

	/**
	 * When a level unloads, clear its tracking map (chunks are gone with the level).
	 */
	@SubscribeEvent
	public void onLevelUnload(LevelEvent.Unload event) {
		if (!(event.getLevel() instanceof ServerLevel serverLevel))
			return;
		forcingMinecarts.remove(serverLevel.dimension());
	}
}
