package insane96mcp.insanesurvivaloverhaul.mixin.module.effects.splashpotions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.effects.SplashPotions;
import net.minecraft.world.item.ThrowablePotionItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ThrowablePotionItem.class, priority = 1001)
public class ThrowablePotionItemMixin_SplashPotions {
	/**
	 * Replaces the hardcoded splash potion throw velocity (0.5) with the value from
	 * {@link SplashPotions#throwStrength}, allowing the throw strength
	 * of splash and lingering potions to be configured.
	 */
	@ModifyExpressionValue(method = "use", at = @At(value = "CONSTANT", args = "floatValue=0.5F"))
	public float insanesurvivaloverhaul$modifySplashPotionThrowStrength(float original) {
		if (!Feature.isEnabled(SplashPotions.class))
			return original;

		return SplashPotions.throwStrength.floatValue();
	}
}
