package insane96mcp.insanesurvivaloverhaul.setup.client;

import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones.GlowingLodestonesClient;
import insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompassalignment.LodestoneCompassAlignmentClient;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/**
 * Shows on the top right of the screen on which axes the player is aligned with a Lodestone: the glowing one looked at
 * (Glowing Lodestones) or else the one tracked by a held Lodestone Compass (Lodestone Compass Alignment).
 */
public class LodestoneAlignmentHud {
    // Orange-yellow, like Glow Berries
    private static final int TEXT_COLOR = FastColor.ARGB32.color(255, 255, 175, 40);

    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(InsaneSO.id("lodestone_alignment"), (guiGraphics, deltaTracker) -> {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            if (player == null || mc.options.hideGui)
                return;

            BlockPos target = GlowingLodestonesClient.getLookedAtGlowingLodestone(player, deltaTracker.getGameTimeDeltaPartialTick(true));
            if (target == null)
                target = LodestoneCompassAlignmentClient.getHeldLodestoneCompassTarget(player);
            if (target == null)
                return;

            Component message = getAlignmentMessage(player, target);
            int width = mc.font.width(message);
            guiGraphics.drawString(mc.font, message, guiGraphics.guiWidth() - width - 4, 4, TEXT_COLOR);
        });
    }

    /**
     * Which of the player's eye X/Y/Z coordinates match the target block's (e.g. "XZ" when standing
     * directly above/below it), or "not aligned" if none match.
     */
    private static Component getAlignmentMessage(Player player, BlockPos target) {
        BlockPos eyePos = BlockPos.containing(player.getEyePosition());

        StringBuilder axes = new StringBuilder();
        if (eyePos.getX() == target.getX())
            axes.append("X");
        if (eyePos.getY() == target.getY())
            axes.append("Y");
        if (eyePos.getZ() == target.getZ())
            axes.append("Z");

        return axes.isEmpty()
                ? Component.translatable("hud_info.glow_block_not_aligned")
                : Component.translatable("hud_info.glow_block_aligned", axes.toString());
    }
}
