package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Animated textures (water, lava, fire, portals, ...) stop animating while the game is paused.")
public class PauseFreezesTextures extends Feature {
    /**
     * Null-safe enabled check, as the hook can run before the features are loaded
     */
    public static boolean isActive() {
        Feature feature = Feature.get(PauseFreezesTextures.class);
        return feature != null && feature.isEnabled();
    }
}
