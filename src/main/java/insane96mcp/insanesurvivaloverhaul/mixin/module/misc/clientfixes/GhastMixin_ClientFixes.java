package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clientfixes;

import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.IGhastChargeAnimation;
import net.minecraft.world.entity.monster.Ghast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Ghast.class)
public class GhastMixin_ClientFixes implements IGhastChargeAnimation {
    /**
     * Client side ticks the ghast has been charging a fireball, counted by ClientFixes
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
