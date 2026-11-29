package insane96mcp.insanesurvivaloverhaul.mixin.module.sleep.tiredness;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.Tiredness;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.levelgen.PhantomSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PhantomSpawner.class)
public class PhantomSpawnerMixin_Tiredness {
    /**
     * Marks the phantoms spawned by the Phantom Spawner as spawned by tiredness
     */
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EntityType;create(Lnet/minecraft/world/level/Level;)Lnet/minecraft/world/entity/Entity;"))
    private Entity insanesurvivaloverhaul$markTirednessPhantom(Entity original) {
        Tiredness.markTirednessPhantom(original);
        return original;
    }
}
