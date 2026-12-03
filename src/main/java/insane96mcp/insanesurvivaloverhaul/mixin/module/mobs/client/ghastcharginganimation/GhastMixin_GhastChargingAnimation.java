package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.client.ghastcharginganimation;

import insane96mcp.insanesurvivaloverhaul.module.mobs.ghastcharginganimation.IGhastChargeAnimation;
import net.minecraft.world.entity.monster.Ghast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Ghast.class)
public class GhastMixin_GhastChargingAnimation implements IGhastChargeAnimation {
    /**
     * Client side ticks the ghast has been charging a fireball, counted by GhastChargingAnimation
     */
    @Unique
    private int insanesurvivaloverhaul$chargeTicks;

    @Override
    public int insanesurvivaloverhaul$getChargeTicks() {
        return this.insanesurvivaloverhaul$chargeTicks;
    }

    @Override
    public void insanesurvivaloverhaul$setChargeTicks(int ticks) {
        this.insanesurvivaloverhaul$chargeTicks = ticks;
    }
}
