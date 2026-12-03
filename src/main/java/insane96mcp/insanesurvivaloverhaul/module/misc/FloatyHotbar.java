package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Moves the hotbar up (like bedrock edition). Other mods' GUI elements should work flawlessly if registered correctly and using the correct fields")
public class FloatyHotbar extends Feature {
    @Config(min = 1, description = "Moves the hotbar this amount of pixels up")
    public static Integer pixels = 2;
    @Config(description = "Vanilla has cut the selected-slot highlight texture for ... reasons. This fixes the size of the slot selected highlight and enables a resource pack that fixes the texture.")
    public static Boolean fixSelectedSlotHighlight = true;

    @Override
    public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
        super.init(module, enabledByDefault, canBeDisabled);
        InsaneSO.addClientPack("fix_selected_slot_highlight", "Insane's Survival Overhaul Fix Selected Slot Highlight", () -> this.isEnabled() && fixSelectedSlotHighlight);
    }

    /**
     * Returns the size or position of the element, moved by {@link #pixels} if the feature is enabled
     */
    public static int raise(int original) {
        return Feature.isEnabled(FloatyHotbar.class) ? original + pixels : original;
    }

    //Render before Regenerating absorption
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void riseLeftAndRightHeight(final RenderGuiEvent.Pre event) {
        if (!this.isEnabled())
            return;

        Minecraft.getInstance().gui.leftHeight += pixels;
        Minecraft.getInstance().gui.rightHeight += pixels;
    }
}
