package insane96mcp.insanesurvivaloverhaul.mixin.module.farming;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import insane96mcp.insanesurvivaloverhaul.module.farming.plantsgrowth.PlantsGrowth;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.MangrovePropaguleBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MangrovePropaguleBlock.class)
public abstract class MangrovePropaguleBlockMixin_PlantsGrowth {
    /**
     * Applies the plant growth multipliers to (non-hanging) mangrove propagules growing on random ticks, as they don't fire CropGrowEvent. Bone meal is not affected
     */
    @WrapWithCondition(method = "randomTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/MangrovePropaguleBlock;advanceTree(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/util/RandomSource;)V"))
    private boolean insanesurvivaloverhaul$applyGrowthMultiplier(MangrovePropaguleBlock instance, ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        return PlantsGrowth.canPlantGrow(state, level, pos, random);
    }
}
