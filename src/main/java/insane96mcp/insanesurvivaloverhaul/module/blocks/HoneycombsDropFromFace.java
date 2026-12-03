package insane96mcp.insanesurvivaloverhaul.module.blocks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

@LoadFeature(module = ISOModules.BLOCKS, description = "Honeycombs from sheared Beehives and Bee Nests drop out of a free face (the front one if possible) instead of spawning inside the block")
public class HoneycombsDropFromFace extends Feature {
    private static final Direction[] FACES = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};

    /**
     * Drops the honeycombs of a sheared beehive out of its front face if its neighbour isn't a full block, otherwise out of the first free face. Falls back to vanilla's drop inside the block if all the faces are obstructed
     */
    public static void dropHoneycomb(Level level, BlockPos pos) {
        ItemStack honeycombs = new ItemStack(Items.HONEYCOMB, 3);
        BlockState state = level.getBlockState(pos);
        if (state.hasProperty(BeehiveBlock.FACING)) {
            Direction front = state.getValue(BeehiveBlock.FACING);
            if (isFaceFree(level, pos, front)) {
                Block.popResourceFromFace(level, pos, front, honeycombs);
                return;
            }
        }
        for (Direction direction : FACES) {
            if (isFaceFree(level, pos, direction)) {
                Block.popResourceFromFace(level, pos, direction, honeycombs);
                return;
            }
        }
        Block.popResource(level, pos, honeycombs);
    }

    private static boolean isFaceFree(Level level, BlockPos pos, Direction direction) {
        BlockPos neighbour = pos.relative(direction);
        return !level.getBlockState(neighbour).isCollisionShapeFullBlock(level, neighbour);
    }
}
