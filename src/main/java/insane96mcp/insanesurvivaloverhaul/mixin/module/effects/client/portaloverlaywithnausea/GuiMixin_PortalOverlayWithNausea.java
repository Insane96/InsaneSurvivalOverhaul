package insane96mcp.insanesurvivaloverhaul.mixin.module.effects.client.portaloverlaywithnausea;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.effects.portaloverlaywithnausea.IPortalOverlayPlayer;
import insane96mcp.insanesurvivaloverhaul.module.effects.portaloverlaywithnausea.PortalOverlayWithNausea;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.effect.MobEffects;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public class GuiMixin_PortalOverlayWithNausea {
    @Shadow @Final private Minecraft minecraft;

    /**
     * When the player has Nausea, vanilla's spinning intensity is driven by Nausea too, so the portal overlay uses ISO's portal-only intensity instead.
     */
    @Definition(id = "lerp", method = "Lnet/minecraft/util/Mth;lerp(FFF)F")
    @Definition(id = "spinningEffectIntensity", field = "Lnet/minecraft/client/player/LocalPlayer;spinningEffectIntensity:F")
    @Expression("lerp(?, ?, ?.spinningEffectIntensity)")
    @ModifyExpressionValue(method = "renderCameraOverlays", at = @At("MIXINEXTRAS:EXPRESSION"))
    private float insanesurvivaloverhaul$portalOverlayIntensityWithNausea(float original, @Local(argsOnly = true) DeltaTracker deltaTracker) {
        if (!Feature.isEnabled(PortalOverlayWithNausea.class)
                || !this.minecraft.player.hasEffect(MobEffects.CONFUSION)
                || !(this.minecraft.player instanceof IPortalOverlayPlayer portalOverlayPlayer))
            return original;
        return portalOverlayPlayer.insanesurvivaloverhaul$getPortalOverlayIntensity(deltaTracker.getGameTimeDeltaPartialTick(false));
    }

    /**
     * Lets the portal overlay render while the player has Nausea.
     */
    @Definition(id = "hasEffect", method = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z")
    @Definition(id = "CONFUSION", field = "Lnet/minecraft/world/effect/MobEffects;CONFUSION:Lnet/minecraft/core/Holder;")
    @Expression("?.hasEffect(CONFUSION)")
    @ModifyExpressionValue(method = "renderCameraOverlays", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean insanesurvivaloverhaul$portalOverlayWithNausea(boolean original) {
        if (!Feature.isEnabled(PortalOverlayWithNausea.class))
            return original;
        return false;
    }
}
