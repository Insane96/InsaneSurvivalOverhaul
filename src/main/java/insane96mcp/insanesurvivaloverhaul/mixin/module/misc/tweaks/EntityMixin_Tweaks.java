package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.tweaks;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.Tweaks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin_Tweaks {
    /**
     * True only while the block the entity is walking on runs its step on effects
     */
    @Unique
    private boolean insanesurvivaloverhaul$ignoreSneaking;

    @Shadow
    public abstract boolean isSteppingCarefully();

    /**
     * Makes blocks see sneaking entities as not sneaking when walked on.
     */
    @WrapOperation(method = "move", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;stepOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;)V"))
    private void insanesurvivaloverhaul$noSneakBypass(Block block, Level level, BlockPos pos, BlockState state, Entity entity, Operation<Void> original) {
        this.insanesurvivaloverhaul$ignoreSneaking = this.isSteppingCarefully() && Tweaks.isSneakBypassPrevented(state);
        try {
            original.call(block, level, pos, state, entity);
        }
        finally {
            this.insanesurvivaloverhaul$ignoreSneaking = false;
        }
    }

    /**
     * This is also used by sculk sensors and wardens to ignore the vibrations of sneaking entities, so it must not be changed outside of the step on effects.
     */
    @ModifyReturnValue(method = "isSteppingCarefully", at = @At("RETURN"))
    private boolean insanesurvivaloverhaul$ignoreSneakingOnStep(boolean original) {
        return original && !this.insanesurvivaloverhaul$ignoreSneaking;
    }
}
