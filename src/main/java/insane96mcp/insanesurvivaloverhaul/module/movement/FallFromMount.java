package insane96mcp.insanesurvivaloverhaul.module.movement;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@LoadFeature(module = ISOModules.MOVEMENT, description = "Entities hit while on a mount have a chance to fall from it")
public class FallFromMount extends Feature {
    public static final DeferredHolder<SoundEvent, SoundEvent> FALL_FROM_MOUNT = ISORegistries.SOUND_EVENTS.register("fall_from_mount", () -> SoundEvent.createVariableRangeEvent(InsaneSO.id("fall_from_mount")));

    @Config(min = 0, max = 1, description = "The chance to fall when hit")
    public static Double chance = 0.2d;
    @Config(description = "If true, only players can fall from their mount")
    public static Boolean playersOnly = true;

    @SubscribeEvent
    public void onHit(LivingDamageEvent.Pre event) {
        if (!this.isEnabled()
                || !event.getEntity().isPassenger()
                || !(event.getSource().getEntity() instanceof LivingEntity)
                || event.getEntity().level().isClientSide
                || (playersOnly && !(event.getEntity() instanceof Player)))
            return;

        if (event.getEntity().getRandom().nextFloat() < chance) {
            event.getEntity().stopRiding();
            event.getEntity().level().playSound(null, event.getEntity(), FALL_FROM_MOUNT.get(), event.getEntity().getSoundSource(), 1f, 0.5f);
        }
    }
}
