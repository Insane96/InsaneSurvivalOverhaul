package insane96mcp.insanesurvivaloverhaul.module.effects;

import com.mojang.serialization.Codec;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;

@LoadFeature(module = ISOModules.EFFECTS, description = "Splash Potions of Invisibility make Item Frames, Armor Stands, Minecarts, Boats and other non-living entities permanently invisible. They become visible again if they get wet (water, rain or Splash Water Bottles).")
public class InvisibilitySplashOnInanimates extends Feature {
    /**
     * Marks the non-living entities made invisible by a splash potion, to not reveal the ones that are invisible for other reasons (e.g. commands)
     */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> SPLASHED_INVISIBILITY =
            ISORegistries.ATTACHMENT_TYPES.register("splashed_invisibility", () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL, splashedInvisibility -> splashedInvisibility)
                    .build());

    private static List<Entity> getSplashedInanimates(ThrownPotion potion) {
        //Same area as the living entities affected by splash potions
        return potion.level().getEntities(potion, potion.getBoundingBox().inflate(4d, 2d, 4d),
                entity -> (!(entity instanceof LivingEntity) || entity instanceof ArmorStand)
                        && !(entity instanceof PartEntity<?>)
                        && potion.distanceToSqr(entity) < 16d);
    }

    /**
     * Makes the non-living entities around the splash potion invisible, if it has the Invisibility effect
     */
    public static void onSplash(ThrownPotion potion, Iterable<MobEffectInstance> effects) {
        if (!isEnabled(InvisibilitySplashOnInanimates.class))
            return;
        for (MobEffectInstance effect : effects) {
            if (!effect.is(MobEffects.INVISIBILITY))
                continue;
            for (Entity entity : getSplashedInanimates(potion)) {
                if (entity.isInvisible())
                    continue;
                entity.setInvisible(true);
                entity.setData(SPLASHED_INVISIBILITY, true);
            }
            return;
        }
    }

    /**
     * Splash Water Bottles reveal the non-living entities made invisible by splash potions
     */
    public static void onWaterSplash(ThrownPotion potion) {
        getSplashedInanimates(potion).forEach(InvisibilitySplashOnInanimates::revealSplashedInanimate);
    }

    private static void revealSplashedInanimate(Entity entity) {
        if (entity.removeData(SPLASHED_INVISIBILITY) != null)
            entity.setInvisible(false);
    }

    private static boolean isWet(Entity entity) {
        return entity.isInWaterRainOrBubble()
                //Item Frames and Paintings never update if they're in water
                || entity.level().getFluidState(entity.blockPosition()).is(FluidTags.WATER);
    }

    @SubscribeEvent
    public void onInvisibleInanimateTick(EntityTickEvent.Post event) {
        Entity entity = event.getEntity();
        if (entity.level().isClientSide
                || !entity.isInvisible()
                || !entity.hasData(SPLASHED_INVISIBILITY)
                || !isWet(entity))
            return;
        revealSplashedInanimate(entity);
    }

    /**
     * Most non-living entities don't save if they're invisible
     */
    @SubscribeEvent
    public void onInvisibleInanimateJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide
                || !this.isEnabled()
                || !event.getEntity().hasData(SPLASHED_INVISIBILITY))
            return;
        event.getEntity().setInvisible(true);
    }
}
