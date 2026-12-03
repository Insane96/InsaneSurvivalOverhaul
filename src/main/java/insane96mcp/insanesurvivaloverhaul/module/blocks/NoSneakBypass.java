package insane96mcp.insanesurvivaloverhaul.module.blocks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

@LoadFeature(module = ISOModules.BLOCKS, description = "Sneaking no longer prevents the effects of walking on blocks (e.g. Magma Blocks damage, Turtle Eggs breaking, Slime Blocks slowdown). Blocks in the insanesurvivaloverhaul:no_sneak_bypass_blacklist block tag are not affected.")
public class NoSneakBypass extends Feature {
    public static final TagKey<Block> BLACKLIST = ISOBlockTagsProvider.create("no_sneak_bypass_blacklist");

    public static boolean isPrevented(BlockState state) {
        return Feature.isEnabled(NoSneakBypass.class) && !state.is(BLACKLIST);
    }
}
