package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.InventoryPlayerFollowsCursor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({InventoryScreen.class, CreativeModeInventoryScreen.class})
public class InventoryScreenMixin_InventoryPlayerFollowsCursor {
    /**
     * Makes the player in the inventory (survival and creative) follow the cursor read straight from GLFW, so it keeps following it outside the game window.
     */
    @WrapOperation(method = "renderBg", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/InventoryScreen;renderEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphics;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V"))
    private void insanesurvivaloverhaul$followCursorOutsideWindow(GuiGraphics guiGraphics, int x1, int y1, int x2, int y2, int scale, float yOffset, float mouseX, float mouseY, LivingEntity entity, Operation<Void> original) {
        if (Feature.isEnabled(InventoryPlayerFollowsCursor.class)) {
            Vec2 cursor = InventoryPlayerFollowsCursor.getGuiCursorPos();
            mouseX = cursor.x;
            mouseY = cursor.y;
        }
        original.call(guiGraphics, x1, y1, x2, y2, scale, yOffset, mouseX, mouseY, entity);
    }
}
