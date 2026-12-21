package insane96mcp.insanesurvivaloverhaul.module.animals;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.modifier.Modifier;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.BabyEntitySpawnEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import javax.annotation.Nullable;

@LoadFeature(module = ISOModules.ANIMALS, description = "Slower breeding, breeding can fail, twins, and animals that fall in love on their own. Configurable via livestock data.")
public class Breeding extends Feature {
	public static final TagKey<EntityType<?>> PREVENT_BREEDING = TagKey.create(Registries.ENTITY_TYPE, InsaneSO.id("prevent_breeding"));
	/** Same range used by vanilla BreedGoal to find a partner */
	private static final double AUTO_BREED_PARTNER_RANGE = 8d;

	@Config(description = "If true, animals will no longer be able to be bred manually. Only animals in insanesurvivaloverhaul:prevent_breeding will be affected by this.")
	public static Boolean preventBreeding = true;
	@Config(description = "If true, mobs can randomly fall in love and possibly breed")
	public static Boolean autoBreed = true;
	@Config(min = 0, description = "Blocks around the animal in which animals of any type are counted to reduce and stop auto breeding.")
	public static Double autoBreedCrowdRange = 16d;
	@Config(min = 1, description = "Number of animals (of any type) in the area (itself included) above which the auto breed chance starts decreasing linearly.")
	public static Integer autoBreedCrowdStart = 10;
	@Config(min = 1, description = "Number of animals (of any type) in the area (itself included) at which auto breeding stops. If not higher than the start value, auto breeding stops abruptly at this value, without decreasing first.")
	public static Integer autoBreedCrowdMax = 16;

	@SubscribeEvent
	public void onLivingTick(EntityTickEvent.Pre event) {
		if (!this.isEnabled()
				|| event.getEntity().level().isClientSide
				|| !(event.getEntity() instanceof AgeableMob mob))
			return;

		slowdownBreeding(mob);
		tryAutoBreed(mob);
	}

	public static void slowdownBreeding(AgeableMob mob) {
		int growingAge = mob.getAge();
		if (growingAge <= 0)
			return;

		float chanceToSlowDown = Modifier.applyModifiers(0f, LivestockData.getModifiers(mob, data -> data.breedingCooldownModifiers), mob.level(), mob.blockPosition(), mob);
		if (chanceToSlowDown <= 1d)
			return;

		double chance = 1d / chanceToSlowDown;
		if (mob.getRandom().nextFloat() > chance)
			mob.setAge(growingAge + 1);
	}

	public static void tryAutoBreed(AgeableMob mob) {
		if (!autoBreed
				|| !(mob instanceof Animal animal)
				|| !animal.canFallInLove()
				|| animal.getAge() != 0)
			return;

		if ((animal.tickCount + animal.getId()) % 600 != 0)
			return;
		int crowd = animal.level().getEntities(animal, animal.getBoundingBox().inflate(autoBreedCrowdRange), entity -> entity instanceof Animal).size() + 1;
		if (crowd >= autoBreedCrowdMax)
			return;
		float chance = getAutoBreedChance(animal);
		if (crowd > autoBreedCrowdStart)
			chance *= (float) (autoBreedCrowdMax - crowd) / (autoBreedCrowdMax - autoBreedCrowdStart);
		if (chance <= 0d || animal.getRandom().nextFloat() >= chance)
			return;
		animal.setInLove(null);
		Animal partner = findAutoBreedPartner(animal);
		if (partner != null)
			partner.setInLove(null);
	}

	public static float getAutoBreedChance(Animal animal) {
		return Modifier.applyModifiers(0f, LivestockData.getModifiers(animal, data -> data.autoBreedChanceModifiers), animal.level(), animal.blockPosition(), animal);
	}

