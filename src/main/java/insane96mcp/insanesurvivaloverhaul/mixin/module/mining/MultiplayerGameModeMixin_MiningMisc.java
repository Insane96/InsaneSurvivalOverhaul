package insane96mcp.insanesurvivaloverhaul.mixin.module.mining;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.mining.MiningMisc;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiplayerGameModeMixin_MiningMisc {
    @Shadow @Final
    private Minecraft minecraft;

    /**
     * Changes the destroy delay in creative to a fixed value
     */
    @ModifyConstant(method = {"startDestroyBlock", "continueDestroyBlock"}, constant = @Constant(intValue = 5, ordinal = 0))
    private int insanesurvivaloverhaul$changeCreativeDestroyDelay(int destroyDelay) {
        return MiningMisc.creativeDestroyDelay();
    }

    /**
     * Changes the destroy delay after a block has been broken (non-instantly) based on the mining speed. Uses the state captured before the block was broken
     */
    @SuppressWarnings("DataFlowIssue")
    @ModifyConstant(method = "continueDestroyBlock", constant = @Constant(intValue = 5, ordinal = 1))
    private int insanesurvivaloverhaul$changeDestroyDelay(int destroyDelay, @Local BlockState state) {
        return MiningMisc.destroyDelay(this.minecraft.player, state);
    }

    /**
     * Predicts the break of only a half of a double slab, so particles are only shown there. See ServerPlayerGameModeMixin_MiningMisc
     */
    @WrapOperation(method = "destroyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;playerWillDestroy(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState insanesurvivaloverhaul$breakSlabHalf(Block block, Level level, BlockPos pos, BlockState state, Player player, Operation<BlockState> original) {
        return original.call(block, level, pos, MiningMisc.getStateToBreak(state, pos, player), player);
    }

    /**
     * Predicts the other half of the double slab being left in place. Differently from the server, this is called on the state in the level and not on the one returned by playerWillDestroy
     */
    @WrapOperation(method = "destroyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;onDestroyedByPlayer(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/player/Player;ZLnet/minecraft/world/level/material/FluidState;)Z"))
    private boolean insanesurvivaloverhaul$leaveOtherSlabHalf(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid, Operation<Boolean> original) {
        return MiningMisc.leaveOtherSlabHalf(MiningMisc.getStateToBreak(state, pos, player), level, pos) || original.call(state, level, pos, player, willHarvest, fluid);
    }
}
