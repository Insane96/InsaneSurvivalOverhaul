package insane96mcp.insanesurvivaloverhaul.module.mobs.foliagecreepers;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.CreeperRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MOBS, description = "Creepers take the foliage color of the biome they're in.")
public class FoliageCreepers extends Feature {
    private static final ResourceLocation CREEPER_TEXTURE = ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper.png");
    private static final ResourceLocation GRAYSCALE_CREEPER_TEXTURE = InsaneSO.id("textures/entity/creeper/creeper_grayscale.png");

    /**
     * Returns true if the renderer is rendering a creeper with the vanilla texture, which is tinted with the foliage color
     */
    public static boolean isFoliageCreeper(EntityRenderer<?> renderer, ResourceLocation texture) {
        return isEnabled(FoliageCreepers.class)
                && renderer instanceof CreeperRenderer
                && CREEPER_TEXTURE.equals(texture);
    }

    /**
     * Returns the grayscale creeper texture, registering it on the first use
     */
    public static ResourceLocation getGrayscaleTexture() {
        TextureManager textureManager = Minecraft.getInstance().getTextureManager();
        if (textureManager.getTexture(GRAYSCALE_CREEPER_TEXTURE, null) == null)
            textureManager.register(GRAYSCALE_CREEPER_TEXTURE, new GrayscaleTexture(CREEPER_TEXTURE));
        return GRAYSCALE_CREEPER_TEXTURE;
    }

    /**
     * Tints the color with the foliage color at the entity position
     */
    public static int applyTint(LivingEntity entity, int color) {
        int foliageColor = BiomeColors.getAverageFoliageColor(entity.level(), entity.blockPosition());
        return FastColor.ARGB32.multiply(color, FastColor.ARGB32.opaque(foliageColor));
    }
}
