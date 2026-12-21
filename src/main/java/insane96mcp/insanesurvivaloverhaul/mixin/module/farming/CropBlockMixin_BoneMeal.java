package insane96mcp.insanesurvivaloverhaul.mixin.module.farming;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.farming.bonemeal.BoneMeal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CropBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CropBlock.class)
public abstract class CropBlockMixin_BoneMeal {
    /**
     * Changes the stages bone meal grows double block crops (e.g. Supplementaries' Flax) by, as they're grown by their own code
     */
    @ModifyReturnValue(method = "getBonemealAgeIncrease", at = @At("RETURN"))
    private int insanesurvivaloverhaul$getDoubleCropAgeIncrease(int original, @Local(argsOnly = true) Level level) {
        return BoneMeal.getDoubleCropAgeIncrease(original, level);
    }
}
