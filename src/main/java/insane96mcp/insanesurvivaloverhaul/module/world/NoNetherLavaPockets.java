package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.levelgen.feature.configurations.SpringConfiguration;

@LoadFeature(module = ISOModules.WORLD, description = "Lava pockets in the nether are removed")
public class NoNetherLavaPockets extends Feature {
    public static boolean isLavaPocket(SpringConfiguration configuration) {
        return !configuration.requiresBlockBelow && configuration.state.is(FluidTags.LAVA);
    }
}
