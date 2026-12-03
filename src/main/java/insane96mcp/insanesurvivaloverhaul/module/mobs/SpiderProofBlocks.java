package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.level.block.Block;

@LoadFeature(module = ISOModules.MOBS, description = "Spiders can't climb Glazed Terracotta. The insanesurvivaloverhaul:spiders_cant_climb block tag can be used to change the blocks.")
public class SpiderProofBlocks extends Feature {
    public static final TagKey<Block> SPIDERS_CANT_CLIMB = ISOBlockTagsProvider.create("spiders_cant_climb");

    /**
     * Returns false if any of the blocks the spider is against can't be climbed, so even a single row is enough to stop it
     */
    public static boolean canClimb(Spider spider) {
        if (!Feature.isEnabled(SpiderProofBlocks.class))
            return true;
        //Only the blocks at the sides, not the floor or the ceiling
        return spider.level().getBlockStates(spider.getBoundingBox().inflate(0.05d, -0.001d, 0.05d))
                .noneMatch(state -> state.is(SPIDERS_CANT_CLIMB));
    }
}
