package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.GuiAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, name = "Fix mounts GUI", description = "Hunger will be rendered even when the player is riding an entity. Also hides the jump bar unless jumping (showing the XP bar)")
public class MountsGui extends Feature {
    /**
     * Replaces the vanilla experience bar layer to also show XP while riding a mount
     * that has no active jump charge, so the XP bar is visible when the jump meter is hidden.
     * Runs at NORMAL priority so mods that cancel this layer at HIGHER priority (e.g. RuneEnchanting
     * disabling XP entirely) are respected automatically, since a cancelled event isn't delivered here.
     */
    @SubscribeEvent
    public void showXpBarWhileMounted(final RenderGuiLayerEvent.Pre event) {
        if (!this.isEnabled() || !event.getName().equals(VanillaGuiLayers.EXPERIENCE_BAR))
            return;

        event.setCanceled(true);
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null
                && (player.jumpableVehicle() == null || player.getJumpRidingScale() == 0)
                && Minecraft.getInstance().gameMode.hasExperience()) {
            int x = event.getGuiGraphics().guiWidth() / 2 - 91;
            ((GuiAccessor) Minecraft.getInstance().gui).callRenderExperienceBar(event.getGuiGraphics(), x);
        }
    }
}
