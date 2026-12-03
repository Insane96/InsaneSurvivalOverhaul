package insane96mcp.insanesurvivaloverhaul.module.mobs.ghastcharginganimation;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.phys.Vec2;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MOBS, description = "Ghasts swell up while charging a fireball, like in Beta.")
public class GhastChargingAnimation extends Feature {
    /**
     * Counts the ticks ghasts have been charging, as vanilla only syncs whether they're charging
     */
    @SubscribeEvent
    public void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Ghast ghast)
                || !ghast.level().isClientSide
                || !(ghast instanceof IGhastChargeAnimation chargeAnimation))
            return;

        if (!ghast.isCharging())
            chargeAnimation.insanesurvivaloverhaul$setChargeTicks(0);
        else if (ghast.isAlive())
            chargeAnimation.insanesurvivaloverhaul$setChargeTicks(chargeAnimation.insanesurvivaloverhaul$getChargeTicks() + 1);
    }

    /**
     * Returns the horizontal and vertical scale of a charging ghast. Old Beta formula; vanilla only syncs the charging state 10 ticks into the charge, so those are added back
     */
    public static Vec2 getScale(Ghast ghast, float partialTick) {
        if (!ghast.isCharging() || !(ghast instanceof IGhastChargeAnimation chargeAnimation))
            return new Vec2(4.5f, 4.5f);
        float progress = (chargeAnimation.insanesurvivaloverhaul$getChargeTicks() + (ghast.isAlive() ? partialTick : 0f) + 10f) / 20f;
        progress = Math.clamp(progress, 0f, 1f);
        float squash = 1f / (progress * progress * progress * progress * progress * 2f + 1f);
        return new Vec2((8f + 1f / squash) / 2f, (8f + squash) / 2f);
    }
}
