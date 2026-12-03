package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.fml.event.config.ModConfigEvent;

@LoadFeature(module = ISOModules.EFFECTS, description = "Changes Strength and Weakness +/-3 damage per level to +/-20% damage per level. (Disabling this requires a Minecraft restart)")
public class StrengthAndWeakness extends Feature {
    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        if (!this.isEnabled())
            return;

        MobEffects.DAMAGE_BOOST.value().addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.withDefaultNamespace("effect.strength"), 0.2D, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        MobEffects.WEAKNESS.value().addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.withDefaultNamespace("effect.weakness"), -0.2D, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    }
}
