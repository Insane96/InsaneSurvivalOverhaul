package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clientfixes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.ClientFixes;
import net.minecraft.client.renderer.entity.GhastRenderer;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GhastRenderer.class)
public class GhastRendererMixin_ClientFixes {
    /**
     * Makes charging ghasts swell horizontally and squash vertically, like in Beta.
     */
    @WrapOperation(method = "scale(Lnet/minecraft/world/entity/monster/Ghast;Lcom/mojang/blaze3d/vertex/PoseStack;F)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V"))
    private void insanesurvivaloverhaul$chargingScale(PoseStack poseStack, float x, float y, float z, Operation<Void> original, @Local(argsOnly = true) Ghast ghast, @Local(argsOnly = true) float partialTick) {
        if (!ClientFixes.isGhastChargingAnimated()) {
            original.call(poseStack, x, y, z);
            return;
        }
        Vec2 scale = ClientFixes.getGhastChargeScale(ghast, partialTick);
        original.call(poseStack, scale.x, scale.y, scale.x);
    }
}
