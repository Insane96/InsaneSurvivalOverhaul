package insane96mcp.insanesurvivaloverhaul.mixin.module.combat.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.combat.FullresBannerShields;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Holder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BannerRenderer.class)
public abstract class BannerRendererMixin_FullresBannerShields {
    @Unique
    private static final String RENDER_PATTERNS = "renderPatterns(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/resources/model/Material;ZLnet/minecraft/world/item/DyeColor;Lnet/minecraft/world/level/block/entity/BannerPatternLayers;Z)V";

    //Inner part of the shield plate front, covered by the patterns (in blocks, model space)
    @Unique
    private static final float MIN_X = -5f / 16f, MAX_X = 5f / 16f, MIN_Y = -10f / 16f, MAX_Y = 10f / 16f;
    //Slightly in front of the shield plate to prevent z-fighting
    @Unique
    private static final float Z = -2f / 16f - 0.001f;
    //Front face of the banner flag in the banner textures
    @Unique
    private static final float MIN_U = 1f / 64f, MAX_U = 21f / 64f, MIN_V = 1f / 64f, MAX_V = 41f / 64f;

    /**
     * Shields use the banner base texture instead of the shield one.
     */
    @ModifyExpressionValue(method = RENDER_PATTERNS, at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/Sheets;SHIELD_BASE:Lnet/minecraft/client/resources/model/Material;"))
    private static Material insanesurvivaloverhaul$fullresShieldBase(Material original) {
        return Feature.isEnabled(FullresBannerShields.class) ? Sheets.BANNER_BASE : original;
    }

    /**
     * Shields use the banner pattern textures instead of the shield ones.
     */
    @WrapOperation(method = RENDER_PATTERNS, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;getShieldMaterial(Lnet/minecraft/core/Holder;)Lnet/minecraft/client/resources/model/Material;"))
    private static Material insanesurvivaloverhaul$fullresShieldPattern(Holder<BannerPattern> pattern, Operation<Material> original) {
        return Feature.isEnabled(FullresBannerShields.class) ? Sheets.getBannerMaterial(pattern) : original.call(pattern);
    }

    /**
     * Shield pattern layers (using the banner textures) are rendered as a quad mapped to the banner front, instead of on the shield plate model.
     */
    @WrapOperation(method = RENDER_PATTERNS, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/BannerRenderer;renderPatternLayer(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/model/geom/ModelPart;Lnet/minecraft/client/resources/model/Material;Lnet/minecraft/world/item/DyeColor;)V"))
    private static void insanesurvivaloverhaul$renderFullresShieldLayer(PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, ModelPart flagPart, Material material, DyeColor color, Operation<Void> original, @Local(argsOnly = true, ordinal = 0) boolean banner) {
        if (banner || !Feature.isEnabled(FullresBannerShields.class)) {
            original.call(poseStack, buffer, packedLight, packedOverlay, flagPart, material, color);
            return;
        }
        //The material's consumer maps the 0-1 UVs to the sprite in the atlas
        VertexConsumer vertexConsumer = material.buffer(buffer, RenderType::entityNoOutline);
        PoseStack.Pose pose = poseStack.last();
        int argb = color.getTextureDiffuseColor();
        insanesurvivaloverhaul$vertex(vertexConsumer, pose, MIN_X, MIN_Y, MIN_U, MIN_V, argb, packedLight, packedOverlay);
        insanesurvivaloverhaul$vertex(vertexConsumer, pose, MAX_X, MIN_Y, MAX_U, MIN_V, argb, packedLight, packedOverlay);
        insanesurvivaloverhaul$vertex(vertexConsumer, pose, MAX_X, MAX_Y, MAX_U, MAX_V, argb, packedLight, packedOverlay);
        insanesurvivaloverhaul$vertex(vertexConsumer, pose, MIN_X, MAX_Y, MIN_U, MAX_V, argb, packedLight, packedOverlay);
    }

    /**
     * Adds a vertex on the front of the shield plate
     */
    @Unique
    private static void insanesurvivaloverhaul$vertex(VertexConsumer vertexConsumer, PoseStack.Pose pose, float x, float y, float u, float v, int argb, int packedLight, int packedOverlay) {
        vertexConsumer.addVertex(pose, x, y, Z)
                .setColor(argb)
                .setUv(u, v)
                .setOverlay(packedOverlay)
                .setLight(packedLight)
                .setNormal(pose, 0f, 0f, -1f);
    }
}
