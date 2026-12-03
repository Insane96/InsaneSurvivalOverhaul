package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.UncapMenuFps;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public class MinecraftMixin_UncapMenuFps {
    /**
     * Uses the Max Framerate option in menus too, instead of vanilla's 60 FPS cap.
     */
    @ModifyReturnValue(method = "getFramerateLimit", at = @At("RETURN"))
    private int insanesurvivaloverhaul$uncapMenuFps(int original) {
        if (!UncapMenuFps.isActive())
            return original;
        return ((Minecraft) (Object) this).getWindow().getFramerateLimit();
    }
}
