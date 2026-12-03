package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import insane96mcp.insanesurvivaloverhaul.module.mobs.GhastPanicOutsideNether;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.monster.Ghast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Ghast.class)
public abstract class GhastMixin_GhastPanicOutsideNether {
    /**
     * Ghasts outside the Nether scream, with a sound that's unused in vanilla.
     */
    @ModifyReturnValue(method = "getAmbientSound", at = @At("RETURN"))
    private SoundEvent insanesurvivaloverhaul$screamOutsideNether(SoundEvent original) {
        return GhastPanicOutsideNether.isPanicking((Ghast) (Object) this) ? SoundEvents.GHAST_SCREAM : original;
    }
}
