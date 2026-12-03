package insane96mcp.insanesurvivaloverhaul.module.items.despawningitemsblink;

/**
 * Client-side despawn timer of item entities, synced from the server when they're about to despawn
 */
public interface IDespawningItem {
    /**
     * @return the ticks left before despawning, or -1 if unknown (not about to despawn or not synced recently)
     */
    int insanesurvivaloverhaul$getTicksUntilDespawn();

    void insanesurvivaloverhaul$setTicksUntilDespawn(int ticksLeft);
}
