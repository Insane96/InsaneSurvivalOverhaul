package insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The old Glow Block, kept only to turn the ones already in the world (and the ones placed from the item) into glowing
 * Lodestones: its block entity queues the conversion as soon as it's loaded, see {@link GlowBlockEntity#onLoad()}.
 */
public class GlowBlock extends BaseEntityBlock {
    public static final MapCodec<GlowBlock> CODEC = simpleCodec(GlowBlock::new);

    public GlowBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        // BaseEntityBlock is invisible by default: show the Lodestone model until it's converted
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GlowBlockEntity(pos, state);
    }
}
