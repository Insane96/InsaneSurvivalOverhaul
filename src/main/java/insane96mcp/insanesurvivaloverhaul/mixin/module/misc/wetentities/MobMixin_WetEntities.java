package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.wetentities;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.WetEntities;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
public abstract class MobMixin_WetEntities {
    /**
     * Wet mobs don't burn in daylight, even if they're no longer touching water.
     */
    @ModifyExpressionValue(method = "isSunBurnTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;isInWaterRainOrBubble()Z"))
    private boolean insanesurvivaloverhaul$wetMobsDontBurn(boolean original) {
        return original || WetEntities.isProtectedFromSun((Mob) (Object) this);
    }
}
