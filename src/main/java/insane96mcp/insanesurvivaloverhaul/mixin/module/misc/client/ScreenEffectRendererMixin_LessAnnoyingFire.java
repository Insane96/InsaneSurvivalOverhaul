package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.LessAnnoyingFire;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin_LessAnnoyingFire {
    /**
     * Hides the on-fire overlay when immune to fire, otherwise renders it lower.
     */
    @WrapOperation(method = "renderScreenEffect", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ScreenEffectRenderer;renderFire(Lnet/minecraft/client/Minecraft;Lcom/mojang/blaze3d/vertex/PoseStack;)V"))
    private static void insanesurvivaloverhaul$lessAnnoyingFireOverlay(Minecraft minecraft, PoseStack poseStack, Operation<Void> original) {
        if (!Feature.isEnabled(LessAnnoyingFire.class)) {
            original.call(minecraft, poseStack);
            return;
        }
        if (LessAnnoyingFire.shouldHideOverlay(minecraft.player))
            return;
        poseStack.pushPose();
        poseStack.translate(0f, -0.2f, 0f);
        original.call(minecraft, poseStack);
        poseStack.popPose();
    }
}
