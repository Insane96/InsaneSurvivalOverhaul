package insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones;

import com.mojang.serialization.MapCodec;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import insane96mcp.insanesurvivaloverhaul.setup.SimpleBlockWithItem;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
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
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

@LoadFeature(module = ISOModules.BLOCKS, enabledByDefault = false, description = "Using Glow Berries on a Lodestone makes it glow, visible through walls even from far away. It keeps glowing when broken, a Water Bottle washes the glow off. Looking at a glowing Lodestone shows on which axes you are aligned with it.")
public class GlowingLodestones extends Feature {
    /**
     * The old Glow Block: no longer craftable, kept so that the ones in old worlds and the ones placed from the item
     * become glowing Lodestones.
     */
    public static final SimpleBlockWithItem GLOW_BLOCK = SimpleBlockWithItem.register("glow_block",
            () -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LODESTONE)),
            new Item.Properties().component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowBlockEntity>> GLOW_BLOCK_ENTITY =
            ISORegistries.BLOCK_ENTITIES.register("glow_block",
                    () -> BlockEntityType.Builder.of(GlowBlockEntity::new, GLOW_BLOCK.block().get()).build(null));

    /**
     * Positions of the glowing Lodestones in a chunk. Immutable: changes always go through
     * {@link #setGlowing(Level, BlockPos, boolean)}, so that the chunk is saved and the clients are synced.
     */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Set<BlockPos>>> GLOWING_LODESTONES =
            ISORegistries.ATTACHMENT_TYPES.register("glowing_lodestones", () -> AttachmentType.<Set<BlockPos>>builder(() -> Set.of())
                    .serialize(BlockPos.CODEC.listOf().xmap(Set::copyOf, List::copyOf), set -> !set.isEmpty())
                    .sync(BlockPos.STREAM_CODEC.apply(ByteBufCodecs.collection(HashSet::new)).map(Set::copyOf, HashSet::new))
                    .build());

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<GlowingLodestoneLootModifier>> LOOT_MODIFIER =
            ISORegistries.LOOT_MODIFIERS.register("glowing_lodestone", () -> GlowingLodestoneLootModifier.CODEC);

    /**
     * Removed glowing Lodestones whose glow is removed at the end of the level tick. Not right away, as when broken by
     * players the block is removed before computing the drops, which need to know whether it was glowing.
     */
    private static final Map<ServerLevel, Set<BlockPos>> GLOWS_TO_REMOVE = new WeakHashMap<>();
    /**
     * Old Glow Blocks waiting to be converted into glowing Lodestones at the end of the level tick
     */
    private static final Map<ServerLevel, Set<BlockPos>> GLOW_BLOCKS_TO_CONVERT = new WeakHashMap<>();

    @Config(min = 0, max = 90, description = "Max angle (in degrees) between the crosshair and a glowing Lodestone's center for it to count as looked at. Looking directly at the block always counts.")
    public static Double lookAngle = 5d;

    public static boolean isGlowing(Level level, BlockPos pos) {
        Set<BlockPos> glowing = level.getChunkAt(pos).getExistingDataOrNull(GLOWING_LODESTONES);
        return glowing != null && glowing.contains(pos);
    }

    /**
     * Server side only, the clients receive the change through the attachment sync.
     */
    public static void setGlowing(Level level, BlockPos pos, boolean glowing) {
        LevelChunk chunk = level.getChunkAt(pos);
        Set<BlockPos> existing = chunk.getExistingDataOrNull(GLOWING_LODESTONES);
        Set<BlockPos> positions = existing == null ? new HashSet<>() : new HashSet<>(existing);
        boolean changed = glowing ? positions.add(pos.immutable()) : positions.remove(pos);
        if (!changed)
            return;
        if (positions.isEmpty())
            chunk.removeData(GLOWING_LODESTONES);
        else
            chunk.setData(GLOWING_LODESTONES, Set.copyOf(positions));
    }

    /**
     * Called whenever a Lodestone is replaced by another block (broken, exploded, set by commands, ...)
     */
    public static void onLodestoneRemoved(Level level, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel && isGlowing(level, pos))
            GLOWS_TO_REMOVE.computeIfAbsent(serverLevel, l -> new HashSet<>()).add(pos.immutable());
    }

    public static void queueGlowBlockConversion(ServerLevel level, BlockPos pos) {
        GLOW_BLOCKS_TO_CONVERT.computeIfAbsent(level, l -> new HashSet<>()).add(pos.immutable());
    }

    @SubscribeEvent
    public void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level))
            return;
        // Done even if the feature is disabled, to not leave glows on removed Lodestones
        Set<BlockPos> toRemove = GLOWS_TO_REMOVE.remove(level);
        if (toRemove != null) {
            for (BlockPos pos : toRemove) {
                // A Lodestone could have been placed again in the meantime
                if (level.isLoaded(pos) && !level.getBlockState(pos).is(Blocks.LODESTONE))
                    setGlowing(level, pos, false);
            }
        }
        // Done even if the feature is disabled, as the old Glow Blocks aren't Lodestones (e.g. for compasses). While disabled
        // the glow does nothing, but it's kept in case the feature is enabled again.
        Set<BlockPos> toConvert = GLOW_BLOCKS_TO_CONVERT.remove(level);
        if (toConvert == null)
            return;
        for (BlockPos pos : toConvert) {
            if (!level.isLoaded(pos) || !level.getBlockState(pos).is(GLOW_BLOCK.block().get()))
                continue;
            level.setBlock(pos, Blocks.LODESTONE.defaultBlockState(), Block.UPDATE_ALL);
            setGlowing(level, pos, true);
        }
    }

    @SubscribeEvent
    public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!this.isEnabled())
            return;
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (!level.getBlockState(pos).is(Blocks.LODESTONE))
            return;
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();
        // Checked on both sides: the client knows which Lodestones are glowing thanks to the attachment sync
        if (stack.is(Items.GLOW_BERRIES) && !isGlowing(level, pos)) {
            if (level instanceof ServerLevel serverLevel) {
                if (player instanceof ServerPlayer serverPlayer)
                    CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, stack);
                setGlowing(level, pos, true);
                level.playSound(null, pos, SoundEvents.GLOW_INK_SAC_USE, SoundSource.BLOCKS, 1f, 1f);
                spawnParticlesOnFaces(serverLevel, pos, ParticleTypes.WAX_ON);
                level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            }
            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
            stack.consume(1, player);
            cancelInteraction(event, level);
        }
        else if (stack.is(Items.POTION)
                && stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER)
                && isGlowing(level, pos)) {
            // Same as making Mud with a Water Bottle
            if (level instanceof ServerLevel serverLevel) {
                setGlowing(level, pos, false);
                level.playSound(null, pos, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 1f, 1f);
                level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1f, 1f);
                spawnParticlesOnFaces(serverLevel, pos, ParticleTypes.SPLASH);
                level.gameEvent(player, GameEvent.FLUID_PLACE, pos);
            }
            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
            player.setItemInHand(event.getHand(), ItemUtils.createFilledResult(stack, player, new ItemStack(Items.GLASS_BOTTLE)));
            cancelInteraction(event, level);
        }
    }

    private static void cancelInteraction(PlayerInteractEvent.RightClickBlock event, Level level) {
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        event.setCanceled(true);
    }

    /**
     * One particle in a random spot of each face of the block
     */
    private static void spawnParticlesOnFaces(ServerLevel level, BlockPos pos, ParticleOptions particle) {
        for (Direction direction : Direction.values()) {
            double x = pos.getX() + 0.5d + direction.getStepX() * 0.55d + (direction.getStepX() == 0 ? level.random.nextDouble() - 0.5d : 0d);
            double y = pos.getY() + 0.5d + direction.getStepY() * 0.55d + (direction.getStepY() == 0 ? level.random.nextDouble() - 0.5d : 0d);
            double z = pos.getZ() + 0.5d + direction.getStepZ() * 0.55d + (direction.getStepZ() == 0 ? level.random.nextDouble() - 0.5d : 0d);
            level.sendParticles(particle, x, y, z, 1, 0d, 0d, 0d, 0d);
        }
    }
}
