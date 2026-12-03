package insane96mcp.insanesurvivaloverhaul.module.misc.discretenametags;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@LoadFeature(module = ISOModules.MISC, description = "Player name tags are not visible through walls. Can also be disabled per world with the insanesurvivaloverhaul:discrete_name_tags game rule.")
public class DiscreteNameTags extends Feature {
    public static final GameRules.Key<GameRules.BooleanValue> RULE_DISCRETE_NAME_TAGS = GameRules.register("insanesurvivaloverhaul:discrete_name_tags", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true, (server, booleanValue) -> {
        for (ServerPlayer serverPlayer : server.getPlayerList().getPlayers()) {
            ClientboundDiscreteNameTagsPacket.sync(booleanValue.get(), serverPlayer);
        }
    }));

    /**
     * The value of the game rule, synced to the client
     */
    public static boolean gameRuleValue = true;

    public static boolean areActive() {
        return Feature.isEnabled(DiscreteNameTags.class) && gameRuleValue;
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        ClientboundDiscreteNameTagsPacket.sync(event.getEntity().level().getGameRules().getBoolean(RULE_DISCRETE_NAME_TAGS), (ServerPlayer) event.getEntity());
    }
}
