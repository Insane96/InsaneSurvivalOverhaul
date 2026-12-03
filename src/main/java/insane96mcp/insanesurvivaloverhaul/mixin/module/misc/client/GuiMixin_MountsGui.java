package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.MountsGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class GuiMixin_MountsGui {
    @Shadow
    @Final
    private Minecraft minecraft;

    /**
     * Fixes vehicle health being capped to 30
     */
    @Definition(id = "i", local = @Local(type = int.class))
    @Expression("i > 30")
    @ModifyExpressionValue(method = "getVehicleMaxHearts", at = @At("MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$onMaxHealthCheck(boolean original) {
        if (!Feature.isEnabled(MountsGui.class))
            return original;
        return false;
    }

    /**
     * Forces the food level bar to always render while mounted, even when the mount's
     * jump bar is active, so the player's hunger is always visible.
     */
    @Definition(id = "l2", local = @Local(type = int.class))
    @Expression("l2 == 0")
    @WrapOperation(method = "renderFoodLevel", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$alwaysRenderFoodWhileMounted(int left, int right, Operation<Boolean> original, @Local LivingEntity mount) {
        if (!Feature.isEnabled(MountsGui.class))
            return original.call(left, right);
        return true;
    }

    /**
     * Hides the jump meter when the mount's jump scale is 0 (not charging a jump),
     * preventing an empty jump bar from showing while riding.
     */
    @Definition(id = "playerrideablejumping", local = @Local(type = PlayerRideableJumping.class))
    @Expression("playerrideablejumping != null")
    @WrapOperation(method = "maybeRenderJumpMeter", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$hideEmptyJumpMeter(Object left, Object right, Operation<Boolean> original) {
        if (!Feature.isEnabled(MountsGui.class))
            return original.call(left, right);
        //noinspection DataFlowIssue
        return original.call(left, right) && (minecraft.player.getJumpRidingScale() > 0);
    }
}
