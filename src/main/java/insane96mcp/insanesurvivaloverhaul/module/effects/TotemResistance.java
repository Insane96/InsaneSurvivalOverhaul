package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.event.entity.living.LivingUseTotemEvent;

@LoadFeature(module = ISOModules.EFFECTS, description = "The Totem of Undying gives Resistance IV for 5.5 seconds")
public class TotemResistance extends Feature {
    //Lowest priority so it runs only if no other mod cancelled the totem use
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTotemUse(LivingUseTotemEvent event) {
        if (event.isCanceled()
                || !this.isEnabled())
            return;

        //Right after this event vanilla removes the effects cured by the totem, so the Resistance is given without that cure.
        //Any existing Resistance is removed first, as it would be removed by the totem anyway and addEffect would keep its cures
        MobEffectInstance resistance = new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 110, 3);
        resistance.getCures().remove(EffectCures.PROTECTED_BY_TOTEM);
        event.getEntity().removeEffect(MobEffects.DAMAGE_RESISTANCE);
        event.getEntity().addEffect(resistance);
    }
}
