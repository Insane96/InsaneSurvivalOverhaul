package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.setup.ILAttributes;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

@LoadFeature(module = ISOModules.MINING, description = "Changes the mining speed when off ground")
public class OffGroundMiningSpeed extends Feature {
    @Config(min = 1d, description = "The speed divider when off ground. Vanilla is 5")
    public static Double divider = 3d;

    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        //Apply the new values to online players. Config events may be fired off the server thread
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null)
            server.execute(() -> server.getPlayerList().getPlayers().forEach(this::applyMiningSpeed));
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        this.applyMiningSpeed(event.getEntity());
    }

    @SubscribeEvent
    public void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        this.applyMiningSpeed(event.getEntity());
    }

    /**
     * Sets the off ground mining speed base value from the config, or back to the attribute default if the feature is disabled
     */
    private void applyMiningSpeed(Player player) {
        AttributeInstance attribute = player.getAttribute(ILAttributes.OFF_GROUND_MINING_SPEED);
        if (attribute != null)
            attribute.setBaseValue(this.isEnabled() ? 1d / divider : ILAttributes.OFF_GROUND_MINING_SPEED.value().getDefaultValue());
    }
}