	/**
	 * Returns the closest animal, within breeding range, that the (already in love) animal can mate with, that can fall in love and has a positive auto breed chance (e.g. not unfed elders), or null if there's none.
	 * Without it two animals would have to fall in love on their own within the same 30 seconds, making auto breeding scale quadratically with the number of animals.
	 * Uses {@link Animal#canMate(Animal)} instead of checking the same type, so that cross-breeding (e.g. horse + donkey) and mate requirements (e.g. tamed horses) are respected.
	 */
	@Nullable
	public static Animal findAutoBreedPartner(Animal animal) {
		Animal closest = null;
		double closestDistance = Double.MAX_VALUE;
		for (Animal partner : animal.level().getEntitiesOfClass(Animal.class, animal.getBoundingBox().inflate(AUTO_BREED_PARTNER_RANGE), entity -> entity != animal)) {
			double distance = animal.distanceToSqr(partner);
			if (distance > AUTO_BREED_PARTNER_RANGE * AUTO_BREED_PARTNER_RANGE
					|| distance >= closestDistance
					|| !partner.canFallInLove()
					|| partner.getAge() != 0
					|| !canMateIfInLove(animal, partner)
					|| getAutoBreedChance(partner) <= 0f)
				continue;
			closest = partner;
			closestDistance = distance;
		}
		return closest;
	}

	/**
	 * Checks {@link Animal#canMate(Animal)} as if the partner was in love, since vanilla requires both animals to be in love.
	 * The love time is set directly (instead of {@link Animal#setInLove}) to not broadcast the heart particles, and restored afterwards.
	 */
	private static boolean canMateIfInLove(Animal animal, Animal partner) {
		int inLoveTime = partner.getInLoveTime();
		partner.setInLoveTime(600);
		boolean canMate = animal.canMate(partner);
		partner.setInLoveTime(inLoveTime);
		return canMate;
	}

	@SubscribeEvent
	public void onBreed(BabyEntitySpawnEvent event) {
		if (event.isCanceled()
				|| !this.isEnabled()
				|| !(event.getParentA() instanceof Animal parentA))
			return;

		if (failBreeding(event, parentA))
			return;
		twins(event, parentA);
	}

	private boolean failBreeding(BabyEntitySpawnEvent event, Animal parentA) {
		if (!shouldBreedingFail(parentA))
			return false;
		event.setCanceled(true);
		return true;
	}

	/**
	 * Rolls the breeding fail chance (from the livestock data) of the animal. Also used for animals that don't fire {@link BabyEntitySpawnEvent} (e.g. Turtles)
	 */
	public static boolean shouldBreedingFail(Animal parentA) {
		float failChance = Modifier.applyModifiers(0f, LivestockData.getModifiers(parentA, data -> data.breedingFailChanceModifiers), parentA.level(), parentA.blockPosition(), parentA);
		if (failChance <= 0)
			return false;
		return failChance >= 1f || parentA.getRandom().nextFloat() < failChance;
	}

	private void twins(BabyEntitySpawnEvent event, Animal parentA) {
		float twinsChance = Modifier.applyModifiers(0f, LivestockData.getModifiers(parentA, data -> data.twinsChanceModifiers), parentA.level(), parentA.blockPosition(), parentA);

		if (event.getChild() == null
				|| !(event.getParentB() instanceof Animal parentB)
				|| parentA.getRandom().nextFloat() >= twinsChance)
			return;

		//Spawned manually instead of with spawnChildFromBreeding, so BabyEntitySpawnEvent isn't fired again, and stats, advancements and xp aren't given twice
		ServerLevel level = (ServerLevel) parentA.level();
		AgeableMob twin = parentA.getBreedOffspring(level, parentB);
		if (twin == null)
			return;
		twin.setBaby(true);
		twin.moveTo(parentA.getX(), parentA.getY(), parentA.getZ(), 0.0F, 0.0F);
		level.addFreshEntityWithPassengers(twin);
	}

	public static boolean isBreedingDisabled(Animal animal) {
		return isBreedingDisabled(animal.getType());
	}

	public static boolean isBreedingDisabled(EntityType<?> entityType) {
		return Feature.isEnabled(Breeding.class) && preventBreeding && entityType.is(PREVENT_BREEDING);
	}

	public static double getRandomXWithin(LivingEntity entity, double delta) {
		return getRandomValueInWidth(entity, delta) + entity.getX();
	}

	public static double getRandomZWithin(LivingEntity entity, double delta) {
		return getRandomValueInWidth(entity, delta) + entity.getZ();
	}

	public static double getRandomValueInWidth(LivingEntity entity, double delta) {
		return Mth.nextDouble(entity.getRandom(), -entity.getBbWidth() - delta, entity.getBbWidth() + delta);
	}
}
