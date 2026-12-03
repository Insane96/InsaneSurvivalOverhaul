package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.OpenScreensInNetherPortals;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin_OpenScreensInNetherPortals {
    /**
     * Prevents standing in a Nether Portal from closing the open screen, by treating every screen as a pause screen in the check.
     */
    @ModifyExpressionValue(method = "handleConfusionTransitionEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;isPauseScreen()Z"))
    private boolean insanesurvivaloverhaul$keepScreenOpenInPortal(boolean original) {
        return original || Feature.isEnabled(OpenScreensInNetherPortals.class);
    }
}
