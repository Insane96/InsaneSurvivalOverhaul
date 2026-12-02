package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clientfixes;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.ClientFixes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public class MinecraftMixin_ClientFixes {
    /**
     * Stops ticking animated textures while the game is paused.
     */
    @WrapWithCondition(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureManager;tick()V"))
    private boolean insanesurvivaloverhaul$freezeTexturesWhenPaused(TextureManager textureManager) {
        return !ClientFixes.doesPauseFreezeTextures() || !((Minecraft) (Object) this).isPaused();
    }

    /**
     * Uses the Max Framerate option in menus too, instead of vanilla's 60 FPS cap.
     */
    @ModifyReturnValue(method = "getFramerateLimit", at = @At("RETURN"))
    private int insanesurvivaloverhaul$uncapMenuFps(int original) {
        if (!ClientFixes.isMenuFpsUncapped())
            return original;
        return ((Minecraft) (Object) this).getWindow().getFramerateLimit();
    }
}
