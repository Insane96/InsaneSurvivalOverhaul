package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.honeycombsdropfromface;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.HoneycombsDropFromFace;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BeehiveBlock.class)
public abstract class BeehiveBlockMixin_HoneycombsDropFromFace {
	/**
	 * When a player shears a beehive, drops the honeycombs out of a free face (the front one if possible) instead of inside the block
	 */
	@WrapOperation(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BeehiveBlock;dropHoneycomb(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V"))
	private void insanesurvivaloverhaul$dropHoneycombFromFace(Level level, BlockPos pos, Operation<Void> original) {
		if (Feature.isEnabled(HoneycombsDropFromFace.class))
			HoneycombsDropFromFace.dropHoneycomb(level, pos);
		else
			original.call(level, pos);
	}
}
