package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.client.endportalsides;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.EndPortalSides;
import net.minecraft.client.renderer.blockentity.TheEndPortalRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TheEndPortalRenderer.class)
public abstract class TheEndPortalRendererMixin_EndPortalSides {
    @Shadow protected abstract float getOffsetUp();

    @Shadow protected abstract float getOffsetDown();

    /**
     * Vanilla renders the side faces of the End Portal as tall as a full block, as they were never meant to be seen.
     * Shrinks them to the portal's actual height, so they line up with the top and bottom faces. End Gateways are full blocks, so they're unaffected.
     */
    @WrapOperation(method = "renderCube", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/blockentity/TheEndPortalRenderer;renderFace(Lnet/minecraft/world/level/block/entity/TheEndPortalBlockEntity;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/vertex/VertexConsumer;FFFFFFFFLnet/minecraft/core/Direction;)V"))
    private void insanesurvivaloverhaul$fitSideFaces(TheEndPortalRenderer<?> renderer, TheEndPortalBlockEntity blockEntity, Matrix4f pose, VertexConsumer consumer, float x0, float x1, float y0, float y1, float z0, float z1, float z2, float z3, Direction direction, Operation<Void> original) {
        if (direction.getAxis().isHorizontal() && Feature.isEnabled(EndPortalSides.class)) {
            y0 = this.insanesurvivaloverhaul$fitSideY(y0);
            y1 = this.insanesurvivaloverhaul$fitSideY(y1);
        }
        original.call(renderer, blockEntity, pose, consumer, x0, x1, y0, y1, z0, z1, z2, z3, direction);
    }

    /**
     * Maps the full block bottom (0) and top (1) to the portal's bottom and top
     */
    @Unique
    private float insanesurvivaloverhaul$fitSideY(float y) {
        if (y == 1f)
            return this.getOffsetUp();
        if (y == 0f)
            return this.getOffsetDown();
        return y;
    }
}
