package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, name = "Uncap menu FPS", description = "Menus use the Max Framerate option instead of being capped at 60 FPS.")
public class UncapMenuFps extends Feature {
    /**
     * Null-safe enabled check, as the hook can run before the features are loaded
     */
    public static boolean isActive() {
        Feature feature = Feature.get(UncapMenuFps.class);
        return feature != null && feature.isEnabled();
    }
}
