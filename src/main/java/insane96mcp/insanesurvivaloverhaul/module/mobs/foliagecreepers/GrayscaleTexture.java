package insane96mcp.insanesurvivaloverhaul.module.mobs.foliagecreepers;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;

/**
 * A grayscale copy of a texture, generated from the loaded one (so it follows resource packs) and regenerated on resource reload
 */
public class GrayscaleTexture extends SimpleTexture {
    public GrayscaleTexture(ResourceLocation sourceLocation) {
        super(sourceLocation);
    }

    @Override
    protected TextureImage getTextureImage(ResourceManager resourceManager) {
        TextureImage textureImage = TextureImage.load(resourceManager, this.location);
        try {
            NativeImage image = textureImage.getImage();
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    //ABGR, but red and blue are averaged the same, so the channel order doesn't matter
                    int color = image.getPixelRGBA(x, y);
                    int gray = ((color >> 16 & 255) + (color >> 8 & 255) + (color & 255)) / 3;
                    image.setPixelRGBA(x, y, (color & 0xFF000000) | gray << 16 | gray << 8 | gray);
                }
            }
        }
        catch (IOException ignored) {
            //The texture image holds the exception and throws it when loaded
        }
        return textureImage;
    }
}
