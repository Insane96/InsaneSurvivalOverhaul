package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.Pose;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@LoadFeature(module = ISOModules.MINING, description = "Changes the mining speed when prone")
public class ProneMiningSpeed extends Feature {
    @Config(min = 0, description = "When prone your mining speed is multiplied by this")
    public static Double multiplier = 0.5d;

    @SubscribeEvent
    public void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (!this.isEnabled()
                || event.getEntity().getPose() != Pose.SWIMMING)
            return;

        event.setNewSpeed(event.getNewSpeed() * multiplier.floatValue());
    }
}
