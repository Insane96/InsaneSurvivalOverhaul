package insane96mcp.insanesurvivaloverhaul.module.misc;

import com.mojang.serialization.Codec;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.MobEffectAccessor;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.MobEffectInstanceAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

@LoadFeature(module = ISOModules.MISC, description = "Various changes to potions and effects")
public class PotionsAndEffects extends Feature {
    /**
     * Marks the non-living entities made invisible by a splash potion, to not reveal the ones that are invisible for other reasons (e.g. commands)
     */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> SPLASHED_INVISIBILITY =
            ISORegistries.ATTACHMENT_TYPES.register("splashed_invisibility", () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL, splashedInvisibility -> splashedInvisibility)
                    .build());

    @Config(min = 1, description = "Poison will damage the player every this ticks at level I. Vanilla is 25.")
    public static Integer poisonDamageSpeed = 60;
    @Config(description = "Changes Strength and Weakness +/-3 damage per level to +/-20% damage per level. (Requires a Minecraft restart)")
    public static Boolean betterStrengthAndWeakness = true;
    @Config(description = "Changes Mining fatigue and haste to no longer affects attack speed. (Requires a Minecraft restart)")
    public static Boolean betterHasteAndMiningFatigue = true;
    @Config(description = "Changes Healing and Harm potions to both heal/damage 4 per level.")
    public static Boolean streamlineHealAndHarmPotions = true;
    @Config(description = "Regeneration will regenerate health every this ticks at level I. Vanilla is 50.")
    public static Integer regenerationBaseSpeed = 50;
    @Config(description = "The strength used to throw splash potions. Vanilla is 0.5")
    public static Double splashPotionThrowStrength = 0.8d;
    @Config(description = "If true, entities will no longer be set on fire if have Fire Resistance (like bedrock edition)")
    public static Boolean preventFireWithResistance = false;
    @Config(description = "Splash potions will always be 2/3 effective compared to drinkable ones but will also apply the full effect duration when thrown regardless of the distance.")
    public static Boolean streamlineSplashPotions = true;
    @Config(min = 0, description = "Multiplier for the duration of potions. Doesn't affect instantaneous effects.")
    public static Double potionDurationMultiplier = 2d;
    @Config(description = "Effects whose duration in potions isn't changed by 'Potion Duration Multiplier'.")
    public static List<String> potionDurationMultiplierBlacklist = List.of("insanesurvivaloverhaul:back_to_spawn");

    @Config(description = "Splash Potions of Invisibility make Item Frames, Armor Stands, Minecarts, Boats and other non-living entities permanently invisible. They become visible again if they get wet (water, rain or Splash Water Bottles).")
    public static Boolean invisibilitySplashOnInanimates = true;

    public static float STREAMLINE_SPLASH_POTION_MULTIPLIER = 0.667f;

    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        if (betterStrengthAndWeakness) {
            MobEffects.DAMAGE_BOOST.value().addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.withDefaultNamespace("effect.strength"), 0.2D, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
            MobEffects.WEAKNESS.value().addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.withDefaultNamespace("effect.weakness"), -0.2D, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        }
        if (betterHasteAndMiningFatigue) {
            ((MobEffectAccessor) MobEffects.DIG_SPEED.value()).getAttributeModifiers().remove(Attributes.ATTACK_SPEED);
            ((MobEffectAccessor) MobEffects.DIG_SLOWDOWN.value()).getAttributeModifiers().remove(Attributes.ATTACK_SPEED);
        }
        for (Potion potion : BuiltInRegistries.POTION) {
            potion.getEffects().forEach(mobEffectInstance -> {
                if (mobEffectInstance.getEffect().value().isInstantenous())
                    return;
                int originalDuration = ORIGINAL_POTION_DURATIONS.computeIfAbsent(mobEffectInstance, MobEffectInstance::getDuration);
                boolean blacklisted = potionDurationMultiplierBlacklist.contains(BuiltInRegistries.MOB_EFFECT.getKey(mobEffectInstance.getEffect().value()).toString());
                int duration = this.isEnabled() && !blacklisted ? (int) (originalDuration * potionDurationMultiplier) : originalDuration;
                ((MobEffectInstanceAccessor) mobEffectInstance).setDuration(duration);
            });
        }
    }

    //Durations are always computed from the original ones, as readConfig is called again on each config reload
    private static final Map<MobEffectInstance, Integer> ORIGINAL_POTION_DURATIONS = new IdentityHashMap<>();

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
    public static void splashInvisibilityOnInanimates(ThrownPotion potion, Iterable<MobEffectInstance> effects) {
        if (!isEnabled(PotionsAndEffects.class)
                || !invisibilitySplashOnInanimates)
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
    public static void splashWaterOnInanimates(ThrownPotion potion) {
        getSplashedInanimates(potion).forEach(PotionsAndEffects::revealSplashedInanimate);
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
                || !invisibilitySplashOnInanimates
                || !event.getEntity().hasData(SPLASHED_INVISIBILITY))
            return;
        event.getEntity().setInvisible(true);
    }

    public static boolean isFireImmune(Entity entity) {
        if (!isEnabled(PotionsAndEffects.class)
                || !preventFireWithResistance
                || !(entity instanceof LivingEntity livingEntity))
            return false;

        return livingEntity.hasEffect(MobEffects.FIRE_RESISTANCE);
    }

    public static int getRegenSpeed(int original) {
        return isEnabled(PotionsAndEffects.class) ? regenerationBaseSpeed : original;
    }

    public static int getPoisonDamageSpeed(int original) {
        return isEnabled(PotionsAndEffects.class) ? poisonDamageSpeed : original;
    }

    public static boolean streamlineSplashPotions() {
        return Feature.isEnabled(PotionsAndEffects.class) && streamlineSplashPotions;
    }
}