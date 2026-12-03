package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanesurvivaloverhaul.module.mobs.SpiderProofBlocks;
import net.minecraft.world.entity.monster.Spider;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Spider.class)
public abstract class SpiderMixin_SpiderProofBlocks {
    /**
     * Prevents spiders from climbing certain blocks.
     */
    @ModifyExpressionValue(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/monster/Spider;horizontalCollision:Z", opcode = Opcodes.GETFIELD))
    private boolean insanesurvivaloverhaul$canClimb(boolean horizontalCollision) {
        return horizontalCollision && SpiderProofBlocks.canClimb((Spider) (Object) this);
    }
}
