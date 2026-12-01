package insane96mcp.insanesurvivaloverhaul.module.farming.plantsgrowth;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;
import net.neoforged.neoforge.event.level.block.CropGrowEvent;

@LoadFeature(module = ISOModules.FARMING, description = "Slower Plants (non-crops) growing. Plants properties are controlled via data packs")
public class PlantsGrowth extends Feature {
	@Config
	public static Boolean hugeMushroomsOnMyceliumOnly = true;
	@Config(min = 0, description = "If != 1, cave vines will grow this slower above sea level or if they can see the sky light. This is multiplied to the plant_growth_modifiers multipliers")
	public static Double caveVinesUnderground = 3d;
	@SubscribeEvent
	public void onCropGrowEvent(CropGrowEvent.Pre event) {
		if (!this.isEnabled())
			return;
		double multiplier = getGrowthMultiplier(event.getState(), (Level) event.getLevel(), event.getPos());
		//The event is fired on the position the vine grows into, so the block above is the vine's head
		if (caveVinesUnderground != 1 && event.getLevel().getBlockState(event.getPos().above()).is(BlockTags.CAVE_VINES)) {
            //noinspection deprecation
            if (event.getPos().getY() >= event.getLevel().getSeaLevel()
					|| event.getLevel().getBrightness(LightLayer.SKY, event.getPos()) > 0)
				multiplier *= caveVinesUnderground;
		}

		if (!shouldGrow(multiplier, event.getLevel().getRandom()))
			event.setResult(CropGrowEvent.Pre.Result.DO_NOT_GROW);
	}

	/**
	 * Returns the product of the plant_growth_modifiers multipliers matching the plant.
	 * &gt;= 1 means 1 in this chance to grow, 0 means the plant doesn't grow, values between 0 and 1 have no effect
	 */
	public static double getGrowthMultiplier(BlockState state, Level level, BlockPos pos) {
		double multiplier = 1d;
		for (PlantGrowthMultiplier plantGrowthMultiplier : PlantsGrowthReloadListener.GROWTH_MULTIPLIERS) {
			multiplier *= plantGrowthMultiplier.getMultiplier(state, level, pos);
		}
		return multiplier;
	}

	public static boolean shouldGrow(double multiplier, RandomSource random) {
		if (multiplier == 0d)
			return false;
		if (multiplier == 1d)
			return true;
		return random.nextDouble() <= 1d / multiplier;
	}

	/**
	 * Used by plants that don't fire CropGrowEvent (e.g. saplings) to check if they can grow on a random tick
	 */
	public static boolean canPlantGrow(BlockState state, Level level, BlockPos pos, RandomSource random) {
		if (!Feature.isEnabled(PlantsGrowth.class))
			return true;
		return shouldGrow(getGrowthMultiplier(state, level, pos), random);
	}

	@SubscribeEvent
	public void onMushroomGrow(BlockGrowFeatureEvent event) {
		if (!this.isEnabled()
				|| !hugeMushroomsOnMyceliumOnly
				|| event.getFeature() == null)
			return;

		if ((event.getFeature().is(TreeFeatures.HUGE_BROWN_MUSHROOM) || event.getFeature().is(TreeFeatures.HUGE_RED_MUSHROOM)) && !event.getLevel().getBlockState(event.getPos().below()).is(Blocks.MYCELIUM))
			event.setCanceled(true);
	}

	@SubscribeEvent
	public void onMushroomGrow(BonemealEvent event) {
		if (!this.isEnabled()
				|| !hugeMushroomsOnMyceliumOnly
				|| (!event.getState().is(Blocks.BROWN_MUSHROOM) && !event.getState().is(Blocks.RED_MUSHROOM)))
			return;

		if (!event.getLevel().getBlockState(event.getPos().below()).is(Blocks.MYCELIUM))
			event.setCanceled(true);
	}
}
