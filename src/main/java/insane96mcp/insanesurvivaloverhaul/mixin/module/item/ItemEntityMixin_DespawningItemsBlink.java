package insane96mcp.insanesurvivaloverhaul.mixin.module.item;

import insane96mcp.insanesurvivaloverhaul.module.items.despawningitemsblink.IDespawningItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin_DespawningItemsBlink implements IDespawningItem {
	//The server syncs the despawn timer every 10 ticks while the item is about to despawn, so an older sync means it no longer is
	@Unique
	private static final int DESPAWN_SYNC_TIMEOUT = 20;

	//Client side, the tickCount at which the item despawns and at which it was last synced
	@Unique
	private int insanesurvivaloverhaul$despawnTick = -1;
	@Unique
	private int insanesurvivaloverhaul$despawnSyncTick = -1;

	/**
	 * Returns the ticks left before despawning, or -1 if unknown
	 */
	@Override
	public int insanesurvivaloverhaul$getTicksUntilDespawn() {
		int tickCount = ((Entity) (Object) this).tickCount;
		if (this.insanesurvivaloverhaul$despawnTick < 0
				|| tickCount - this.insanesurvivaloverhaul$despawnSyncTick > DESPAWN_SYNC_TIMEOUT)
			return -1;
		return Math.max(0, this.insanesurvivaloverhaul$despawnTick - tickCount);
	}

	/**
	 * Sets the ticks left before despawning, counted down with the entity ticks
	 */
	@Override
	public void insanesurvivaloverhaul$setTicksUntilDespawn(int ticksLeft) {
		int tickCount = ((Entity) (Object) this).tickCount;
		this.insanesurvivaloverhaul$despawnTick = tickCount + ticksLeft;
		this.insanesurvivaloverhaul$despawnSyncTick = tickCount;
	}
}
