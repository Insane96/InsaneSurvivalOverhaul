package insane96mcp.insanesurvivaloverhaul.mixin.module.effects;

import insane96mcp.insanesurvivaloverhaul.module.effects.InvisibilitySplashOnInanimates;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ThrownPotion;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownPotion.class)
public class ThrownPotionMixin_InvisibilitySplashOnInanimates {
    /**
     * Makes non-living entities invisible, as vanilla only affects living ones.
     */
    @Inject(method = "applySplash", at = @At("TAIL"))
    private void insanesurvivaloverhaul$splashInvisibilityOnInanimates(Iterable<MobEffectInstance> effects, @Nullable Entity hitEntity, CallbackInfo ci) {
        InvisibilitySplashOnInanimates.onSplash((ThrownPotion) (Object) this, effects);
    }

    /**
     * Splash Water Bottles make non-living entities visible again.
     */
    @Inject(method = "applyWater", at = @At("TAIL"))
    private void insanesurvivaloverhaul$splashWaterOnInanimates(CallbackInfo ci) {
        InvisibilitySplashOnInanimates.onWaterSplash((ThrownPotion) (Object) this);
    }
}
