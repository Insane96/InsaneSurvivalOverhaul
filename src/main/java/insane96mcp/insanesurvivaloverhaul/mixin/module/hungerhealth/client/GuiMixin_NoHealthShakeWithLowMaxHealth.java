package insane96mcp.insanesurvivaloverhaul.mixin.module.hungerhealth.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.hungerhealth.NoHealthShakeWithLowMaxHealth;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class GuiMixin_NoHealthShakeWithLowMaxHealth {
    /**
     * Prevents the heart-shake animation from triggering at low health if the player's max health
     * is low too, as the hearts would never stop shaking.
     */
    @Definition(id = "pCurrentHealth", local = @Local(type = int.class, ordinal = 4, argsOnly = true))
    @Definition(id = "pAbsorptionAmount", local = @Local(type = int.class, ordinal = 6, argsOnly = true))
    @Expression("pCurrentHealth + pAbsorptionAmount <= 4")
    @ModifyExpressionValue(method = "renderHearts", at = @At("MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$preventHealthShake(boolean original, @Local(argsOnly = true) float pMaxHealth) {
        if (!Feature.isEnabled(NoHealthShakeWithLowMaxHealth.class) || !original)
            return original;
        return pMaxHealth > 4;
    }
}
