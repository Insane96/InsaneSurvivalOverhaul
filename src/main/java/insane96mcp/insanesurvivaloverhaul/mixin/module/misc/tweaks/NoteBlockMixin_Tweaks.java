package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.tweaks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.Tweaks;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.TweaksClient;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NoteBlock.class)
public abstract class NoteBlockMixin_Tweaks {
    /**
     * Note blocks play if any side is free, instead of only when the block above is air.
     */
    @ModifyExpressionValue(method = "playNote", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private boolean insanesurvivaloverhaul$playIfAnySideIsFree(boolean original, @Local(argsOnly = true) Level level, @Local(argsOnly = true) BlockPos pos) {
        return original || Tweaks.getNoteBlockFreeSide(level, pos) != null;
    }

    /**
     * Sends the free side the note comes out of in the block event parameter, unused in vanilla.
     */
    @WrapOperation(method = "playNote", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;blockEvent(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/Block;II)V"))
    private void insanesurvivaloverhaul$sendFreeSide(Level level, BlockPos pos, Block block, int id, int param, Operation<Void> original) {
        original.call(level, pos, block, id, Tweaks.encodeNoteBlockFreeSide(level, pos));
    }

    /**
     * The note particle comes out of the free side.
     */
    @WrapOperation(method = "triggerEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    private void insanesurvivaloverhaul$noteParticleFromFreeSide(Level level, ParticleOptions particle, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Operation<Void> original, @Local(argsOnly = true) BlockPos pos, @Local(argsOnly = true, ordinal = 1) int param) {
        Direction side = Tweaks.decodeNoteBlockFreeSide(param);
        if (side == null || !level.isClientSide) {
            original.call(level, particle, x, y, z, xSpeed, ySpeed, zSpeed);
            return;
        }
        //xSpeed is the note color
        TweaksClient.addNoteParticle(pos, side, xSpeed);
    }

    /**
     * Tuning while sneaking goes to the previous note instead of the next one.
     */
    @ModifyExpressionValue(method = "useWithoutItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;cycle(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Object;"))
    private Object insanesurvivaloverhaul$reverseTuning(Object original, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) Player player) {
        if (!Tweaks.isNoteBlockTuningReversed(player))
            return original;
        int notes = NoteBlock.NOTE.getPossibleValues().size();
        return state.setValue(NoteBlock.NOTE, (state.getValue(NoteBlock.NOTE) + notes - 1) % notes);
    }
}
