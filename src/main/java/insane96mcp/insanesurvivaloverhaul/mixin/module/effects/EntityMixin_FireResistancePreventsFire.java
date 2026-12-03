package insane96mcp.insanesurvivaloverhaul.mixin.module.effects;

import insane96mcp.insanesurvivaloverhaul.module.effects.FireResistancePreventsFire;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin_FireResistancePreventsFire {
    /**
     * Makes the entity immune to fire when it has the Fire Resistance effect and the
     * {@link FireResistancePreventsFire} feature is enabled, preventing
     * entities from being set on fire at all (matching Bedrock Edition behaviour).
     */
    @Inject(at = @At(value = "RETURN"), method = "fireImmune", cancellable = true)
    private void insanesurvivaloverhaul$onFireImmune(CallbackInfoReturnable<Boolean> cir) {
        if (FireResistancePreventsFire.isFireImmune((Entity) (Object) this))
            cir.setReturnValue(true);
    }
}
