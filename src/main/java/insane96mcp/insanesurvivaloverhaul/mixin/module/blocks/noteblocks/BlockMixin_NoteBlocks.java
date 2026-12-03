package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.noteblocks;

import insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks.NoteBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public abstract class BlockMixin_NoteBlocks {
    /**
     * Plays note blocks when something lands on them. Targets Block as NoteBlock doesn't override fallOn.
     */
    @Inject(method = "fallOn", at = @At("HEAD"))
    private void insanesurvivaloverhaul$landOnNoteBlock(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance, CallbackInfo ci) {
        if (state.getBlock() instanceof NoteBlock)
            NoteBlocks.onLand(level, pos, state, entity, fallDistance);
    }
}
