package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.module.base.Wetness;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.EntityAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Spider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

/**
 * What being wet does. When entities get wet, and for how long, is up to InsaneLib's {@link Wetness}
 */
@LoadFeature(module = ISOModules.MISC, description = "Effects of being wet. Living entities get wet with water, rain, Splash and Lingering Water Bottles, and stay wet for a while. How long can be changed in InsaneLib's config.")
public class WetEntities extends Feature {
    @Config(description = "When wet entities catch fire, the fire goes out and they dry")
    public static Boolean extinguishFire = true;

    @Config(description = "Mobs that burn in daylight don't while they're wet")
    public static Boolean preventSunBurn = true;

    @Config(description = "Spiders can't climb while they're wet")
    public static Boolean spidersCantClimb = true;

    /**
     * Before the entity ticks, so that it isn't hurt by the fire that set it ablaze since the last tick
     */
    @SubscribeEvent
    public void onLivingTick(EntityTickEvent.Pre event) {
        if (!this.isEnabled()
                || !extinguishFire
                || event.getEntity().level().isClientSide
                || !(event.getEntity() instanceof LivingEntity living)
                || living.getRemainingFireTicks() <= 0
                || Wetness.getTicks(living) <= 0
                //Already extinguished by vanilla
                || living.isInWaterRainOrBubble()
                || living.isInLava())
            return;

        //Same as vanilla, with 0 the entity would never catch fire again while still in it
        living.setRemainingFireTicks(-((EntityAccessor) living).invokeGetFireImmuneTicks());
        Wetness.dry(living);
        //Not living.playSound, as players wouldn't hear their own
        living.level().playSound(null, living.getX(), living.getY(), living.getZ(), SoundEvents.GENERIC_EXTINGUISH_FIRE, living.getSoundSource(), 0.7f, 1.6f + (living.getRandom().nextFloat() - living.getRandom().nextFloat()) * 0.4f);
    }

    public static boolean isProtectedFromSun(Mob mob) {
        return Feature.isEnabled(WetEntities.class) && preventSunBurn && Wetness.isWet(mob);
    }

    public static boolean canSpiderClimb(Spider spider) {
        return !Feature.isEnabled(WetEntities.class) || !spidersCantClimb || !Wetness.isWet(spider);
    }
}
