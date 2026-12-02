package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.PortalShapeAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.SpringConfiguration;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.WORLD)
public class Nether extends Feature {
    public static final MutableComponent REQUIRES_CORNERS_MESSAGE = Component.translatable(InsaneSO.lang("requires_corners"));
    public static final MutableComponent NO_NETHER_MESSAGE = Component.translatable(InsaneSO.lang("no_nether"));
    public static final TagKey<Block> PORTAL_CORNERS = ISOBlockTagsProvider.create("portal_corners");

    @Config(description = "If true, lava pockets in the nether are removed. If quark is installed, this is disabled")
    public static Boolean removeLavaPockets = true;
    @Config(description = "If true you cannot lit nether portals")
    public static Boolean disableNether = false;
    @Config(description = "The portal requires Crying Obsidian in the corners to turn it on (in the overworld). The block tag 'insanesurvivaloverhaul:portal_corners' can be used to change the required blocks for the corners")
    public static Boolean portalRequiresCryingObsidian = true;
    @Config(description = "If true, water and powder snow poured into cauldrons evaporate in the Nether")
    public static Boolean cauldronWaterEvaporates = true;

    public static boolean shouldDisableLavaPockets(SpringConfiguration configuration) {
        return isEnabled(Nether.class) && removeLavaPockets && !configuration.requiresBlockBelow && configuration.state.is(FluidTags.LAVA);
    }

    /**
     * Empties the water bucket, water bottle or powder snow bucket without filling the cauldron, if in an ultra warm dimension.
     * Returns null if nothing must evaporate and the normal cauldron interaction must happen
     */
    @Nullable
    public static ItemInteractionResult evaporateCauldronWater(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack stack) {
        if (!isEnabled(Nether.class)
                || !cauldronWaterEvaporates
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

    @SubscribeEvent
    public void onPortalTryToActivate(BlockEvent.PortalSpawnEvent event) {
        PortalShapeAccessor portalSize = (PortalShapeAccessor) event.getPortalSize();
        if (!this.isEnabled()
                || portalSize.getBottomLeft() == null)
            return;

        AABB aabb = AABB.ofSize(event.getPos().getCenter(), 8, 8, 8);
        if (disableNether) {
            Level level = (Level) event.getLevel();
            for (Player player : level.players()) {
                if (aabb.contains(player.getX(), player.getY(), player.getZ()))
                    player.sendSystemMessage(NO_NETHER_MESSAGE);
            }
            event.setCanceled(true);
        }
        else if (portalRequiresCryingObsidian) {
            Level level = (Level) event.getLevel();
            if (!level.dimension().equals(Level.OVERWORLD))
                return;

            MutableInt cryingObsidian = new MutableInt();
            BlockPos.betweenClosed(portalSize.getBottomLeft().below().relative(portalSize.getRightDir().getOpposite(), 1),
                            portalSize.getBottomLeft().relative(Direction.UP, portalSize.getHeight()).relative(portalSize.getRightDir(), portalSize.getWidth()))
                    .forEach((pos) -> {
                        if (level.getBlockState(pos).is(PORTAL_CORNERS))
                            cryingObsidian.increment();
                    });
            if (cryingObsidian.getValue() < 4) {
                for (Player player : level.players()) {
                    if (aabb.contains(player.getX(), player.getY(), player.getZ())) {
                        player.sendSystemMessage(REQUIRES_CORNERS_MESSAGE);
                    }
                }
                event.setCanceled(true);
            }
        }
    }
}
