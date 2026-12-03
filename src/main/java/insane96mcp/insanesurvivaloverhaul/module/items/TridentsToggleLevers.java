package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;

@LoadFeature(module = ISOModules.ITEMS, description = "Thrown Tridents toggle the Levers they hit")
public class TridentsToggleLevers extends Feature {
    /**
     * Levers have no collision, so tridents go through them and hit the block they're attached to
     */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTridentImpact(ProjectileImpactEvent event) {
        if (!this.isEnabled()
                || !(event.getProjectile() instanceof ThrownTrident trident)
                || trident.level().isClientSide
                || !(event.getRayTraceResult() instanceof BlockHitResult hitResult))
            return;

        Level level = trident.level();
        BlockPos pos = hitResult.getBlockPos().relative(hitResult.getDirection());
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof LeverBlock lever)
                || !trident.mayInteract(level, pos)
                || !state.getShape(level, pos).bounds().move(pos).inflate(1d / 16d).contains(hitResult.getLocation()))
            return;
        lever.pull(state, level, pos, null);
    }
}
