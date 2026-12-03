package insane96mcp.insanesurvivaloverhaul.module.movement;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.util.MCUtils;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@LoadFeature(module = ISOModules.MOVEMENT, description = "When players have a step height higher than vanilla, ledges higher than vanilla's step height are climbed slowly instead of being stepped up instantly. Ledges can also be grabbed in mid-air, so jumping lets players climb higher ones.")
public class LedgeClimbing extends Feature {
	public static final ResourceLocation STEP_HEIGHT_BONUS_ID = InsaneSO.id("ledge_climbing_step_height_bonus");

	@Config(min = 0d, max = 10d, description = "Step height added to players, letting them climb ledges up to 0.6 + this blocks high, measured from their feet (so a jump adds ~1.25 blocks). Players need to rejoin the world to apply changes.")
	public static Double playerStepHeightBonus = 0.5d;
	@Config(min = 0d, max = 10d, description = "Step ups higher than this are climbed instead of being instant. Vanilla step height is 0.6.")
	public static Double maxInstantStepHeight = 0.6d;
	@Config(min = 0d, max = 5d, description = "Upward speed applied while climbing a ledge when walking, before gravity and air drag (0.4 climbs ~0.31 blocks per tick). Vanilla ladders use 0.2 (~0.12 blocks per tick). Scales with the player's movement speed, so it's faster when sprinting and slower when sneaking or slowed down, but never slower than ladders.")
	public static Double climbSpeed = 0.4d;

	/**
	 * Vanilla's input multiplier applied to the movement input of living entities ({@link LivingEntity#aiStep})
	 */
	private static final double WALKING_INPUT = 0.98d;
	/**
	 * Vanilla's upward speed when climbing ladders ({@link LivingEntity#handleRelativeFrictionAndCalculateMovement}), used as the minimum climb speed
	 */
	private static final double LADDER_CLIMB_SPEED = 0.2d;

	/**
	 * If the entity should climb a ledge of the given height instead of stepping it up instantly
	 */
	public static boolean shouldClimb(Entity entity, double stepHeight) {
		return isEnabled(LedgeClimbing.class)
				&& stepHeight > maxInstantStepHeight + 1.0E-5d
				&& canClimb(entity);
	}

	/**
	 * If the entity is in a state where ledge climbing applies. Fluids, flying, gliding and riding keep vanilla behaviour.
	 */
	public static boolean canClimb(Entity entity) {
		return entity instanceof Player player
				&& !player.getAbilities().flying
				&& !player.isFallFlying()
				&& !player.isPassenger()
				&& !player.isInWater()
				&& !player.isInLava();
	}

	/**
	 * If the entity, while in mid-air, can grab the ledges within its step height.
	 * Only when not moving up, so jumps that clear the ledge on their own are not changed, and only when the fall is still safe,
	 * as climbing resets the fall distance and would negate any fall damage. Climbable blocks keep their own behaviour.
	 */
	public static boolean canGrabInAir(Entity entity, Vec3 movement) {
		return isEnabled(LedgeClimbing.class)
				&& movement.y <= 0d
				&& canClimb(entity)
				&& entity instanceof Player player
				&& player.maxUpStep() > maxInstantStepHeight + 1.0E-5d
				&& !player.onClimbable()
				&& player.fallDistance <= player.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
	}

	/**
	 * Returns {@link #climbSpeed} scaled by how fast the entity is moving compared to walking: the movement speed attribute
	 * compared to its base value (sprinting, effects, slowdowns, ...) and the movement input compared to walking (sneaking, using items, ...).
	 * Never goes below the ladder climb speed (or {@link #climbSpeed} if lower), so slow entities can still climb.
	 */
	public static double getClimbSpeed(LivingEntity entity, Vec3 input) {
		double baseSpeed = entity.getAttributeBaseValue(Attributes.MOVEMENT_SPEED);
		double speedRatio = baseSpeed <= 0d ? 1d : entity.getSpeed() / baseSpeed;
		double inputRatio = Math.min(input.horizontalDistance() / WALKING_INPUT, 1d);
		return Math.max(climbSpeed * speedRatio * inputRatio, Math.min(climbSpeed, LADDER_CLIMB_SPEED));
	}

	@SubscribeEvent
	public void onPlayerJoinLevel(EntityJoinLevelEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer player))
			return;

		//Removed first so config changes are applied
		MCUtils.removeModifier(player, Attributes.STEP_HEIGHT, STEP_HEIGHT_BONUS_ID);
		if (!this.isEnabled()
				|| playerStepHeightBonus <= 0d)
			return;
		MCUtils.applyModifier(player, Attributes.STEP_HEIGHT, STEP_HEIGHT_BONUS_ID, playerStepHeightBonus, AttributeModifier.Operation.ADD_VALUE, false);
	}
}
