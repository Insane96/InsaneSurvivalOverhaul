package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@LoadFeature(module = ISOModules.MISC, description = "Various Nerfs")
public class Nerfs extends Feature {
	public static final DeferredHolder<SoundEvent, SoundEvent> FALL_FROM_MOUNT = ISORegistries.SOUND_EVENTS.register("fall_from_mount", () -> SoundEvent.createVariableRangeEvent(InsaneSO.id("fall_from_mount")));
	@Config(description = "If true, Iron golems will only drop Iron when killed by the player.")
	public static Boolean ironFromGolemsRequiresPlayer = true;
	@Config(description = "If true, renderDebugInfo is enabled by default. Requires a world restart.")
	public static Boolean noCoordinates = true;
	@Config(description = "If true, maxEntityCramming game rule is set to 6 from 24")
	public static Boolean reducedMobCramming = true;

	@Config(description = "Fixes several piston physics exploits like TNT duping. (If quark is present this is disabled)")
	public static Boolean removePistonPhysicsExploit = true;

	@Config(min = 0, max = 1, description = "When an entity is hit and on a mount they have this chance to fall")
	public static Double fallFromMountChance = 0.2d;
	@Config(description = "If true, only players are affected by 'Fall from mount chance'")
	public static Boolean fallFromMountPlayerOnly = true;

	@Config(min = 0, name = "Prone mining speed multiplier", description = "When prone your mining speed is multiplied by this")
	public static Double proneMiningSpeedMultiplier = 0.5d;

	@Config(min = 0, description = "Thrown Ender Pearls break after this many seconds, or when the chunk they're in is unloaded, so they can't be stored to teleport later (e.g. in bubble columns). Set to 0 to disable")
	public static Integer enderPearlLifespan = 30;

	public static boolean isPistonPhysicsExploitEnabled() {
		return isEnabled(Nerfs.class) && removePistonPhysicsExploit && !ModList.get().isLoaded("quark");
	}

	@SubscribeEvent
	public void onLivingDrop(LivingDropsEvent event) {
		if (!this.isEnabled())
			return;

		if (ironFromGolemsRequiresPlayer && event.getEntity() instanceof IronGolem && !(event.getSource().getEntity() instanceof Player))
			event.getDrops().removeIf(itemEntity -> itemEntity.getItem().is(Items.IRON_INGOT));
	}

	@SubscribeEvent
	public void onEnderPearlTick(EntityTickEvent.Pre event) {
		if (!(event.getEntity() instanceof ThrownEnderpearl enderPearl)
				|| !(enderPearl.level() instanceof ServerLevel level)
				|| !this.isEnabled()
				|| enderPearlLifespan == 0
				|| enderPearl.tickCount < enderPearlLifespan * 20)
			return;

		level.sendParticles(ParticleTypes.PORTAL, enderPearl.getX(), enderPearl.getY(), enderPearl.getZ(), 32, 0d, 0.5d, 0d, 1d);
		enderPearl.discard();
		event.setCanceled(true);
	}

	/**
	 * The time Ender Pearls have been flying for is not saved, so the ones loaded back with the chunk are removed
	 */
	@SubscribeEvent
	public void onEnderPearlLoad(EntityJoinLevelEvent event) {
		if (!event.loadedFromDisk()
				|| event.getLevel().isClientSide
				|| !(event.getEntity() instanceof ThrownEnderpearl)
				|| !this.isEnabled()
				|| enderPearlLifespan == 0)
			return;

		event.setCanceled(true);
	}

	@SubscribeEvent
	public void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (!this.isEnabled()
				|| proneMiningSpeedMultiplier == 0
				|| event.getEntity().getPose() != Pose.SWIMMING)
			return;

		event.setNewSpeed(event.getNewSpeed() * proneMiningSpeedMultiplier.floatValue());
	}

	@SubscribeEvent
	public void onPlayerHit(LivingDamageEvent.Pre event) {
		if (!this.isEnabled()
				|| !event.getEntity().isPassenger()
				|| !(event.getSource().getEntity() instanceof LivingEntity)
				|| event.getEntity().level().isClientSide
				|| fallFromMountChance == 0)
			return;

		if (fallFromMountPlayerOnly && !(event.getEntity() instanceof Player))
			return;

		if (event.getEntity().getRandom().nextFloat() < fallFromMountChance) {
			event.getEntity().stopRiding();
			event.getEntity().level().playSound(null, event.getEntity(), FALL_FROM_MOUNT.get(), event.getEntity().getSoundSource(), 1f, 0.5f);
		}
	}

	@SubscribeEvent
	public void onServerStarted(ServerStartedEvent event) {
		if (!this.isEnabled())
			return;

		if (noCoordinates && FMLLoader.isProduction())
			event.getServer().getGameRules().getRule(GameRules.RULE_REDUCEDDEBUGINFO).set(true, event.getServer());
		if (reducedMobCramming)
			event.getServer().getGameRules().getRule(GameRules.RULE_MAX_ENTITY_CRAMMING).set(6, event.getServer());
	}
}