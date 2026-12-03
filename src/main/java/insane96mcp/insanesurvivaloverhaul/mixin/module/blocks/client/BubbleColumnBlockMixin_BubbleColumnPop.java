package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.client;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.BubbleColumnPop;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BubbleColumnBlock.class)
public class BubbleColumnBlockMixin_BubbleColumnPop {
    /**
     * Makes the top block of an upwards bubble column spawn bubble pop particles and play the bubble pop sound at the water surface.
     */
    @Inject(method = "animateTick", at = @At("HEAD"))
    private void insanesurvivaloverhaul$bubbleColumnPop(BlockState state, Level level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (state.getValue(BubbleColumnBlock.DRAG_DOWN)
                || !level.isEmptyBlock(pos.above())
                || !Feature.isEnabled(BubbleColumnPop.class))
            return;

        level.addAlwaysVisibleParticle(ParticleTypes.BUBBLE_POP, pos.getX() + random.nextDouble(), pos.getY() + 1d, pos.getZ() + random.nextDouble(), 0d, 0.04d, 0d);
        level.playLocalSound(pos.getX() + 0.5d, pos.getY() + 1d, pos.getZ() + 0.5d, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
    }
}
