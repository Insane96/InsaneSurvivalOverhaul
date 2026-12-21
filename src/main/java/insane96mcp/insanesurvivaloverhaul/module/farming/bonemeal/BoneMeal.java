package insane96mcp.insanesurvivaloverhaul.module.farming.bonemeal;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.core.feature.config.MinMaxConfig;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.criterion.MakeRichFarmlandTrigger;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.SpreadingSnowyDirtBlockAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.module.mining.blockdefinition.BlockDefinition;
import insane96mcp.insanesurvivaloverhaul.module.mining.blockdefinition.BlockDefinitionReloadListener;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import insane96mcp.insanesurvivaloverhaul.setup.SimpleBlockWithItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

@LoadFeature(module = ISOModules.FARMING, description = "Increase uses for bone meal and nerf its use on some plants")
public class BoneMeal extends Feature {

    public static final SimpleBlockWithItem RICH_FARMLAND = SimpleBlockWithItem.register("rich_farmland", () -> new RichFarmlandBlock(BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).randomTicks().strength(0.6F).sound(SoundType.GRAVEL).isViewBlocking((state, blockGetter, pos) -> true).isSuffocating((state, blockGetter, pos) -> true)));
    public static final Supplier<MakeRichFarmlandTrigger> MAKE_RICH_FARMLAND =
            ISORegistries.registerTrigger("make_rich_farmland", MakeRichFarmlandTrigger::new);

    public static final TagKey<Item> ITEM_BLACKLIST = ISOItemTagsProvider.create("bone_meal_blacklist");
    public static final TagKey<Block> BLOCK_BLACKLIST = ISOBlockTagsProvider.create("bone_meal_blacklist");

    @Config(description = "Bone meal used on Farmland (or crouch right clicked on crops) transforms it into Rich Farmland.")
    public static Boolean richFarmland$enable = false;
    @Config(min = 1, description = "How many extra random ticks does Rich Farmland give to the crop sitting on top?")
    public static Integer richFarmland$extraTicks = 4;
    @Config(min = 0d, max = 1d, description = "Chance for a Rich farmland to decay back to farmland")
    public static Double richFarmland$chanceToDecay = 0.35d;
    @Config(description = "Prevents bone meal from working on crops and will just create rich farmland on right-click")
    public static Boolean richFarmland$disableBoneMeal = true;

    @Config(min = 0, max = 25, description = "How many stages will bone meal make stuff grow?")
    public static MinMaxConfig stageGrowth = new MinMaxConfig(1);

    @Config(min = 0, description = "Vanilla is 20")
    public static Integer composterTimeToProduce = 50;

    @Config(description = "If true, you can bone meal dirt that's near a grass block (or below tall grass) to get grass block.")
    public static Boolean boneMealDirtToGrass = true;

    @Config(min = 0, description = "How many stages will cactus and sugar canes grow with one bone meal. Set to 0 to disable.")
    public static MinMaxConfig boneMealCanesAndCactus = new MinMaxConfig(1, 4);

    @SubscribeEvent
    public void onBoneMeal(BonemealEvent event) {
        if (event.isCanceled()
                || !this.isEnabled()
                || event.getStack().is(ITEM_BLACKLIST)
                || event.getState().is(BLOCK_BLACKLIST))
            return;

        if (event.getLevel().isClientSide) {
            predictOnClient(event);
            return;
        }

        tryMakeRichFarmland(event);
        if (event.isCanceled())
            return;
        tryConsumeWithFail(event);
        if (event.isCanceled())
            return;
        applyNerfedBoneMeal(event);

        if (!event.isCanceled()) {
            tryBoneMealDirt(event, event.getLevel(), event.getState(), event.getPos());
            tryBoneMealCanesAndCactus(event, event.getLevel(), event.getState(), event.getPos());
        }
    }

    /**
     * Tells the client if the server will use the bone meal on blocks that vanilla doesn't consider valid targets, so the client swings the hand by itself.
     * Must follow the same order as the server
     */
    private static void predictOnClient(BonemealEvent event) {
        if (getFarmlandToEnrich(event) != null)
            event.setSuccessful(true);
        else if (isPreventedByRichFarmland(event))
            event.setCanceled(true);
        else if (canTurnDirtToGrass(event.getLevel(), event.getState(), event.getPos())
                || canGrowCaneOrCactus(event.getLevel(), event.getState(), event.getPos()))
            event.setSuccessful(true);
    }

    public static int composterTimeToProduce(int original) {
        return Feature.isEnabled(BoneMeal.class) ? BoneMeal.composterTimeToProduce : original;
    }

    /**
     * Returns the position of the farmland that the bone meal will turn into rich farmland, or null if it won't
     */
    @Nullable
    private static BlockPos getFarmlandToEnrich(BonemealEvent event) {
        if (!richFarmland$enable)
            return null;
        if (event.getState().is(Blocks.FARMLAND))
            return event.getPos();
        if (event.getLevel().getBlockState(event.getPos().below()).is(Blocks.FARMLAND) && (event.getPlayer() != null && event.getPlayer().isCrouching() || richFarmland$disableBoneMeal))
            return event.getPos().below();
        return null;
    }

    private static boolean isPreventedByRichFarmland(BonemealEvent event) {
        return richFarmland$enable
                && richFarmland$disableBoneMeal
                && event.getLevel().getBlockState(event.getPos().below()).is(RICH_FARMLAND.block().get());
    }

    private void tryMakeRichFarmland(BonemealEvent event) {
        BlockPos farmlandPos = getFarmlandToEnrich(event);
        if (farmlandPos != null) {
            event.getLevel().setBlockAndUpdate(farmlandPos, RICH_FARMLAND.block().get().defaultBlockState().setValue(FarmBlock.MOISTURE, event.getLevel().getBlockState(farmlandPos).getValue(FarmBlock.MOISTURE)));
            if (event.getPlayer() != null)
                MAKE_RICH_FARMLAND.get().trigger((ServerPlayer) event.getPlayer());
            event.getStack().shrink(1);
            event.setSuccessful(true);
        }
        else if (isPreventedByRichFarmland(event))
            event.setCanceled(true);
    }

    private void tryConsumeWithFail(BonemealEvent event) {
        //Don't waste bone meal on blocks that can't grow
        if (!event.isValidBonemealTarget()
                && !canTurnDirtToGrass(event.getLevel(), event.getState(), event.getPos())
                && !canGrowCaneOrCactus(event.getLevel(), event.getState(), event.getPos()))
            return;
        Optional<IntegerProperty> oAgeProperty = getAgeProperty(event.getState());
        if (oAgeProperty.isPresent()) {
            int age = event.getState().getValue(oAgeProperty.get());
            int maxAge = AGE_PROPERTIES.get(oAgeProperty.get());
            if (age == maxAge)
                return;
        }
        failFromBlockDefinitions(event);
    }

    private void failFromBlockDefinitions(BonemealEvent event) {
        for (BlockDefinition blockDefinition : BlockDefinitionReloadListener.DEFINITIONS) {
            if (!blockDefinition.matches(event.getState())
                    || blockDefinition.boneMealFailChance == null)
                continue;
            if (event.getLevel().random.nextFloat() < blockDefinition.boneMealFailChance) {
                event.getStack().shrink(1);
                event.setSuccessful(true);
                return;
            }
        }
    }

    private void applyNerfedBoneMeal(BonemealEvent event) {
        BlockState state = event.getState();
        //Only blocks that can be bone mealed in vanilla (e.g. not Nether Wart)
        if (state.getBlock() instanceof BushBlock
                && state.getBlock() instanceof BonemealableBlock bonemealableBlock
                && bonemealableBlock.isValidBonemealTarget(event.getLevel(), event.getPos(), state)) {
            if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
                growDoubleCrop(event, state);
                return;
            }
            Optional<IntegerProperty> oAgeProperty = getAgeProperty(state);
            if (oAgeProperty.isEmpty()) {
                InsaneSO.LOGGER.debug("No vanilla age property found for state {}}", state);
                return;
            }
            int age = state.getValue(oAgeProperty.get());
            int maxAge = AGE_PROPERTIES.get(oAgeProperty.get());
            if (age == maxAge)
                return;

            age = Mth.clamp(age + stageGrowth.getIntRandBetween(event.getLevel().random), 0, maxAge);
            BlockState newState = state.setValue(oAgeProperty.get(), age);
            event.getLevel().setBlockAndUpdate(event.getPos(), newState);
            //Like vanilla, try to grow the fruit when the stem is fully grown. Must be done on the new state, as the old one would just increase the age
            if (state.getBlock() instanceof StemBlock && age == maxAge)
                newState.randomTick((ServerLevel) event.getLevel(), event.getPos(), event.getLevel().random);
            event.getStack().shrink(1);
            event.setSuccessful(true);
        }
    }

    /**
     * True while {@link #growDoubleCrop} is growing a crop, so that {@link #getDoubleCropAgeIncrease} only changes ISO's bone meal
     */
    private static boolean growingDoubleCrop = false;

    /**
     * Double block crops (e.g. Supplementaries' Flax) place the upper half in their own growth code, so setting the age would never grow it.
     * Crops are grown by their own code, with the age increase changed by {@link #getDoubleCropAgeIncrease}, while other blocks (e.g. Pitcher Crop) are left to vanilla
     */
    private static void growDoubleCrop(BonemealEvent event, BlockState state) {
        if (!(state.getBlock() instanceof CropBlock cropBlock))
            return;
        growingDoubleCrop = true;
        try {
            cropBlock.performBonemeal((ServerLevel) event.getLevel(), event.getLevel().random, event.getPos(), state);
        }
        finally {
            growingDoubleCrop = false;
        }
        event.getStack().shrink(1);
        event.setSuccessful(true);
    }

    public static int getDoubleCropAgeIncrease(int original, Level level) {
        if (!growingDoubleCrop)
            return original;
        return stageGrowth.getIntRandBetween(level.random);
    }

    /**
     * Returns true if the block is dirt below tall grass or near a grass block
     */
    private static boolean canTurnDirtToGrass(Level level, BlockState state, BlockPos pos) {
		//noinspection ConstantValue
		if (!boneMealDirtToGrass
                || !state.is(Blocks.DIRT)
                || !SpreadingSnowyDirtBlockAccessor.callCanBeGrass(state, level, pos))
            return false;

        if (level.getBlockState(pos.above()).is(ISOBlockTagsProvider.TALL_GRASS))
            return true;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 3; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dy == 0 && dz == 0)
                        continue;
                    if (level.getBlockState(pos.offset(dx, dy, dz)).is(Blocks.GRASS_BLOCK))
                        return true;
                }
            }
        }
        return false;
    }

    private void tryBoneMealDirt(BonemealEvent event, Level level, BlockState state, BlockPos pos) {
        if (!canTurnDirtToGrass(level, state, pos))
            return;
        level.setBlockAndUpdate(pos, Blocks.GRASS_BLOCK.defaultBlockState());
        event.getStack().shrink(1);
        event.setSuccessful(true);
    }

    /**
     * Returns true if the block is the top of a sugar cane or cactus that has space to grow and is not at max height
     */
    private static boolean canGrowCaneOrCactus(Level level, BlockState state, BlockPos pos) {
        if (boneMealCanesAndCactus.max <= 0)
            return false;
        if (!state.is(Blocks.SUGAR_CANE) && !state.is(Blocks.CACTUS))
            return false;
        if (!level.isEmptyBlock(pos.above()))
            return false;
        int height = 1;
        while (level.getBlockState(pos.below(height)).is(Blocks.SUGAR_CANE) || level.getBlockState(pos.below(height)).is(Blocks.CACTUS)) {
            height++;
        }
        return height < 3;
    }

    private void tryBoneMealCanesAndCactus(BonemealEvent event, Level level, BlockState state, BlockPos pos) {
        if (!canGrowCaneOrCactus(level, state, pos))
            return;

        IntegerProperty ageProperty = state.is(Blocks.SUGAR_CANE) ? SugarCaneBlock.AGE : CactusBlock.AGE;
        int age = state.getValue(ageProperty) + boneMealCanesAndCactus.getIntRandBetween(level.random);
        if (age >= 15) {
            level.setBlockAndUpdate(pos.above(), state.getBlock().defaultBlockState());
            level.setBlock(pos, state.setValue(ageProperty, age - 15), 4);
        }
        else {
            level.setBlock(pos, state.setValue(ageProperty, age), 4);
        }
        event.getStack().shrink(1);
        event.setSuccessful(true);
    }

    private static final Map<IntegerProperty, Integer> AGE_PROPERTIES = Map.of(
            BlockStateProperties.AGE_1, 1,
            BlockStateProperties.AGE_2, 2,
            BlockStateProperties.AGE_3, 3,
            BlockStateProperties.AGE_4, 4,
            BlockStateProperties.AGE_5, 5,
            BlockStateProperties.AGE_7, 7,
            BlockStateProperties.AGE_15, 15,
            BlockStateProperties.AGE_25, 25
    );

    public static Optional<IntegerProperty> getAgeProperty(BlockState state) {
        for (var ageProperty : AGE_PROPERTIES.entrySet()) {
            if (state.hasProperty(ageProperty.getKey()))
                return Optional.of(ageProperty.getKey());
        }
        return Optional.empty();
    }

    public static boolean isFullyGrown(BlockState state) {
        for (var ageProperty : AGE_PROPERTIES.entrySet()) {
            if (state.hasProperty(ageProperty.getKey()) && state.getValue(ageProperty.getKey()).equals(ageProperty.getValue()))
                return true;
        }
        return false;
    }
}
