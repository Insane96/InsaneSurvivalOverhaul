package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.wetentities;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.misc.WetEntities;
import net.minecraft.world.entity.monster.Spider;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Spider.class)
public abstract class SpiderMixin_WetEntities {
    /**
     * Prevents wet spiders from climbing.
     */
    @ModifyExpressionValue(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/monster/Spider;horizontalCollision:Z", opcode = Opcodes.GETFIELD))
    private boolean insanesurvivaloverhaul$canClimbWhileWet(boolean horizontalCollision) {
        return horizontalCollision && WetEntities.canSpiderClimb((Spider) (Object) this);
    }
}
