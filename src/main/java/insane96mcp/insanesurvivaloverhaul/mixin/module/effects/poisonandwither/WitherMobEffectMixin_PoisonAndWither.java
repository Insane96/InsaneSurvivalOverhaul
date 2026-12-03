package insane96mcp.insanesurvivaloverhaul.mixin.module.effects.poisonandwither;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.effects.PoisonAndWither;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.effect.WitherMobEffect")
public class WitherMobEffectMixin_PoisonAndWither {
    /**
     * Replaces the hardcoded Wither tick interval (40 ticks at level I) with the value
     * from {@link PoisonAndWither#damageSpeed}, tying the Wither damage rate
     * to the same configurable speed as Poison.
     */
    @ModifyExpressionValue(method = "shouldApplyEffectTickThisTick", at = @At(value = "CONSTANT", args = "intValue=40"))
    public int insanesurvivaloverhaul$onWitherTickDamage(int witherFactor) {
        return PoisonAndWither.getDamageSpeed(witherFactor);
    }
}
