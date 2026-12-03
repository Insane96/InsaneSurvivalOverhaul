package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.noteblocks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks.NoteBlocks;
import insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks.NoteBlocksClient;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.CommonHooks;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NoteBlock.class)
public abstract class NoteBlockMixin_NoteBlocks {
    @Shadow
    protected abstract void playNote(@Nullable Entity entity, BlockState state, Level level, BlockPos pos);

    /**
     * Note blocks play if any side is free, instead of only when the block above is air.
     */
    @ModifyExpressionValue(method = "playNote", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private boolean insanesurvivaloverhaul$playIfAnySideIsFree(boolean original, @Local(argsOnly = true) Level level, @Local(argsOnly = true) BlockPos pos) {
        return original || NoteBlocks.getFreeSide(level, pos) != null;
    }

    /**
     * Sends the free side the note comes out of in the block event parameter, unused in vanilla.
     */
    @WrapOperation(method = "playNote", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;blockEvent(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/Block;II)V"))
    private void insanesurvivaloverhaul$sendFreeSide(Level level, BlockPos pos, Block block, int id, int param, Operation<Void> original) {
        original.call(level, pos, block, id, NoteBlocks.encodeFreeSide(level, pos));
    }

    /**
     * The note particle comes out of the free side.
     */
    @WrapOperation(method = "triggerEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    private void insanesurvivaloverhaul$noteParticleFromFreeSide(Level level, ParticleOptions particle, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Operation<Void> original, @Local(argsOnly = true) BlockPos pos, @Local(argsOnly = true, ordinal = 1) int param) {
        Direction side = NoteBlocks.decodeFreeSide(param);
        if (side == null || !level.isClientSide) {
            original.call(level, particle, x, y, z, xSpeed, ySpeed, zSpeed);
            return;
        }
        //xSpeed is the note color
        NoteBlocksClient.addNoteParticle(pos, side, xSpeed);
    }

    /**
     * Tuning while sneaking goes to the previous note instead of the next one.
     */
    @ModifyExpressionValue(method = "useWithoutItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;cycle(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Object;"))
    private Object insanesurvivaloverhaul$reverseTuning(Object original, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) Player player) {
        if (!NoteBlocks.isTuningReversed(player))
            return original;
        int notes = NoteBlock.NOTE.getPossibleValues().size();
        return state.setValue(NoteBlock.NOTE, (state.getValue(NoteBlock.NOTE) + notes - 1) % notes);
    }

    /**
     * Using sticks tunes the note block to the note matching the size of the stack.
     */
    @ModifyReturnValue(method = "useItemOn", at = @At("RETURN"))
    private ItemInteractionResult insanesurvivaloverhaul$exactTuning(ItemInteractionResult original, ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (original != ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION
                || !NoteBlocks.canTuneWith(stack))
            return original;
        if (!level.isClientSide) {
            //Same as vanilla tuning
            int note = CommonHooks.onNoteChange(level, pos, state, state.getValue(NoteBlock.NOTE), NoteBlocks.getExactNote(stack));
            if (note == -1)
                return ItemInteractionResult.FAIL;
            state = state.setValue(NoteBlock.NOTE, note);
            level.setBlock(pos, state, Block.UPDATE_ALL);
            this.playNote(player, state, level, pos);
            player.awardStat(Stats.TUNE_NOTEBLOCK);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    /**
     * Shows the note and the instrument to the player tuning or punching the note block, even if it can't play.
     */
    @Inject(method = "playNote", at = @At("HEAD"))
    private void insanesurvivaloverhaul$sendNote(@Nullable Entity entity, BlockState state, Level level, BlockPos pos, CallbackInfo ci) {
        NoteBlocks.sendNote(entity, state);
    }

    /**
     * Changes the volume of notes played by landing on the note block.
     */
    @ModifyExpressionValue(method = "triggerEvent", at = @At(value = "CONSTANT", args = "floatValue=3.0"))
    private float insanesurvivaloverhaul$landingVolume(float original, @Local(argsOnly = true, ordinal = 1) int param) {
        return NoteBlocks.getVolume(original, param);
    }
}
