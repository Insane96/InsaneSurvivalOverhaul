package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.tweaks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.Tweaks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.CactusBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CactusBlock.class)
public abstract class CactusBlockMixin_Tweaks {
    /**
     * Cacti survive next to solid blocks and lava.
     */
    @ModifyExpressionValue(method = "canSurvive", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isSolid()Z"),
            @At(value = "INVOKE", target = "Lnet/minecraft/world/level/material/FluidState;is(Lnet/minecraft/tags/TagKey;)Z")
    })
    private boolean insanesurvivaloverhaul$ignoreNeighbours(boolean original, @Local(argsOnly = true) LevelReader level) {
        return original && !Tweaks.areCactiStable(level);
    }

    /**
     * Cacti don't hurt items, experience orbs and entities wearing a chestplate (sides) or boots (top).
     */
    @WrapWithCondition(method = "entityInside", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private boolean insanesurvivaloverhaul$noDamageIfProtected(Entity entity, DamageSource source, float amount, @Local(argsOnly = true) BlockPos pos) {
        return !Tweaks.isProtectedFromCactus(entity, pos);
    }
}
