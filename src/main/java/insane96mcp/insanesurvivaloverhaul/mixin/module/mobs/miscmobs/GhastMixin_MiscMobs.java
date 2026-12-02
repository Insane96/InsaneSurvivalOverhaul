package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.miscmobs;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import insane96mcp.insanesurvivaloverhaul.module.mobs.MiscMobs;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.monster.Ghast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Ghast.class)
public abstract class GhastMixin_MiscMobs {
    /**
     * Ghasts outside the Nether scream, with a sound that's unused in vanilla.
     */
    @ModifyReturnValue(method = "getAmbientSound", at = @At("RETURN"))
    private SoundEvent insanesurvivaloverhaul$screamOutsideNether(SoundEvent original) {
        return MiscMobs.isGhastPanicking((Ghast) (Object) this) ? SoundEvents.GHAST_SCREAM : original;
    }
}
