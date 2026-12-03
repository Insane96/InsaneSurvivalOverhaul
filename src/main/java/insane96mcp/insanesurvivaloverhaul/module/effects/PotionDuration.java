package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.MobEffectInstanceAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.fml.event.config.ModConfigEvent;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

@LoadFeature(module = ISOModules.EFFECTS, description = "Changes the duration of potions")
public class PotionDuration extends Feature {
    @Config(min = 0, description = "Multiplier for the duration of potions. Doesn't affect instantaneous effects.")
    public static Double multiplier = 2d;
    @Config(description = "Effects whose duration in potions isn't changed by 'Multiplier'.")
    public static List<String> blacklist = List.of("insanesurvivaloverhaul:back_to_spawn");

    //Durations are always computed from the original ones, as readConfig is called again on each config reload
    private static final Map<MobEffectInstance, Integer> ORIGINAL_DURATIONS = new IdentityHashMap<>();

    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        for (Potion potion : BuiltInRegistries.POTION) {
            potion.getEffects().forEach(mobEffectInstance -> {
                if (mobEffectInstance.getEffect().value().isInstantenous())
                    return;
                int originalDuration = ORIGINAL_DURATIONS.computeIfAbsent(mobEffectInstance, MobEffectInstance::getDuration);
                boolean blacklisted = blacklist.contains(BuiltInRegistries.MOB_EFFECT.getKey(mobEffectInstance.getEffect().value()).toString());
                int duration = this.isEnabled() && !blacklisted ? (int) (originalDuration * multiplier) : originalDuration;
                ((MobEffectInstanceAccessor) mobEffectInstance).setDuration(duration);
            });
        }
    }
}
