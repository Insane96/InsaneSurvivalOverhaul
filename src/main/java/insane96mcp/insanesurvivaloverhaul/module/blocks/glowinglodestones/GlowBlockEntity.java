package insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class GlowBlockEntity extends BlockEntity {
    public GlowBlockEntity(BlockPos pos, BlockState state) {
        super(GlowingLodestones.GLOW_BLOCK_ENTITY.get(), pos, state);
    }

    /**
     * Called when the block entity is added to a loaded level (chunk loaded or block placed), even outside the
     * simulation distance. Queues the conversion to a glowing Lodestone, done at the end of the level tick as changing
     * blocks while block entities are being loaded is not safe.
     */
    @Override
    public void onLoad() {
        super.onLoad();
        // Even if the feature is disabled, see GlowingLodestones#onLevelTick
        if (this.level instanceof ServerLevel serverLevel)
            GlowingLodestones.queueGlowBlockConversion(serverLevel, this.worldPosition);
    }
}
