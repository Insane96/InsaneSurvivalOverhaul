package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;

@LoadFeature(module = ISOModules.ITEMS, description = "Changes the damage taken when teleporting with an Ender Pearl")
public class EnderPearlDamage extends Feature {
    @Config(min = 0, description = "Damage taken when teleporting with an Ender Pearl. Vanilla is 5.")
    public static Double amount = 1d;

    @SubscribeEvent
    public void onEnderPearlLand(EntityTeleportEvent.EnderPearl event) {
        if (!this.isEnabled())
            return;

        event.setAttackDamage(amount.floatValue());
    }
}
