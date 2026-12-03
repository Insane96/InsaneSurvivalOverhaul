package insane96mcp.insanesurvivaloverhaul.module.blocks;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.SignText;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.BLOCKS, description = "Dyed sign text uses the actual dye color instead of a darkened one, making it easier to read.")
public class LegibleSigns extends Feature {
    /**
     * Returns the color used for non-glowing sign text, or the vanilla one (40% brightness of the dye text color) if disabled
     */
    public static int getTextColor(SignText signText, int vanillaColor) {
        if (!isEnabled(LegibleSigns.class)
                || signText.hasGlowingText())
            return vanillaColor;
        DyeColor color = signText.getColor();
        return switch (color) {
            //Black, gray and brown would be hard to read with their dye color on most signs
            case BLACK -> 0x000000;
            case GRAY -> 0x333333;
            case BROWN -> color.getTextColor();
            default -> color.getTextureDiffuseColor();
        };
    }
}
