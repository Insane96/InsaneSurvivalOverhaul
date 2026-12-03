package insane96mcp.insanesurvivaloverhaul.mixin.module.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.effects.FrozenSlowdown;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LivingEntityMixin_FrozenSlowdown {
    /**
     * Replaces the hardcoded frozen movement speed modifier (-0.05) with the configured
     * value from {@link FrozenSlowdown#speedModifier}.
     */
    @ModifyExpressionValue(method = "tryAddFrost", at = @At(value = "CONSTANT", args = "floatValue=-0.05"))
    private float insanesurvivaloverhaul$onFrostSlowdown(float original) {
        if (!Feature.isEnabled(FrozenSlowdown.class))
            return original;
        return FrozenSlowdown.speedModifier.floatValue();
    }
}
