package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.tweaks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.IDespawningItem;
import insane96mcp.insanesurvivaloverhaul.module.misc.tweaks.Tweaks;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin_Tweaks implements IDespawningItem {
	//The server syncs the despawn timer every 10 ticks while the item is about to despawn, so an older sync means it no longer is
	@Unique
	private static final int DESPAWN_SYNC_TIMEOUT = 20;

	//Client side, the tickCount at which the item despawns and at which it was last synced
	@Unique
	private int insanesurvivaloverhaul$despawnTick = -1;
	@Unique
	private int insanesurvivaloverhaul$despawnSyncTick = -1;

	@Shadow
	public abstract ItemStack getItem();

	/**
	 * Cancels damage dealt to item entities whose item is tagged as world-immune, except
	 * for falling out of the world, so they survive fire, lava, explosions, etc.
	 */
	@Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
	public void insanesurvivaloverhaul$onHurt(DamageSource pSource, float pAmount, CallbackInfoReturnable<Boolean> cir) {
		if (!Feature.isEnabled(Tweaks.class)
				|| !this.getItem().is(Tweaks.WORLD_IMMUNE))
			return;

		if (!pSource.is(DamageTypes.FELL_OUT_OF_WORLD))
			cir.setReturnValue(false);
	}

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
