package insane96mcp.insanesurvivaloverhaul.module.misc.clienttweaks;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.CreeperRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.SignText;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Small client-side visual tweaks.")
public class ClientTweaks extends Feature {

    @Config(description = "Shields with a banner use the full resolution banner patterns instead of the low resolution shield ones.")
    public static Boolean fullresBannerShields = true;
    @Config(description = "Dyed sign text uses the actual dye color instead of a darkened one, making it easier to read.")
    public static Boolean legibleSigns = true;
    @Config(description = "The on-fire overlay is lower, and it's hidden while you're immune to fire (e.g. Fire Resistance).")
    public static Boolean lessAnnoyingFire = true;
    @Config(description = "Night Vision no longer brightens the fog color.")
    public static Boolean normalFogWithNightVision = true;
    @Config(description = "Creepers take the foliage color of the biome they're in.")
    public static Boolean foliageCreepers = true;

    private static final ResourceLocation CREEPER_TEXTURE = ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper.png");
    private static final ResourceLocation GRAYSCALE_CREEPER_TEXTURE = InsaneSO.id("textures/entity/creeper/creeper_grayscale.png");

    /**
     * Null-safe enabled check, as the hooks can run before the features are loaded
     */
    private static boolean isActive(Boolean option) {
        Feature feature = Feature.get(ClientTweaks.class);
        return feature != null && feature.isEnabled() && option;
    }

    public static boolean areBannerShieldsFullres() {
        return isActive(fullresBannerShields);
    }

    public static boolean isFireLessAnnoying() {
        return isActive(lessAnnoyingFire);
    }

    public static boolean isFogNormalWithNightVision() {
        return isActive(normalFogWithNightVision);
    }

    /**
     * Returns the color used for non-glowing sign text, or the vanilla one (40% brightness of the dye text color) if disabled
     */
    public static int getSignTextColor(SignText signText, int vanillaColor) {
        if (!isActive(legibleSigns)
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

    /**
     * Returns true if the renderer is rendering a creeper with the vanilla texture, which is tinted with the foliage color
     */
    public static boolean isFoliageCreeper(EntityRenderer<?> renderer, ResourceLocation texture) {
        return isActive(foliageCreepers)
                && renderer instanceof CreeperRenderer
                && CREEPER_TEXTURE.equals(texture);
    }

    /**
     * Returns the grayscale creeper texture, registering it on the first use
     */
    public static ResourceLocation getGrayscaleCreeperTexture() {
        TextureManager textureManager = Minecraft.getInstance().getTextureManager();
        if (textureManager.getTexture(GRAYSCALE_CREEPER_TEXTURE, null) == null)
            textureManager.register(GRAYSCALE_CREEPER_TEXTURE, new GrayscaleTexture(CREEPER_TEXTURE));
        return GRAYSCALE_CREEPER_TEXTURE;
    }

    /**
     * Tints the color with the foliage color at the entity position
     */
    public static int applyFoliageTint(LivingEntity entity, int color) {
        int foliageColor = BiomeColors.getAverageFoliageColor(entity.level(), entity.blockPosition());
        return FastColor.ARGB32.multiply(color, FastColor.ARGB32.opaque(foliageColor));
    }

    /**
     * Returns true if the on-fire overlay should not be rendered as the player is immune to fire
     */
    public static boolean shouldHideFireOverlay(Player player) {
        return player.hasEffect(MobEffects.FIRE_RESISTANCE)
                || player.isInvulnerableTo(player.damageSources().onFire());
    }
}
