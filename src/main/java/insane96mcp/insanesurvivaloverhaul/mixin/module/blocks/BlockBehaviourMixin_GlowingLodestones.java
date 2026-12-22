package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks;

import insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones.GlowingLodestones;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourMixin_GlowingLodestones {
    /**
     * When a Lodestone is replaced by another block (broken, exploded, set by commands, ...) it stops glowing, at the
     * end of the tick so that its drops know it was glowing.
     * The Lodestone is a plain Block, so it uses this base implementation.
     */
    @Inject(method = "onRemove", at = @At("HEAD"))
    private void insanesurvivaloverhaul$removeLodestoneGlow(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston, CallbackInfo ci) {
        if (state.is(Blocks.LODESTONE) && !newState.is(Blocks.LODESTONE))
            GlowingLodestones.onLodestoneRemoved(level, pos);
    }
}
