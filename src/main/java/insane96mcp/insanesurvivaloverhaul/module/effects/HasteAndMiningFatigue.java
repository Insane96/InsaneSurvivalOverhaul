package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.MobEffectAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.fml.event.config.ModConfigEvent;

@LoadFeature(module = ISOModules.EFFECTS, description = "Haste and Mining Fatigue no longer affect attack speed. (Disabling this requires a Minecraft restart)")
public class HasteAndMiningFatigue extends Feature {
    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        if (!this.isEnabled())
            return;

        ((MobEffectAccessor) MobEffects.DIG_SPEED.value()).getAttributeModifiers().remove(Attributes.ATTACK_SPEED);
        ((MobEffectAccessor) MobEffects.DIG_SLOWDOWN.value()).getAttributeModifiers().remove(Attributes.ATTACK_SPEED);
    }
}
