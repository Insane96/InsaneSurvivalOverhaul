package insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness;

import com.mojang.serialization.Codec;
import insane96mcp.insanelib.core.JsonFeature;
import insane96mcp.insanelib.core.ModNBTData;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.core.feature.config.MinMaxConfig;
import insane96mcp.insanelib.data.ObjTag;
import insane96mcp.insanelib.event.PlayerExhaustionEvent;
import insane96mcp.insanelib.util.MathHelper;
import insane96mcp.insanelib.world.effect.ILMobEffect;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.LivingEntityAccessor;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.MobAccessor;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.ServerLevelAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.module.world.thunderstorms.Thunderstorms;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerSpawnPhantomsEvent;
import net.neoforged.neoforge.event.level.SleepFinishedTimeEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@LoadFeature(module = ISOModules.SLEEP, description = "Prevents sleeping if the player is not tired. Tiredness is gained by gaining exhaustion. Allows you to sleep during daytime if too tired. Energy Boost Items are controlled via json in this feature's folder")
public class Tiredness extends JsonFeature {
	/**
	 * Where tiredness was saved before being moved to {@link #TIREDNESS}. Used only to migrate old data.
	 */
	public static ResourceLocation LEGACY_NBT_TAG;

	/**
	 * Synced only to the player itself
	 */
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<Float>> TIREDNESS =
			ISORegistries.ATTACHMENT_TYPES.register("tiredness", () -> AttachmentType.builder(() -> 0f)
					.serialize(Codec.FLOAT, tiredness -> tiredness > 0f)
					.sync((holder, player) -> holder == player, ByteBufCodecs.FLOAT)
					.build());

	/**
	 * Marks the phantoms spawned by tiredness
	 */
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> TIREDNESS_PHANTOM =
			ISORegistries.ATTACHMENT_TYPES.register("tiredness_phantom", () -> AttachmentType.builder(() -> false)
					.serialize(Codec.BOOL, tirednessPhantom -> tirednessPhantom)
					.build());

