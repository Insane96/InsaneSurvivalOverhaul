package insane96mcp.insanesurvivaloverhaul.mixin.module.item.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanesurvivaloverhaul.module.items.despawningitemsblink.DespawningItemsBlink;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererMixin_DespawningItemsBlink {
    /**
     * Items about to despawn blink by skipping their rendering.
     */
    @WrapMethod(method = "render(Lnet/minecraft/world/entity/item/ItemEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V")
    private void insanesurvivaloverhaul$blinkDespawningItem(ItemEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight, Operation<Void> original) {
        if (DespawningItemsBlink.shouldHide(entity))
            return;
        original.call(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
