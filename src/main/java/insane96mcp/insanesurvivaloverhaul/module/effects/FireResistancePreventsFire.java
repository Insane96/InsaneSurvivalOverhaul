package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

@LoadFeature(module = ISOModules.EFFECTS, enabledByDefault = false, description = "Entities with Fire Resistance can no longer be set on fire (like bedrock edition)")
public class FireResistancePreventsFire extends Feature {
    public static boolean isFireImmune(Entity entity) {
        if (!isEnabled(FireResistancePreventsFire.class)
                || !(entity instanceof LivingEntity livingEntity))
            return false;

        return livingEntity.hasEffect(MobEffects.FIRE_RESISTANCE);
    }
}