	public static final DeferredHolder<MobEffect, MobEffect> TIRED = ISORegistries.MOB_EFFECTS.register("tired", () -> new TirednessEffect(MobEffectCategory.HARMFUL, 0x818894)
			.addAttributeModifier(Attributes.MOVEMENT_SPEED, InsaneSO.id("tiredness/effect"), -0.02F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
			.addAttributeModifier(Attributes.ATTACK_SPEED, InsaneSO.id("tiredness/effect"), -0.02F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
	public static final DeferredHolder<MobEffect, ILMobEffect> ENERGY_BOOST = ISORegistries.MOB_EFFECTS.register("energy_boost", () -> new ILMobEffect(MobEffectCategory.BENEFICIAL, 0x857965));

	public static final String NOT_TIRED = InsaneSO.lang("not_tired");
	public static final String TIRED_ENOUGH = InsaneSO.lang("tired_enough");
	public static final String TOO_TIRED = InsaneSO.lang("too_tired");
	public static final TagKey<Item> ENERGY_BOOST_ITEM_TAG = ISOItemTagsProvider.create("energy_boost");
	public static final TagKey<Block> SLEEPING_BLOCKS = ISOBlockTagsProvider.create("sleeping_blocks");

	public static final List<EnergyBoostItem> ENERGY_BOOST_ITEMS_DEFAULT = new ArrayList<>(List.of(
			new EnergyBoostItem(ObjTag.of("#insanesurvivaloverhaul:energy_boost", Registries.ITEM), 0, 0),
			new EnergyBoostItem(ObjTag.of("farmersdelight:hot_cocoa", Registries.ITEM), 80, 0)
	));
	public static final List<EnergyBoostItem> energyBoostItems = new ArrayList<>();

	@Config(min = 0d, max = 128d, description = "Multiply the tiredness gained by this value. Normally you gain tiredness equal to the exhaustion gained. 'Effective Hunger' doesn't affect the exhaustion gained.")
	public static Double tirednessGainMultiplier = 1d;
	@Config(min = 0d, description = "Tiredness required to get the Tired effect and be able to sleep.")
	public static Double tirednessToEffect = 500d;
	@Config(min = 0d, description = "Every this Tiredness above 'Tiredness for effect' will add a new level of Tired.")
	public static Double tirednessPerLevel = 250d;
	@Config(min = 0d, description = "If the player has energy boost, reduce tiredness by this value (multiplied by the effect level) each tick.")
	public static Double energyBoost$tirednessReduction = 0.025d;
	@Config(min = 0d, description = "By default if omitted in the json, food items will give 1 second of Energy Boost per effectiveness (hunger + saturation) of the food. This multiplies the duration of the effect")
	public static Double energyBoost$durationMultiplier = 5d;
	@Config(description = """
			What to do with tiredness when the player dies.
			RESET resets the tiredness to 0
			KEEP keeps the current tiredness
			SET_AT_EFFECT keeps the current tiredness but if higher than 'Tiredness to effect' it's set to that
			REMOVE_ONE_LEVEL keeps the current tiredness but if higher than 'Tiredness to effect' removes one level of Tired to a minimum of I""")
	public static OnDeath onDeathBehaviour = OnDeath.KEEP;
	@Config(description = "List of mobs (and optional dimension where they should play) that will have their ambience sound played when the player is tired")
	public static List<String> fakeSound$mobs = List.of("minecraft:skeleton,minecraft:overworld", "minecraft:zombie,minecraft:overworld", "minecraft:spider,minecraft:overworld", "minecraft:ghast,minecraft:the_nether", "minecraft:zombified_piglin,minecraft:the_nether");
	public record FakeSoundMob(ObjTag<EntityType<?>> entity, @javax.annotation.Nullable ResourceLocation dimension) {
		boolean matchesDimension(ResourceLocation dim) {
			return this.dimension == null || this.dimension.equals(dim);
		}
	}
	public static List<FakeSoundMob> fakeSoundMobs = new ArrayList<>();
	@Config(min = 0, description = "The cooldown (in ticks) between choosing a mob to play the fake sound. This is reduced with higher Tired effect levels")
	public static MinMaxConfig fakeSound$cooldownBetweenMobs = new MinMaxConfig(12000, 24000);
	@Config(min = 0, description = "How many times will a fake sound of a mob play before going into cooldown")
	public static MinMaxConfig fakeSound$times = new MinMaxConfig(2, 6);
	@Config(description = "Whether fake footstep sounds should also play near the player while a fake mob sound is active")
	public static Boolean fakeSound$steps = true;
	@Config(min = 0, description = "Ticks between fake footstep sounds while a fake mob is active. This is reduced with higher Tired effect levels")
	public static MinMaxConfig fakeSound$stepInterval = new MinMaxConfig(8, 15);
	@Config(min = 0d, description = "Max horizontal distance (in blocks) the fake mob is allowed to wander from the player while playing footsteps")
	public static Double fakeSound$wanderRadius = 16d;
	@Config(description = "Phantoms will no longer spawn based on insomnia, but instead based off tiredness. Each level of Tired above I gives 25% chance to spawn them (always from Tired V), 10% more phantoms and a higher chance for them to be bigger.")
	public static Boolean tiredTiedPhantoms = true;
	@Config(description = "Phantoms spawned by tiredness will only target tired players, more likely the ones with higher levels of Tired. Requires 'Tired Tied Phantoms'.")
	public static Boolean tiredPhantomsTargetTired = true;
    @Config
    public static Boolean allowSleepingEvenWhenNotTired = false;
	@Config(min = 0, description = "Time skipped in ticks on sleep with Tired I. Vanilla day lasts 24000 ticks.")
	public static Integer timeSkippedOnSleep$base = 9000;
	@Config(min = 0, description = "Time skipped in ticks on sleep added with higher levels of Tired. Vanilla day lasts 24000 ticks.")
	public static Integer timeSkippedOnSleep$perLevelPastOne = 3000;
    @Config(description = "If true, sets the playersSleepingPercentage game rule to 1 so tired players can sleep no matter how many players on a server.")
    public static Boolean forceOnePlayerSleep = true;

	@Override
	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
		super.init(module, enabledByDefault, canBeDisabled);
		getJsonConfigs().add(new JsonConfig<>("energy_boost_items.json", energyBoostItems, ENERGY_BOOST_ITEMS_DEFAULT, EnergyBoostItem.LIST_TYPE));
		LEGACY_NBT_TAG = this.createDataKey("tiredness");
	}

	@Override
	public void readConfig(ModConfigEvent event) {
		super.readConfig(event);
		fakeSoundMobs = fakeSound$mobs.stream().map(line -> {
			String[] parts = line.split(",");
			ObjTag<EntityType<?>> entity = ObjTag.of(parts[0].trim(), Registries.ENTITY_TYPE);
			ResourceLocation dimension = parts.length > 1 ? ResourceLocation.parse(parts[1].trim()) : null;
			return new FakeSoundMob(entity, dimension);
		}).collect(Collectors.toList());
	}

	@Override
	public String getModConfigFolder() {
		return InsaneSO.CONFIG_FOLDER;
	}

	public enum OnDeath {
		RESET,
		KEEP,
		SET_AT_EFFECT,
		REMOVE_ONE_LEVEL
	}

	@SubscribeEvent
	public void onPlayerTick(PlayerTickEvent.Post event) {
		if (!this.isEnabled()
				|| event.getEntity().level().isClientSide)
			return;

		ServerPlayer serverPlayer = (ServerPlayer) event.getEntity();
		tickEnergyBoostEffect(serverPlayer);
	}

	private static long fakeSoundCooldown = 1200;
	private static long fakeSoundTimesToPlay = 0;
	private static long ambientSoundTime = 0;
	private static long fakeStepCooldown = 0;
	private static Mob mobFakeSound;
	private static BlockPos fakeMobPos;

	@SubscribeEvent
	public void onClientPlayerTick(PlayerTickEvent.Post event) {
		if (!this.isEnabled()
				|| fakeSoundMobs.isEmpty()
				//|| event.player.tickCount % 20 != 13
				|| !event.getEntity().level().isClientSide
				//Only for the local player, not other players ticked on the client
				|| !event.getEntity().isLocalPlayer()
				|| !event.getEntity().hasEffect(TIRED))
			return;

		//Don't keep a fake mob from a previous level (dimension or world change)
		if (mobFakeSound != null && mobFakeSound.level() != event.getEntity().level())
			mobFakeSound = null;

        if (--fakeSoundCooldown > 0)
            return;

		RandomSource random = event.getEntity().getRandom();
		int amplifier = event.getEntity().getEffect(TIRED).getAmplifier() + 1;
		if (mobFakeSound == null) {
			List<FakeSoundMob> filtered = fakeSoundMobs.stream()
					.filter(m -> m.matchesDimension(event.getEntity().level().dimension().location()))
					.toList();
			if (filtered.isEmpty()) {
				resetMobFakeSound(random, amplifier);
				return;
			}
			FakeSoundMob fakeSoundMob = filtered.get(random.nextInt(filtered.size()));
			Holder<EntityType<?>> entityHolder = fakeSoundMob.entity().asHolder();
			if (entityHolder == null) {
				resetMobFakeSound(random, amplifier);
				return;
			}
			Entity entity = entityHolder.value().create(event.getEntity().level());
			if (!(entity instanceof Mob)) {
				InsaneSO.LOGGER.warn("Can't play fake sound, {} is not an instance of Mob", entity);
				resetMobFakeSound(random, amplifier);
				return;
			}
			mobFakeSound = (Mob) entity;
			fakeSoundTimesToPlay = (int) (random.triangle(fakeSound$times.min, fakeSound$times.max + 1));
			fakeMobPos = event.getEntity().blockPosition();
			fakeStepCooldown = fakeSound$stepInterval.getIntRandBetween(random);
		}
		if (mobFakeSound != null && fakeSound$steps && --fakeStepCooldown <= 0) {
			fakeMobPos = wanderFakeMobPos(event.getEntity(), random);
			BlockPos groundPos = fakeMobPos.below();
			SoundType soundType = event.getEntity().level().getBlockState(groundPos).getSoundType(event.getEntity().level(), groundPos, mobFakeSound);
			event.getEntity().level().playSound(event.getEntity(),
					fakeMobPos.getX() + getRandomRange(random),
					fakeMobPos.getY() + getRandomRange(random),
					fakeMobPos.getZ() + getRandomRange(random),
					soundType.getStepSound(),
					mobFakeSound.getSoundSource(),
					soundType.getVolume() * 0.15F,
					soundType.getPitch());
			fakeStepCooldown = (long) (fakeSound$stepInterval.getIntRandBetween(random) * getFakeSoundCooldownMultiplier(amplifier));
		}
		if (mobFakeSound != null && random.nextInt(1000) < ambientSoundTime++) {
			SoundEvent soundEvent = ((MobAccessor)mobFakeSound).ambientSound();
			event.getEntity().level().playSound(event.getEntity(),
					fakeMobPos.getX() + getRandomRange(random),
					fakeMobPos.getY() + getRandomRange(random),
					fakeMobPos.getZ() + getRandomRange(random),
					soundEvent,
					mobFakeSound.getSoundSource(),
					((LivingEntityAccessor)mobFakeSound).soundVolume(),
					((LivingEntityAccessor)mobFakeSound).voicePitch());
			ambientSoundTime = -mobFakeSound.getAmbientSoundInterval();
			fakeSoundTimesToPlay--;
			if (fakeSoundTimesToPlay <= 0)
				resetMobFakeSound(random, amplifier);
		}
	}

	private static BlockPos wanderFakeMobPos(Player player, RandomSource random) {
		int dx = random.nextInt(3) - 1;
		int dz = random.nextInt(3) - 1;
		BlockPos wandered = fakeMobPos.offset(dx, 0, dz);

		BlockPos playerPos = player.blockPosition();
		double distX = wandered.getX() - playerPos.getX();
		double distZ = wandered.getZ() - playerPos.getZ();
		if (distX * distX + distZ * distZ > fakeSound$wanderRadius * fakeSound$wanderRadius) {
			//Too far from the player, step back towards them instead
			dx = Integer.compare(playerPos.getX(), fakeMobPos.getX());
			dz = Integer.compare(playerPos.getZ(), fakeMobPos.getZ());
			wandered = fakeMobPos.offset(dx, 0, dz);
		}

		int groundY = player.level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, wandered.getX(), wandered.getZ());
		return new BlockPos(wandered.getX(), groundY, wandered.getZ());
	}

	private static double getRandomRange(RandomSource random) {
		double randomRange = random.nextFloat() * 24d - 12d;
		if (randomRange > -6 && randomRange < 0)
			randomRange = -6;
		else if (randomRange >= 0 && randomRange < 6)
			randomRange = 0;
		return randomRange;
	}

	private void resetMobFakeSound(RandomSource random, int reduction) {
		fakeSoundTimesToPlay = 0;
		fakeSoundCooldown = (long) (fakeSound$cooldownBetweenMobs.getIntRandBetween(random) * getFakeSoundCooldownMultiplier(reduction));
		fakeStepCooldown = 0;
		mobFakeSound = null;
	}

	/**
	 * -15% cooldown per level of Tired, capped so it never goes to 0 or negative at high levels
	 */
	private static float getFakeSoundCooldownMultiplier(int tiredLevel) {
		return Math.max(0.25f, 1f - 0.15f * tiredLevel);
	}

	private void tickEnergyBoostEffect(ServerPlayer player) {
		if (!player.hasEffect(ENERGY_BOOST))
			return;

		//noinspection ConstantConditions
		int effectLevel = player.getEffect(ENERGY_BOOST).getAmplifier() + 1;
		TirednessHandler.subtract(player, energyBoost$tirednessReduction.floatValue() * effectLevel);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public void onFoodExhaustion(PlayerExhaustionEvent event) {
		if (!isEnabled(Tiredness.class)
				|| event.getEntity().level().isClientSide)
			return;

		ServerPlayer serverPlayer = (ServerPlayer) event.getEntity();
		if (!serverPlayer.gameMode.isSurvival())
			return;

		float tiredness = TirednessHandler.addAndGet(serverPlayer, event.getAmount() * tirednessGainMultiplier.floatValue());
		tryApplyTired(tiredness, serverPlayer, true);
	}

	/**
	 * Applies, changes or removes the Tired effect based on the tiredness.
	 * @param notify whether to tell the player they're starting to feel tired when they had no Tired effect
	 */
	private static void tryApplyTired(float tiredness, ServerPlayer player, boolean notify) {
		int wantedAmplifier = -1;
		if (tiredness >= tirednessToEffect)
			wantedAmplifier = (int) Math.min(Math.floor((tiredness - tirednessToEffect) / tirednessPerLevel), 9);
		if (wantedAmplifier >= 0) {
			int currAmplifier = -1;
			if (player.hasEffect(TIRED)) {
				//noinspection DataFlowIssue
				currAmplifier = player.getEffect(TIRED).getAmplifier();
			}
			if (wantedAmplifier != currAmplifier) {
				//addEffect ignores lower amplifiers when the current effect is infinite, so it must be removed first
				if (wantedAmplifier < currAmplifier)
					player.removeEffect(TIRED);
				player.addEffect(new MobEffectInstance(TIRED, -1, wantedAmplifier, true, false, true));
				if (currAmplifier == -1 && notify)
					player.displayClientMessage(Component.translatable(TIRED_ENOUGH), false);
				//else if (wantedAmplifier == 2)
					//player.displayClientMessage(Component.translatable(TOO_TIRED), false);
			}
		}
		else if (!player.hasEffect(ENERGY_BOOST)) {
			if (player.hasEffect(TIRED))
				player.removeEffect(TIRED);
		}
	}

	@SubscribeEvent
	public void onItemFinishUse(LivingEntityUseItemEvent.Finish event) {
		if (!this.isEnabled()
				|| event.getItem().getItem().getFoodProperties(event.getItem(), null) == null
				|| !(event.getEntity() instanceof Player player))
			return;
		for (EnergyBoostItem energyBoostItem : energyBoostItems) {
			energyBoostItem.tryApply(player, event.getItem());
		}
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public void onTiredBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (!this.isEnabled()
				|| !event.getEntity().hasEffect(TIRED))
			return;

		//noinspection ConstantConditions
		int level = event.getEntity().getEffect(TIRED).getAmplifier() + 1;
		event.setNewSpeed(event.getNewSpeed() * (1 - (level * 0.02f)));
	}

	@SubscribeEvent
	public void notTiredToSleep(CanPlayerSleepEvent event) {
		if (!this.isEnabled())
			return;

		ServerPlayer player = event.getEntity();

		if (!player.hasEffect(TIRED) && !allowSleepingEvenWhenNotTired) {
			event.setProblem(Player.BedSleepingProblem.OTHER_PROBLEM);
			player.displayClientMessage(Component.translatable(NOT_TIRED), true);
        }
		//Only allow sleeping during day, keeping the other vanilla problems (too far, obstructed, monsters nearby, etc.)
		else if (event.getProblem() == Player.BedSleepingProblem.NOT_POSSIBLE_NOW) {
			//Vanilla checks for monsters only at night, so check them here
			event.setProblem(isMonsterPreventingRest(player, event.getPos()) ? Player.BedSleepingProblem.NOT_SAFE : null);
        }
    }

	/**
	 * Same check vanilla does in ServerPlayer#startSleepInBed
	 */
	private static boolean isMonsterPreventingRest(ServerPlayer player, BlockPos bedPos) {
		if (player.isCreative())
			return false;
		Vec3 vec3 = Vec3.atBottomCenterOf(bedPos);
		return !player.level().getEntitiesOfClass(Monster.class,
				new AABB(vec3.x() - 8.0, vec3.y() - 5.0, vec3.z() - 8.0, vec3.x() + 8.0, vec3.y() + 5.0, vec3.z() + 8.0),
				monster -> monster.isPreventingPlayerRest(player)).isEmpty();
	}

	static int timeSkipped;

	//Run after Sleeping Effects
	@SubscribeEvent(priority = EventPriority.LOW)
	public void resetTirednessOnWakeUp(SleepFinishedTimeEvent event) {
		if (!this.isEnabled())
			return;
		AtomicInteger highestTired = new AtomicInteger();
		event.getLevel().players().stream()
				.filter(LivingEntity::isSleeping)
				.filter(player -> player.hasEffect(TIRED))
				.toList().forEach(player -> {
			float tirednessOnWakeUp = TirednessHandler.getOnWakeUp(player);
			if (player.getEffect(TIRED).getAmplifier() > highestTired.get())
				highestTired.set(player.getEffect(TIRED).getAmplifier());
			TirednessHandler.set(player, tirednessOnWakeUp);
			player.removeEffect(TIRED);
		});

		timeSkipped = getTimeSkipped(highestTired.get());
		event.setTimeAddition(event.getLevel().dayTime() + timeSkipped);
		Thunderstorms.onSkipNight(timeSkipped, (ServerLevel) event.getLevel());
	}

	public static int getTimeSkipped(int amplifier) {
		return timeSkippedOnSleep$base + timeSkippedOnSleep$perLevelPastOne * amplifier;
	}

	/**
	 * Whether the sleep status message should be shown in singleplayer too, to show the hours skipped
	 */
	public static boolean shouldAnnounceSkippedHours() {
		return isEnabled(Tiredness.class)
				&& TirednessCommon.skippingHoursResourcePack;
	}

	/**
	 * Adds the hours that will be skipped (based on the highest Tired level of the sleeping players, as in {@link #resetTirednessOnWakeUp}) as argument of the "sleep.skipping_night" message.
	 * The vanilla translation ignores it, the Skipping Hours resource pack shows it.
	 */
	public static MutableComponent getSkippingNightMessage(ServerLevel level, MutableComponent original) {
		if (!isEnabled(Tiredness.class))
			return original;
		//noinspection DataFlowIssue
		int highestTired = level.players().stream()
				.filter(LivingEntity::isSleeping)
				.filter(player -> player.hasEffect(TIRED))
				.mapToInt(player -> player.getEffect(TIRED).getAmplifier())
				.max()
				.orElse(0);
		float hours = getTimeSkipped(highestTired) / 1000f;
		return Component.translatable("sleep.skipping_night", ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(hours));
	}

	public static boolean onSleepFinished(ServerLevel level, boolean original) {
		if (!Feature.isEnabled(Tiredness.class))
			return original;

		int rainTime = ((ServerLevelAccessor)level).getServerLevelData().getRainTime();
		int thunderTime = ((ServerLevelAccessor)level).getServerLevelData().getThunderTime();
		int clearWeatherTime = ((ServerLevelAccessor)level).getServerLevelData().getClearWeatherTime();
		if (rainTime > 0)
			((ServerLevelAccessor) level).getServerLevelData().setRainTime(Math.max(rainTime - timeSkipped, 1));
		if (thunderTime > 0)
			((ServerLevelAccessor) level).getServerLevelData().setThunderTime(Math.max(thunderTime - timeSkipped, 1));
		if (clearWeatherTime > 0)
			((ServerLevelAccessor) level).getServerLevelData().setClearWeatherTime(Math.max(clearWeatherTime - timeSkipped, 1));
		//Return false to cancel the vanilla method of resetting the weather
		return false;
	}

	@SubscribeEvent
	public void allowSleepAtDay(CanContinueSleepingEvent event) {
		if (!(event.getEntity() instanceof Player player) || !canSleepDuringDay(player))
			return;
		event.setContinueSleeping(true);
	}

	@SuppressWarnings("BooleanMethodIsAlwaysInverted")
	public static boolean canSleepDuringDay(Player player) {
		return isEnabled(Tiredness.class)
				&& (player.hasEffect(TIRED) || allowSleepingEvenWhenNotTired);
	}

	@SubscribeEvent
	public void onServerStarted(ServerStartedEvent event) {
		if (!this.isEnabled()
                || !forceOnePlayerSleep)
			return;

		event.getServer().getGameRules().getRule(GameRules.RULE_PLAYERS_SLEEPING_PERCENTAGE).set(1, event.getServer());
	}

	@SubscribeEvent
	public void onPhantomTryToSpawn(PlayerSpawnPhantomsEvent event) {
		if (!this.isEnabled()
				|| !tiredTiedPhantoms)
			return;
		Player player = event.getEntity();
		if (player.getEffect(TIRED) == null) {
			event.setResult(PlayerSpawnPhantomsEvent.Result.DENY);
			return;
		}
		Level level = player.level();
		//noinspection DataFlowIssue
		int amplifier = player.getEffect(TIRED).getAmplifier();
		//Only summon them at Tired II+
		if (amplifier < 1
				|| !level.dimensionType().hasSkyLight()
				|| !level.canSeeSky(player.blockPosition())) {
			event.setResult(PlayerSpawnPhantomsEvent.Result.DENY);
			return;
		}
		//25% chance per level above Tired I, always from Tired V
		if (level.random.nextDouble() >= 0.25d * amplifier) {
			event.setResult(PlayerSpawnPhantomsEvent.Result.DENY);
			return;
		}
		//+10% phantoms per level above Tired I
		int phantomsToSpawn = MathHelper.getAmountWithDecimalChance(level.getRandom(), event.getPhantomsToSpawn() * (1f + 0.1f * amplifier));
		event.setPhantomsToSpawn(phantomsToSpawn);
		event.setResult(PlayerSpawnPhantomsEvent.Result.ALLOW);
	}

	/**
	 * Makes the phantom spawned by tiredness bigger: 25% chance at Tired II (+5% per level above) to gain a size, rolled again after each size gained
	 */
	public static void growTirednessPhantom(Phantom phantom, Player player) {
		if (!phantom.getData(TIREDNESS_PHANTOM)
				|| !player.hasEffect(TIRED))
			return;
		//noinspection DataFlowIssue
		int amplifier = player.getEffect(TIRED).getAmplifier();
		if (amplifier < 1)
			return;
		double chance = 0.25d + 0.05d * (amplifier - 1);
		int size = 0;
		while (phantom.getRandom().nextDouble() < chance)
			size++;
		phantom.setPhantomSize(size);
	}

	/**
	 * Marks the phantom as spawned by tiredness
	 */
	public static void markTirednessPhantom(Entity phantom) {
		if (phantom == null
				|| !Feature.isEnabled(Tiredness.class)
				|| !tiredTiedPhantoms)
			return;
		phantom.setData(TIREDNESS_PHANTOM, true);
	}

	/**
	 * Whether the phantom was spawned by tiredness and must target only tired players
	 */
	public static boolean shouldTargetOnlyTired(Phantom phantom) {
		return Feature.isEnabled(Tiredness.class)
				&& tiredTiedPhantoms
				&& tiredPhantomsTargetTired
				&& phantom.getData(TIREDNESS_PHANTOM);
	}

	/**
	 * Removes the non-tired players and randomly orders the others, weighted by their Tired level, so higher levels are more likely to be first
	 */
	public static void sortPhantomTargets(List<Player> players, RandomSource random) {
		players.removeIf(player -> !player.hasEffect(TIRED));
		//Weighted random order (Efraimidis-Spirakis): the higher the key, the earlier the player
		Map<Player, Double> keys = new HashMap<>();
		for (Player player : players) {
			//noinspection DataFlowIssue
			keys.put(player, Math.pow(random.nextDouble(), 1d / (player.getEffect(TIRED).getAmplifier() + 1)));
		}
		players.sort(Comparator.<Player>comparingDouble(keys::get).reversed());
	}

	@SubscribeEvent
	public void onPlayerRespawn(PlayerEvent.Clone event) {
		if (!this.isEnabled()
			|| !event.isWasDeath())
			return;

		float tiredness = TirednessHandler.get(event.getOriginal());
		switch (onDeathBehaviour) {
			case RESET -> tiredness = 0;
			case KEEP -> { }
			case SET_AT_EFFECT -> {
				if (tiredness > tirednessToEffect.floatValue())
					tiredness = tirednessToEffect.floatValue();
			}
			case REMOVE_ONE_LEVEL -> {
				if (tiredness > tirednessToEffect) {
					tiredness -= tirednessPerLevel;
					if (tiredness < tirednessToEffect)
						tiredness = tirednessToEffect.floatValue();
				}
			}
		}

		TirednessHandler.set(event.getEntity(), tiredness);
	}

	/**
	 * Gives back the Tired effect lost on death if the tiredness kept is still high enough, without the "start feeling tired" message
	 */
	@SubscribeEvent
	public void reapplyTiredOnRespawn(PlayerEvent.PlayerRespawnEvent event) {
		if (!this.isEnabled()
				|| event.isEndConquered()
				|| !(event.getEntity() instanceof ServerPlayer serverPlayer))
			return;

		tryApplyTired(TirednessHandler.get(serverPlayer), serverPlayer, false);
	}

	/**
	 * Moves the tiredness saved in ModNBTData by older versions to the attachment
	 */
	@SubscribeEvent
	public void migrateLegacyTiredness(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide()
				|| !(event.getEntity() instanceof Player player)
				|| !ModNBTData.contains(player, LEGACY_NBT_TAG))
			return;

		TirednessHandler.set(player, ModNBTData.get(player, LEGACY_NBT_TAG, Float.class));
		ModNBTData.remove(player, LEGACY_NBT_TAG);
	}
}