package insane96mcp.insanesurvivaloverhaul.mixin.module.sleep.tiredness;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.Tiredness;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.level.ServerLevelAccessor;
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

    /**
     * Makes the phantoms spawned by tiredness bigger based on the Tired level of the player they spawned for. Done after finalizeSpawn as it resets the size.
     * NeoForge's MethodRedirector coremod replaces the Phantom#finalizeSpawn call with EventHooks#finalizeMobSpawn at class load, before mixins are applied, so that's the call to wrap
     */
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/event/EventHooks;finalizeMobSpawn(Lnet/minecraft/world/entity/Mob;Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;"))
    private SpawnGroupData insanesurvivaloverhaul$growTirednessPhantom(Mob mob, ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnGroupData, Operation<SpawnGroupData> original, @Local ServerPlayer player) {
        SpawnGroupData result = original.call(mob, level, difficulty, spawnType, spawnGroupData);
        if (mob instanceof Phantom phantom)
            Tiredness.growTirednessPhantom(phantom, player);
        return result;
    }
}
