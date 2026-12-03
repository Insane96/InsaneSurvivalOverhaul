package insane96mcp.insanesurvivaloverhaul.mixin.module.effects.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.effects.SprintWithBlindness;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin_SprintWithBlindness {
    /**
     * Lets the local player start sprinting while under the Blindness effect,
     * by forcing the blindness check in {@code canStartSprinting} to return {@code false}.
     */
    @Definition(id = "hasEffect", method = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z")
    @Definition(id = "BLINDNESS", field = "Lnet/minecraft/world/effect/MobEffects;BLINDNESS:Lnet/minecraft/core/Holder;")
    @Expression("this.hasEffect(BLINDNESS)")
    @ModifyExpressionValue(method = "canStartSprinting", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$sprintWithBlindness(boolean original) {
        if (!Feature.isEnabled(SprintWithBlindness.class))
            return original;

        return false;
    }

    /**
     * Lets the local player keep sprinting during {@code aiStep} while under
     * the Blindness effect, complementing the check in {@code canStartSprinting}.
     */
    @Definition(id = "hasEffect", method = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z")
    @Definition(id = "BLINDNESS", field = "Lnet/minecraft/world/effect/MobEffects;BLINDNESS:Lnet/minecraft/core/Holder;")
    @Expression("this.hasEffect(BLINDNESS)")
    @ModifyExpressionValue(method = "aiStep", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$sprintWithBlindnessInAiStep(boolean original) {
        if (!Feature.isEnabled(SprintWithBlindness.class))
            return original;

        return false;
    }
}
