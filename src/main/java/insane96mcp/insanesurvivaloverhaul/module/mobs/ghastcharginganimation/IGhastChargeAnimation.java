package insane96mcp.insanesurvivaloverhaul.module.mobs.ghastcharginganimation;

/**
 * Implemented by Ghasts (via mixin) to keep, client side, how many ticks they've been charging a fireball
 */
public interface IGhastChargeAnimation {
    int insanesurvivaloverhaul$getChargeTicks();

    void insanesurvivaloverhaul$setChargeTicks(int ticks);
}
