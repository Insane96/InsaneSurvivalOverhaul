package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.client.endportalsides;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.EndPortalSides;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TheEndPortalBlockEntity.class)
public class TheEndPortalBlockEntityMixin_EndPortalSides {
    /**
     * Renders every End Portal face that isn't covered by another portal or an occluding block, instead of only the top and bottom ones.
     * End Gateways override this method, so they're not affected.
     */
    @ModifyReturnValue(method = "shouldRenderFace", at = @At("RETURN"))
    private boolean insanesurvivaloverhaul$renderExposedSides(boolean original, @Local(argsOnly = true) Direction face) {
        TheEndPortalBlockEntity portal = (TheEndPortalBlockEntity) (Object) this;
        Level level = portal.getLevel();
        if (level == null
                || !Feature.isEnabled(EndPortalSides.class))
            return original;
        BlockPos pos = portal.getBlockPos();
        BlockState state = portal.getBlockState();
        BlockPos neighbour = pos.relative(face);
        return !level.getBlockState(neighbour).is(state.getBlock())
                && Block.shouldRenderFace(state, level, pos, face, neighbour);
    }
}
