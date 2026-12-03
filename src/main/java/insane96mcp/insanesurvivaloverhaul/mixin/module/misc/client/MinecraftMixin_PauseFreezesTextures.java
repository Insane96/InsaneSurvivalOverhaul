package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import insane96mcp.insanesurvivaloverhaul.module.misc.PauseFreezesTextures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public class MinecraftMixin_PauseFreezesTextures {
    /**
     * Stops ticking animated textures while the game is paused.
     */
    @WrapWithCondition(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureManager;tick()V"))
    private boolean insanesurvivaloverhaul$freezeTexturesWhenPaused(TextureManager textureManager) {
        return !PauseFreezesTextures.isActive() || !((Minecraft) (Object) this).isPaused();
    }
}
