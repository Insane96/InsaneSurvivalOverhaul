package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.client.ghastcharginganimation;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.mobs.ghastcharginganimation.GhastChargingAnimation;
import net.minecraft.client.renderer.entity.GhastRenderer;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GhastRenderer.class)
public class GhastRendererMixin_GhastChargingAnimation {
    /**
     * Makes charging ghasts swell horizontally and squash vertically, like in Beta.
     */
    @WrapOperation(method = "scale(Lnet/minecraft/world/entity/monster/Ghast;Lcom/mojang/blaze3d/vertex/PoseStack;F)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V"))
    private void insanesurvivaloverhaul$chargingScale(PoseStack poseStack, float x, float y, float z, Operation<Void> original, @Local(argsOnly = true) Ghast ghast, @Local(argsOnly = true) float partialTick) {
        if (!Feature.isEnabled(GhastChargingAnimation.class)) {
            original.call(poseStack, x, y, z);
            return;
        }
        Vec2 scale = GhastChargingAnimation.getScale(ghast, partialTick);
        original.call(poseStack, scale.x, scale.y, scale.x);
    }
}
