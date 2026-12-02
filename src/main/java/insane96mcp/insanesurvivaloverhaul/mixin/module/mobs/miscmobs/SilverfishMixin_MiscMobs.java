package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.miscmobs;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import insane96mcp.insanesurvivaloverhaul.module.mobs.MiscMobs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Silverfish;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Silverfish.class)
public abstract class SilverfishMixin_MiscMobs {
    /**
     * Silverfish have a step sound, but vanilla never plays it as their movement only emits game events.
     */
    @ModifyReturnValue(method = "getMovementEmission", at = @At("RETURN"))
    private Entity.MovementEmission insanesurvivaloverhaul$playStepSound(Entity.MovementEmission original) {
        return MiscMobs.doSilverfishPlayStepSound() ? Entity.MovementEmission.ALL : original;
    }
}
