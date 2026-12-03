package insane96mcp.insanesurvivaloverhaul.mixin.module.world.waterpush;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.world.WaterPush;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidType.class)
public class FluidTypeMixin_WaterPush {
	/**
	 * Overrides the motion scale of the water fluid type with the configured push force value
	 * from {@link WaterPush#force}, controlling how strongly water currents move entities.
	 */
	@Inject(at = @At("RETURN"), method = "motionScale", cancellable = true, remap = false)
	public void insanesurvivaloverhaul$onWaterMotionScale(Entity entity, CallbackInfoReturnable<Double> cir) {
		if (Feature.isEnabled(WaterPush.class)
				&& (Object) this == NeoForgeMod.WATER_TYPE.value())
			cir.setReturnValue(WaterPush.force);
	}
}
