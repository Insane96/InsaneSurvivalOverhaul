package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.WORLD, description = "Water and powder snow poured into cauldrons evaporate in the Nether")
public class EvaporatingCauldrons extends Feature {
    /**
     * Empties the water bucket, water bottle or powder snow bucket without filling the cauldron, if in an ultra warm dimension.
     * Returns null if nothing must evaporate and the normal cauldron interaction must happen
     */
    @Nullable
    public static ItemInteractionResult evaporateWater(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack stack) {
        if (!isEnabled(EvaporatingCauldrons.class)
                || !level.dimensionType().ultraWarm())
            return null;
        Item emptied;
        if (stack.is(Items.WATER_BUCKET) || stack.is(Items.POWDER_SNOW_BUCKET))
            emptied = Items.BUCKET;
        else if (stack.is(Items.POTION)
                && stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER)
                && canPourBottle(state))
            emptied = Items.GLASS_BOTTLE;
        else
            return null;

        if (level instanceof ServerLevel serverLevel) {
            Item used = stack.getItem();
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(emptied)));
            player.awardStat(Stats.ITEM_USED.get(used));
            level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5f, 2.6f + (level.random.nextFloat() - level.random.nextFloat()) * 0.8f);
            serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, pos.getX() + 0.5d, pos.getY() + 0.9d, pos.getZ() + 0.5d, 8, 0.2d, 0.1d, 0.2d, 0d);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    /**
     * Same cases in which vanilla pours water bottles into cauldrons
     */
    private static boolean canPourBottle(BlockState state) {
        return state.is(Blocks.CAULDRON)
                || state.is(Blocks.WATER_CAULDRON) && state.getValue(LayeredCauldronBlock.LEVEL) < LayeredCauldronBlock.MAX_FILL_LEVEL;
    }
}
