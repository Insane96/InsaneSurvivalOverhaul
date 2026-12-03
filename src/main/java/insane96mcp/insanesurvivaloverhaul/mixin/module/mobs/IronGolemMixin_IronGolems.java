package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.mobs.IronGolems;
import net.minecraft.world.entity.animal.IronGolem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(IronGolem.class)
public abstract class IronGolemMixin_IronGolems {

    @Shadow
    protected abstract float getAttackDamage();

    /**
     * When {@link IronGolems#fixedDamage} is enabled, replaces the randomised Iron Golem
     * fling damage with the fixed value from its attack damage attribute.
     */
    @ModifyArg(method = "doHurtTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    public float insanesurvivaloverhaul$fixedIronGolemDamage(float original) {
        if (!Feature.isEnabled(IronGolems.class) || !IronGolems.fixedDamage)
            return original;
        return this.getAttackDamage();
    }
}
