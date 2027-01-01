package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ViewportEvent;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.WORLD)
public class Fog extends Feature {

    @Config(name = "Better visibility in Lava with Fire Resistance Lava", description = "If true you'll be able to see better in lava when with the Fire Resistance Effect.")
    public static Boolean betterFireResistanceLavaFog = true;
    @Config(description = "If true Nether Fog is no longer limited to 12 chunks.")
    public static Boolean betterNetherFog = true;
    @Config(min = 0d, max = 1d, description = "Render distance is multiplied by this value in the Nether. Vanilla is 0.5.")
    public static Double netherFogRatio = 0.75d;
    @Config(description = "If true, overworld fog will be use the values from the config.")
    public static Boolean overworldFog = true;
    @Config(min = 0d, max = 1d, description = "Changes fog to start closer to the player. E.g. A value of 0.5 makes fog start at half the render distance. Vanilla is 1, Pre-1.18.1 was 0.75, Pre-1.7.2 was 0.25. This disables itself if Foggy Weather is enabled.")
    public static Double overworld$fogStartRatio = 0.4d;
    @Config(max = 1d, description = "Changes fog ratio when raining. Vanilla is 1. This disables itself if Foggy Weather is enabled.")
    public static Double overworld$fogStartRatioOnRain = -0.2d;

    @OnlyIn(Dist.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onFog(ViewportEvent.RenderFog event) {
        if (!this.isEnabled())
            return;

        lavaFog(event);
        netherFog(event);
        overworldFog(event);
    }

    private void overworldFog(ViewportEvent.RenderFog event) {
        if (/*Feature.get(ClientWeather.class).isEnabled()
                ||*/ !overworldFog
                || event.isCanceled()
                || event.getCamera().getFluidInCamera() != FogType.NONE
                || (event.getMode() != FogRenderer.FogMode.FOG_TERRAIN && event.getMode() != FogRenderer.FogMode.FOG_SKY))
            return;

        if (!(event.getCamera().getEntity() instanceof LivingEntity entity))
            return;
        float rainLevel = entity.level().getRainLevel(1f);
        float ratio = overworld$fogStartRatio.floatValue();
        if (rainLevel > 0f) {
            float skyLight = entity.level().getBrightness(LightLayer.SKY, BlockPos.containing(entity.getEyePosition()));
            float skyLightRatio = skyLight / 12f;
            if (skyLightRatio > 1f)
                skyLightRatio = 1f;
            float interpolatedRatio = overworld$fogStartRatio.floatValue() * (1f - skyLightRatio)
                    + overworld$fogStartRatioOnRain.floatValue() * skyLightRatio;
            event.setNearPlaneDistance(event.getFarPlaneDistance() * (ratio - (rainLevel * (ratio - interpolatedRatio))));
        }
        else
            event.setNearPlaneDistance(event.getFarPlaneDistance() * ratio);
        event.setCanceled(true);
    }

    public void lavaFog(ViewportEvent.RenderFog event) {
        if (!betterFireResistanceLavaFog
                || event.getCamera().getFluidInCamera() != FogType.LAVA
                || event.getCamera().getEntity().isSpectator())
            return;

        Entity entity = event.getCamera().getEntity();
        if (entity instanceof LivingEntity livingEntity && livingEntity.hasEffect(MobEffects.FIRE_RESISTANCE)) {
            event.setNearPlaneDistance(-16);
            event.setFarPlaneDistance(16f);
            event.setCanceled(true);
        }
    }

    public void netherFog(ViewportEvent.RenderFog event) {
        if (!betterNetherFog
                || event.isCanceled())
            return;

        Entity entity = event.getCamera().getEntity();
        if (event.getCamera().getFluidInCamera() == FogType.NONE && entity.getEyeInFluidType().isAir() && entity.level().dimension() == Level.NETHER) {
            float renderDistance = Minecraft.getInstance().gameRenderer.getRenderDistance();
            float farPlaneDistance = (float) (renderDistance * netherFogRatio);
            //Keep the fog of Blindness and Darkness when closer. Comparing the distance keeps it smooth when the effects fade in and out
            if (hasFogEffect(entity) && event.getFarPlaneDistance() < farPlaneDistance)
                return;
            event.setNearPlaneDistance(farPlaneDistance / 10f);
            event.setFarPlaneDistance(farPlaneDistance);
            event.setCanceled(true);
        }
    }

    private static boolean hasFogEffect(Entity entity) {
        return entity instanceof LivingEntity livingEntity
                && (livingEntity.hasEffect(MobEffects.BLINDNESS) || livingEntity.hasEffect(MobEffects.DARKNESS));
    }
}
