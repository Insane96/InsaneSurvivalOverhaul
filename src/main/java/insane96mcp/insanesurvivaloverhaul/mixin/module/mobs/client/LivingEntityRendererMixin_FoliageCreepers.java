package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import insane96mcp.insanesurvivaloverhaul.module.mobs.foliagecreepers.FoliageCreepers;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin_FoliageCreepers {
    /**
     * Creepers are rendered with a grayscale texture, to be tinted with the foliage color.
     */
    @ModifyExpressionValue(method = "getRenderType", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;"))
    private ResourceLocation insanesurvivaloverhaul$grayscaleCreeperTexture(ResourceLocation original) {
        if (!FoliageCreepers.isFoliageCreeper((EntityRenderer<?>) (Object) this, original))
            return original;
        return FoliageCreepers.getGrayscaleTexture();
    }

    /**
     * Creepers are tinted with the foliage color of the biome they're in.
     */
    @SuppressWarnings("unchecked")
    @WrapOperation(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"))
    private void insanesurvivaloverhaul$tintFoliageCreeper(EntityModel<?> model, PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color, Operation<Void> original, @Local(argsOnly = true) LivingEntity entity) {
        EntityRenderer<LivingEntity> renderer = (EntityRenderer<LivingEntity>) (Object) this;
        if (FoliageCreepers.isFoliageCreeper(renderer, renderer.getTextureLocation(entity)))
            color = FoliageCreepers.applyTint(entity, color);
        original.call(model, poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
