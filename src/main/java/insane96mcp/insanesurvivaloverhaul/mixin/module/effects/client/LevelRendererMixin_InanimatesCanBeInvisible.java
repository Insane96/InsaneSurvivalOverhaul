package insane96mcp.insanesurvivaloverhaul.mixin.module.effects.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanesurvivaloverhaul.module.effects.InanimatesCanBeInvisible;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin_InanimatesCanBeInvisible {
    /**
     * Skips rendering non-living entities flagged as invisible (vanilla only hides living entities).
     * Done here instead of in EntityRenderDispatcher.shouldRender, as vehicles ridden by the player skip that check.
     */
    @WrapWithCondition(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderEntity(Lnet/minecraft/world/entity/Entity;DDDFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V"))
    private boolean insanesurvivaloverhaul$hideInvisibleInanimates(LevelRenderer levelRenderer, Entity entity, double camX, double camY, double camZ, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource) {
        return !InanimatesCanBeInvisible.isHiddenInanimate(entity);
    }
}
