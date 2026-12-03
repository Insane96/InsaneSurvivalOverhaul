package insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.ObserverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.BLOCKS, description = "Various changes to Note Blocks")
public class NoteBlocks extends Feature {
    @Config(description = "Note Blocks play if any of their sides isn't covered by a full face, instead of only when the block above is air. The note particle comes out of the free side.")
    public static Boolean lessRestrictive = true;
    @Config(description = "Punching a Note Block while sneaking in Creative plays it instead of breaking it.")
    public static Boolean playInCreative = true;
    @Config(description = "Tuning a Note Block while sneaking (with empty hands) lowers the pitch instead of raising it.")
    public static Boolean reverseTuning = true;
    @Config(description = "Using Sticks on a Note Block tunes it to the note matching the amount of Sticks in the stack: 1 Stick is the lowest note, 25 (or more) the highest. Sticks are not consumed.")
    public static Boolean exactTuning = true;
    @Config(description = "Note Blocks play, and trigger the Observers facing them, when something lands on them. The higher the fall, the louder the note.")
    public static Boolean playOnLanding = true;

    //Sides checked for Less Restrictive, the first free one is used. Up first, as in vanilla
    private static final Direction[] SIDES = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};
    //The block event parameter is synced as an unsigned byte: the lowest 3 bits are the free side, the other 5 the volume
    private static final int SIDE_BITS = 3;
    private static final int SIDE_MASK = (1 << SIDE_BITS) - 1;
    private static final int MAX_VOLUME = 31;
    //Stepping down from slabs doesn't play note blocks, jumping on them does
    private static final float MIN_FALL_DISTANCE = 0.75f;
    //At this fall distance note blocks play at their normal volume
    private static final float MAX_FALL_DISTANCE = 8f;

    public static boolean isTuningReversed(Player player) {
        return Feature.isEnabled(NoteBlocks.class) && reverseTuning && player.isSecondaryUseActive();
    }

    /**
     * Returns the first side of the note block that isn't covered by a full face, or null if all of them are covered or Less Restrictive is disabled
     */
    @Nullable
    public static Direction getFreeSide(Level level, BlockPos pos) {
        if (!Feature.isEnabled(NoteBlocks.class)
                || !lessRestrictive)
            return null;
        for (Direction direction : SIDES) {
            BlockPos neighbour = pos.relative(direction);
            if (!level.getBlockState(neighbour).isFaceSturdy(level, neighbour, direction.getOpposite()))
                return direction;
        }
        return null;
    }

    /**
     * Encodes the free side of the note block in the block event parameter. 0 (vanilla) means up
     */
    public static int encodeFreeSide(Level level, BlockPos pos) {
        Direction side = getFreeSide(level, pos);
        return side == null || side == Direction.UP ? 0 : side.get3DDataValue() + 1;
    }

    /**
     * Decodes the free side of the note block from the block event parameter. Returns null for vanilla (up)
     */
    @Nullable
    public static Direction decodeFreeSide(int param) {
        int side = param & SIDE_MASK;
        if (side == 0 || side > 6)
            return null;
        return Direction.from3DDataValue(side - 1);
    }

    /**
     * Returns the volume encoded in the block event parameter by landing on the note block, or the original one if it was played in any other way
     */
    public static float getVolume(float original, int param) {
        int volume = param >> SIDE_BITS;
        return volume <= 0 ? original : original * Math.min(volume, MAX_VOLUME) / MAX_VOLUME;
    }

    /**
     * Plays the note block an entity landed on, with a volume based on the fall distance, and triggers the observers facing it
     */
    public static void onLand(Level level, BlockPos pos, BlockState state, Entity entity, float fallDistance) {
        if (level.isClientSide
                || fallDistance < MIN_FALL_DISTANCE
                || !Feature.isEnabled(NoteBlocks.class)
                || !playOnLanding)
            return;

        //Same conditions as when played in any other way
        if (state.getValue(NoteBlock.INSTRUMENT).worksAboveNoteBlock()
                || level.getBlockState(pos.above()).isAir()
                || getFreeSide(level, pos) != null) {
            int volume = Mth.clamp(Math.round(fallDistance / MAX_FALL_DISTANCE * MAX_VOLUME), 1, MAX_VOLUME);
            level.blockEvent(pos, state.getBlock(), 0, encodeFreeSide(level, pos) | volume << SIDE_BITS);
            level.gameEvent(entity, GameEvent.NOTE_BLOCK_PLAY, pos);
            if (entity instanceof Player player)
                player.awardStat(Stats.PLAY_NOTEBLOCK);
        }

        //The state of the note block doesn't change, so observers must be notified manually
        for (Direction direction : Direction.values()) {
            BlockPos observerPos = pos.relative(direction);
            BlockState observerState = level.getBlockState(observerPos);
            if (observerState.getBlock() instanceof ObserverBlock)
                observerState.updateShape(direction.getOpposite(), state, level, observerPos, pos);
        }
    }

    public static boolean canTuneWith(ItemStack stack) {
        return Feature.isEnabled(NoteBlocks.class) && exactTuning && stack.is(Items.STICK);
    }

    /**
     * Returns the note matching the amount of sticks: 1 is the lowest one
     */
    public static int getExactNote(ItemStack sticks) {
        return Math.min(sticks.getCount(), NoteBlock.NOTE.getPossibleValues().size()) - 1;
    }

    /**
     * Tells the player which note and instrument the note block they've just tuned or punched is set to
     */
    public static void sendNote(@Nullable Entity entity, BlockState state) {
        if (Feature.isEnabled(NoteBlocks.class) && entity instanceof ServerPlayer player)
            PacketDistributor.sendToPlayer(player, new ClientboundNoteBlockPacket(state.getValue(NoteBlock.NOTE), state.getValue(NoteBlock.INSTRUMENT)));
    }

    /**
     * Sneaking and punching a note block in creative plays it instead of breaking it
     */
    @SubscribeEvent
    public void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (!this.isEnabled()
                || !playInCreative
                || event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.START
                || !event.getEntity().isCreative()
                || !event.getEntity().isShiftKeyDown())
            return;
        BlockState state = event.getLevel().getBlockState(event.getPos());
        if (!state.is(Blocks.NOTE_BLOCK))
            return;
        //Cancelling it on the client prevents the break prediction, on the server the break
        event.setCanceled(true);
        //Only plays on the server
        state.attack(event.getLevel(), event.getPos(), event.getEntity());
    }
}
