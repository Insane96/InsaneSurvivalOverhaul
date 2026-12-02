package insane96mcp.insanesurvivaloverhaul.mixin.module.movement.minecarts;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Minecarts;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.AbstractMinecartContainer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractMinecartContainer.class)
public abstract class AbstractMinecartContainerMixin_Minecarts {

    /**
     * Uses the same friction as the other minecarts.
     */
    @ModifyExpressionValue(method = "applyNaturalSlowdown", at = @At(value = "CONSTANT", args = "floatValue=0.98"))
    private float insanesurvivaloverhaul$uniformFriction(float friction) {
        return Minecarts.hasUniformSpeed((AbstractMinecart) (Object) this) ? Minecarts.uniformSpeedRetention.floatValue() : friction;
    }

    /**
     * The emptier the container, the less speed is lost: always treat it as full (15) to have no bonus.
     */
    @ModifyExpressionValue(method = "applyNaturalSlowdown", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;getRedstoneSignalFromContainer(Lnet/minecraft/world/Container;)I"))
    private int insanesurvivaloverhaul$ignoreFullness(int redstoneSignal) {
        return Minecarts.hasUniformSpeed((AbstractMinecart) (Object) this) ? 15 : redstoneSignal;
    }
}
