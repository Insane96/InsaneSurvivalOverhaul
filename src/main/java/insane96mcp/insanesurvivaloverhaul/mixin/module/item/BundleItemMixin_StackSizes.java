package insane96mcp.insanesurvivaloverhaul.mixin.module.item;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.items.stacksizes.StackSizes;
import net.minecraft.world.item.BundleItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BundleItem.class)
public class BundleItemMixin_StackSizes {
    /**
     * Replaces both the 64s (the one used to calculate the fullness and the one shown as the max) in the bundle tooltip
     * with {@link StackSizes#getBundleTooltipMax(int)}. The bundle capacity already depends on the items' max stack size,
     * only the tooltip is hardcoded.
     */
    @ModifyExpressionValue(method = "appendHoverText", at = @At(value = "CONSTANT", args = "intValue=64"))
    public int insanesurvivaloverhaul$modifyTooltipMax(int original) {
        return StackSizes.getBundleTooltipMax(original);
    }
}
