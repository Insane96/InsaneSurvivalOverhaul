package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clienttweaks;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.clienttweaks.ClientTweaks;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SignRenderer.class)
public abstract class SignRendererMixin_ClientTweaks {
    /**
     * Non-glowing dyed sign text uses the dye color instead of a darkened one.
     */
    @ModifyReturnValue(method = "getDarkColor", at = @At("RETURN"))
    private static int insanesurvivaloverhaul$legibleSignTextColor(int original, @Local(argsOnly = true) SignText signText) {
        return ClientTweaks.getSignTextColor(signText, original);
    }
}
