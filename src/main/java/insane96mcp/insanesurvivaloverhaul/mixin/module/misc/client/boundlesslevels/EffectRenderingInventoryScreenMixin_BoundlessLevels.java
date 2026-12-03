package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client.boundlesslevels;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.BoundlessLevels;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EffectRenderingInventoryScreen.class)
public class EffectRenderingInventoryScreenMixin_BoundlessLevels {
    /**
     * Shows the level of effects in the inventory even above level X (vanilla stops at amplifier 9).
     */
    @ModifyExpressionValue(method = "getEffectName", at = @At(value = "CONSTANT", args = "intValue=9"))
    private int insanesurvivaloverhaul$boundlessEffectLevels(int original) {
        if (!BoundlessLevels.isActive())
            return original;
        return Integer.MAX_VALUE;
    }
}
