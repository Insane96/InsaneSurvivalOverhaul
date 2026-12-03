package insane96mcp.insanesurvivaloverhaul.mixin.accessor;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Entity.class)
public interface EntityAccessor {
    @Invoker
    void invokePlayStepSound(BlockPos pos, BlockState state);

    @Invoker
    int invokeGetFireImmuneTicks();
}
