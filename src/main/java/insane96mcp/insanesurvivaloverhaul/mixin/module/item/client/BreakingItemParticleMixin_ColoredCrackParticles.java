package insane96mcp.insanesurvivaloverhaul.mixin.module.item.client;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.items.ColoredCrackParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BreakingItemParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BreakingItemParticle.class)
public class BreakingItemParticleMixin_ColoredCrackParticles {
    /**
     * Tints the particle with the item's first tint layer color (e.g. dyed leather armor).
     */
    @Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDDLnet/minecraft/world/item/ItemStack;)V", at = @At("TAIL"))
    private void insanesurvivaloverhaul$tintCrackParticle(ClientLevel level, double x, double y, double z, ItemStack stack, CallbackInfo ci) {
        if (!Feature.isEnabled(ColoredCrackParticles.class))
            return;
        int color = Minecraft.getInstance().getItemColors().getColor(stack, 0);
        if (color == -1)
            return;
        ((Particle) (Object) this).setColor(((color >> 16) & 0xFF) / 255f, ((color >> 8) & 0xFF) / 255f, (color & 0xFF) / 255f);
    }
}
