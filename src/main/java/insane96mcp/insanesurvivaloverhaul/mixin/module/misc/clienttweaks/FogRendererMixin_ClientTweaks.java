package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clienttweaks;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.clienttweaks.ClientTweaks;
import net.minecraft.client.renderer.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin_ClientTweaks {
    /**
     * Night Vision no longer brightens the fog color.
     */
    @ModifyExpressionValue(method = "setupColor", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale(Lnet/minecraft/world/entity/LivingEntity;F)F"))
    private static float insanesurvivaloverhaul$noNightVisionFogBrightening(float original) {
        return ClientTweaks.isFogNormalWithNightVision() ? 0f : original;
    }
}
