package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@LoadFeature(module = ISOModules.MOBS, description = "Changes to Iron Golems")
public class IronGolems extends Feature {
    @Config(description = "Iron Golems no longer deal randomized damage, but fixed attack_damage attribute damage instead")
    public static Boolean fixedDamage = true;

    @Config(description = "Iron Golems only drop Iron when killed by the player")
    public static Boolean ironRequiresPlayer = true;

    @SubscribeEvent
    public void onLivingDrop(LivingDropsEvent event) {
        if (!this.isEnabled()
                || !ironRequiresPlayer
                || !(event.getEntity() instanceof IronGolem)
                || event.getSource().getEntity() instanceof Player)
            return;

        event.getDrops().removeIf(itemEntity -> itemEntity.getItem().is(Items.IRON_INGOT));
    }
}
