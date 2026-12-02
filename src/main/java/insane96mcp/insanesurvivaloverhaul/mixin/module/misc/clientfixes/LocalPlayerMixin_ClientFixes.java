package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clientfixes;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.ClientFixes;
import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.IPortalOverlayPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin_ClientFixes implements IPortalOverlayPlayer {
    @Unique
    private float insanesurvivaloverhaul$portalOverlayIntensity;
    @Unique
    private float insanesurvivaloverhaul$oPortalOverlayIntensity;

    /**
     * Tracks the Nether Portal overlay intensity on its own, with vanilla's portal fade in/out speed, ignoring Nausea.
     * Runs at HEAD as vanilla resets the "inside portal this tick" flag in this method.
     */
    @Inject(method = "handleConfusionTransitionEffect", at = @At("HEAD"))
    private void insanesurvivaloverhaul$trackPortalOverlay(boolean useConfusion, CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        this.insanesurvivaloverhaul$oPortalOverlayIntensity = this.insanesurvivaloverhaul$portalOverlayIntensity;
        boolean insidePortal = useConfusion && player.portalProcess != null && player.portalProcess.isInsidePortalThisTick();
        this.insanesurvivaloverhaul$portalOverlayIntensity = Mth.clamp(this.insanesurvivaloverhaul$portalOverlayIntensity + (insidePortal ? 0.0125f : -0.05f), 0f, 1f);
    }

    /**
     * Prevents standing in a Nether Portal from closing the open screen, by treating every screen as a pause screen in the check.
     */
    @ModifyExpressionValue(method = "handleConfusionTransitionEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;isPauseScreen()Z"))
    private boolean insanesurvivaloverhaul$keepScreenOpenInPortal(boolean original) {
        return original || ClientFixes.canOpenScreensInNetherPortals();
    }

    @Override
    public float insanesurvivaloverhaul$getPortalOverlayIntensity(float partialTick) {
        return Mth.lerp(partialTick, this.insanesurvivaloverhaul$oPortalOverlayIntensity, this.insanesurvivaloverhaul$portalOverlayIntensity);
    }
}
