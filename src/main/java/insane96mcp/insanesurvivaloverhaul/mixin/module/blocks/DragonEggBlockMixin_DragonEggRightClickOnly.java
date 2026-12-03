package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.DragonEggRightClickOnly;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DragonEggBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DragonEggBlock.class)
public abstract class DragonEggBlockMixin_DragonEggRightClickOnly {
	/**
	 * Prevents the Dragon Egg from teleporting when punched
	 */
	@Inject(method = "attack", at = @At("HEAD"), cancellable = true)
	public void insanesurvivaloverhaul$preventTeleport(BlockState state, Level level, BlockPos pos, Player player, CallbackInfo ci) {
		if (Feature.isEnabled(DragonEggRightClickOnly.class))
			ci.cancel();
	}
}
