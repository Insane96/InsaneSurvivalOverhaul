package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.mobs.BurnInSkyLight;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
public abstract class MobMixin_BurnInSkyLight extends LivingEntity {

    protected MobMixin_BurnInSkyLight(EntityType<? extends LivingEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    /**
     * Makes mobs burn based on the sky light they receive, instead of needing to directly see the sky.
     */
    @WrapOperation(method = "isSunBurnTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;canSeeSky(Lnet/minecraft/core/BlockPos;)Z"))
    public boolean insanesurvivaloverhaul$burnInSkyLight(Level instance, BlockPos blockPos, Operation<Boolean> original) {
        if (!Feature.isEnabled(BurnInSkyLight.class))
            return original.call(instance, blockPos);
        return instance.getBrightness(LightLayer.SKY, blockPos) >= 7;
    }
}
