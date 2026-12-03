package insane96mcp.insanesurvivaloverhaul.module.misc;

import com.mojang.blaze3d.platform.Window;
import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec2;
import net.neoforged.fml.config.ModConfig;
import org.lwjgl.glfw.GLFW;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "The player in the inventory keeps following the cursor even when it's outside the game window.")
public class InventoryPlayerFollowsCursor extends Feature {
    /**
     * Returns the cursor position in GUI coordinates read straight from GLFW, as vanilla's mouse position stops updating once the cursor leaves the window
     */
    public static Vec2 getGuiCursorPos() {
        Window window = Minecraft.getInstance().getWindow();
        double[] x = new double[1];
        double[] y = new double[1];
        GLFW.glfwGetCursorPos(window.getWindow(), x, y);
        return new Vec2((float) (x[0] * window.getGuiScaledWidth() / window.getScreenWidth()), (float) (y[0] * window.getGuiScaledHeight() / window.getScreenHeight()));
    }
}
