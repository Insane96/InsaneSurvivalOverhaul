package insane96mcp.insanesurvivaloverhaul.mixin.module.movement;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.movement.VehicleBreaking;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VehicleEntity.class)
public class VehicleEntityMixin_VehicleBreaking {
    /**
     * Replaces the hardcoded damage threshold (40.0) required to break a vehicle with the configurable value from {@link VehicleBreaking#damageRequired}.
     */
    @ModifyExpressionValue(method = "hurt", at = @At(value = "CONSTANT", args = "floatValue=40.0"))
    public float insanesurvivaloverhaul$damageToBreak(float damageToBreak) {
        if (!Feature.isEnabled(VehicleBreaking.class))
            return damageToBreak;
        return VehicleBreaking.damageRequired * 10f;
    }
}
