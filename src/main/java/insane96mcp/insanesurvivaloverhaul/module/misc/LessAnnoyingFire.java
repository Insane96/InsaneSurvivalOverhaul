package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "The on-fire overlay is lower, and it's hidden while you're immune to fire (e.g. Fire Resistance).")
public class LessAnnoyingFire extends Feature {
    /**
     * Returns true if the on-fire overlay should not be rendered as the player is immune to fire
     */
    public static boolean shouldHideOverlay(Player player) {
        return player.hasEffect(MobEffects.FIRE_RESISTANCE)
                || player.isInvulnerableTo(player.damageSources().onFire());
    }
}
