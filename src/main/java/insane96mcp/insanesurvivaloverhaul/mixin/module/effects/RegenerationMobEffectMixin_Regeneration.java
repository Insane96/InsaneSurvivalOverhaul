package insane96mcp.insanesurvivaloverhaul.mixin.module.effects;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.effects.Regeneration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.effect.RegenerationMobEffect")
public class RegenerationMobEffectMixin_Regeneration {
    /**
     * Replaces the hardcoded regeneration tick interval (50 ticks at level I) with the
     * value from {@link Regeneration#healSpeed}, allowing the heal rate
     * of the Regeneration effect to be configured independently of vanilla.
     */
    @ModifyExpressionValue(method = "shouldApplyEffectTickThisTick", at = @At(value = "CONSTANT", args = "intValue=50"))
    public int insanesurvivaloverhaul$onRegenTick(int regenTick) {
        return Regeneration.getHealSpeed(regenTick);
    }
}
