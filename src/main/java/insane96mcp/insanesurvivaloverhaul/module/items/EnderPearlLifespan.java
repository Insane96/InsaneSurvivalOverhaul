package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@LoadFeature(module = ISOModules.ITEMS, description = "Thrown Ender Pearls break after some time, or when the chunk they're in is unloaded, so they can't be stored to teleport later (e.g. in bubble columns)")
public class EnderPearlLifespan extends Feature {
    @Config(min = 1, description = "The seconds after which thrown Ender Pearls break")
    public static Integer lifespan = 30;

    @SubscribeEvent
    public void onEnderPearlTick(EntityTickEvent.Pre event) {
        if (!(event.getEntity() instanceof ThrownEnderpearl enderPearl)
                || !(enderPearl.level() instanceof ServerLevel level)
                || !this.isEnabled()
                || enderPearl.tickCount < lifespan * 20)
            return;

        level.sendParticles(ParticleTypes.PORTAL, enderPearl.getX(), enderPearl.getY(), enderPearl.getZ(), 32, 0d, 0.5d, 0d, 1d);
        enderPearl.discard();
        event.setCanceled(true);
    }

    /**
     * The time Ender Pearls have been flying for is not saved, so the ones loaded back with the chunk are removed
     */
    @SubscribeEvent
    public void onEnderPearlLoad(EntityJoinLevelEvent event) {
        if (!event.loadedFromDisk()
                || event.getLevel().isClientSide
                || !(event.getEntity() instanceof ThrownEnderpearl)
                || !this.isEnabled())
            return;

        event.setCanceled(true);
    }
}
