package insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes;

import com.mojang.blaze3d.platform.Window;
import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.phys.Vec2;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.lwjgl.glfw.GLFW;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Fixes for vanilla client-side bugs and annoyances.")
public class ClientFixes extends Feature {

    @Config(description = "Animated textures (water, lava, fire, portals, ...) stop animating while the game is paused.")
    public static Boolean betterPauseFreezing = true;
    @Config(description = "Enchantment and effect levels without a translation (vanilla only has up to X) are shown as roman numerals instead of the raw translation key. Effects above level X also show their level in the inventory.")
    public static Boolean boundlessLevels = true;
    @Config(description = "Breaking item particles (e.g. a dyed leather armor breaking) are tinted like the item.")
    public static Boolean coloredCrackParticles = true;
    @Config(description = "Upwards bubble columns pop with particles and sounds at the water surface.")
    public static Boolean bubbleColumnPop = true;
    @Config(description = "End Portal blocks render their sides when exposed, instead of only the top and bottom faces.")
    public static Boolean endPortalSidesRender = true;
    @Config(description = "The Nether Portal overlay is rendered even when you have Nausea.")
    public static Boolean portalOverlayWithNausea = true;
    @Config(description = "Ghasts swell up while charging a fireball, like in Beta.")
    public static Boolean ghastChargingAnimation = true;
    @Config(description = "Non-living entities (minecarts, boats, items, ...) flagged as invisible are no longer rendered. Item Frames keep their own invisible behaviour.")
    public static Boolean inanimatesCanBeInvisible = true;
    @Config(description = "Pasting multiple lines in a sign fills the following lines. Ctrl+Shift+C copies all the sign lines.")
    public static Boolean multilineSignPaste = true;
    @Config(description = "The player in the inventory keeps following the cursor even when it's outside the game window.")
    public static Boolean inventoryPlayerFollowsCursorOutsideWindow = true;
    @Config(description = "Inventories and other screens can be opened while standing in a Nether Portal.")
    public static Boolean openScreensInNetherPortals = true;
    @Config(description = "Menus use the Max Framerate option instead of being capped at 60 FPS.")
    public static Boolean uncapMenuFps = true;

    /**
     * Null-safe enabled check, as some of the hooks (framerate limit, translations) run before the features are loaded
     */
    private static boolean isActive(Boolean option) {
        Feature feature = Feature.get(ClientFixes.class);
        return feature != null && feature.isEnabled() && option;
    }

    public static boolean doesPauseFreezeTextures() {
        return isActive(betterPauseFreezing);
    }

    public static boolean areLevelsBoundless() {
        return isActive(boundlessLevels);
    }

    public static boolean areCrackParticlesColored() {
        return isActive(coloredCrackParticles);
    }

    public static boolean doBubbleColumnsPop() {
        return isActive(bubbleColumnPop);
    }

    public static boolean doEndPortalSidesRender() {
        return isActive(endPortalSidesRender);
    }

    public static boolean isPortalOverlayRenderedWithNausea() {
        return isActive(portalOverlayWithNausea);
    }

    public static boolean isGhastChargingAnimated() {
        return isActive(ghastChargingAnimation);
    }

    public static boolean isMultilineSignPasteEnabled() {
        return isActive(multilineSignPaste);
    }

    public static boolean doesInventoryPlayerFollowCursorOutsideWindow() {
        return isActive(inventoryPlayerFollowsCursorOutsideWindow);
    }

    public static boolean canOpenScreensInNetherPortals() {
        return isActive(openScreensInNetherPortals);
    }

    public static boolean isMenuFpsUncapped() {
        return isActive(uncapMenuFps);
    }

    /**
     * Returns true if the entity is a non-living entity flagged as invisible that the local player can't see
     */
    public static boolean isHiddenInanimate(Entity entity) {
        if (!isActive(inanimatesCanBeInvisible)
                || entity instanceof LivingEntity
                //Item Frames already handle the invisible flag by rendering only the item
                || entity instanceof ItemFrame
                || !entity.isInvisible())
            return false;
        Minecraft mc = Minecraft.getInstance();
        return mc.player == null || entity.isInvisibleTo(mc.player);
    }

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

    private static final String ENCHANTMENT_LEVEL_KEY = "enchantment.level.";
    private static final String POTION_POTENCY_KEY = "potion.potency.";

    /**
     * Returns the level text for an enchantment level or potion potency translation key, or null if the key isn't one of them
     */
    public static String getLevelTranslation(String key) {
        String number;
        int offset;
        if (key.startsWith(ENCHANTMENT_LEVEL_KEY)) {
            number = key.substring(ENCHANTMENT_LEVEL_KEY.length());
            offset = 0;
        }
        //Potency is the amplifier, so 0 is level I
        else if (key.startsWith(POTION_POTENCY_KEY)) {
            number = key.substring(POTION_POTENCY_KEY.length());
            offset = 1;
        }
        else
            return null;
        int level;
        try {
            level = Integer.parseInt(number);
        }
        catch (NumberFormatException e) {
            return null;
        }
        //Vanilla shows no level for potency 0
        if (offset == 1 && level == 0)
            return "";
        return toRomanNumeral(level + offset);
    }

    private static final int[] ROMAN_VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN_SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    /**
     * Roman numeral for 1 to 3999, plain number otherwise
     */
    public static String toRomanNumeral(int number) {
        if (number <= 0 || number >= 4000)
            return Integer.toString(number);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROMAN_VALUES.length; i++) {
            while (number >= ROMAN_VALUES[i]) {
                sb.append(ROMAN_SYMBOLS[i]);
                number -= ROMAN_VALUES[i];
            }
        }
        return sb.toString();
    }

    /**
     * Counts the ticks ghasts have been charging, as vanilla only syncs whether they're charging
     */
    @SubscribeEvent
    public void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Ghast ghast)
                || !ghast.level().isClientSide
                || !(ghast instanceof IGhastChargeAnimation chargeAnimation))
            return;

        if (!ghast.isCharging())
            chargeAnimation.insanesurvivaloverhaul$setChargeTicks(0);
        else if (ghast.isAlive())
            chargeAnimation.insanesurvivaloverhaul$setChargeTicks(chargeAnimation.insanesurvivaloverhaul$getChargeTicks() + 1);
    }

    /**
     * Returns the horizontal and vertical scale of a charging ghast. Old Beta formula; vanilla only syncs the charging state 10 ticks into the charge, so those are added back
     */
    public static Vec2 getGhastChargeScale(Ghast ghast, float partialTick) {
        if (!ghast.isCharging() || !(ghast instanceof IGhastChargeAnimation chargeAnimation))
            return new Vec2(4.5f, 4.5f);
        float progress = (chargeAnimation.insanesurvivaloverhaul$getChargeTicks() + (ghast.isAlive() ? partialTick : 0f) + 10f) / 20f;
        progress = Math.clamp(progress, 0f, 1f);
        float squash = 1f / (progress * progress * progress * progress * progress * 2f + 1f);
        return new Vec2((8f + 1f / squash) / 2f, (8f + squash) / 2f);
    }
}
