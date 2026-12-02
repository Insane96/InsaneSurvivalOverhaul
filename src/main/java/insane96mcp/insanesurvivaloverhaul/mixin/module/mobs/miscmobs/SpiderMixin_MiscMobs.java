package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.miscmobs;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.mobs.MiscMobs;
import net.minecraft.world.entity.monster.Spider;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Spider.class)
public abstract class SpiderMixin_MiscMobs {
    /**
     * Prevents spiders from climbing certain blocks.
     */
    @ModifyExpressionValue(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/monster/Spider;horizontalCollision:Z", opcode = Opcodes.GETFIELD))
    private boolean insanesurvivaloverhaul$canClimb(boolean horizontalCollision) {
        return horizontalCollision && MiscMobs.canSpiderClimb((Spider) (Object) this);
    }
}
