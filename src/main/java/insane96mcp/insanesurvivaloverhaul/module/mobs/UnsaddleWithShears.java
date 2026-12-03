package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.PigAccessor;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.StriderAccessor;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ItemBasedSteering;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.MOBS, description = "Shears remove the saddle from Pigs and Striders, if nobody is riding them")
public class UnsaddleWithShears extends Feature {
    /**
     * Shears remove the saddle instead of mounting the mob
     */
    @SubscribeEvent
    public void onUseShearsOnSaddledMob(PlayerInteractEvent.EntityInteract event) {
        if (!this.isEnabled())
            return;
        ItemStack shears = event.getItemStack();
        Entity mob = event.getTarget();
        ItemBasedSteering steering = getSteering(mob);
        if (steering == null
                || !steering.hasSaddle()
                || mob.isVehicle()
                || !mob.isAlive()
                || !shears.canPerformAction(ItemAbilities.SHEARS_REMOVE_ARMOR))
            return;

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));
        if (event.getLevel().isClientSide)
            return;

        Player player = event.getEntity();
        steering.setSaddle(false);
        mob.spawnAtLocation(Items.SADDLE);
        mob.playSound(SoundEvents.SHEEP_SHEAR, 1f, 1f);
        mob.gameEvent(GameEvent.SHEAR, player);
        shears.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
    }

    @Nullable
    private static ItemBasedSteering getSteering(Entity entity) {
        if (entity instanceof Pig pig)
            return ((PigAccessor) pig).getSteering();
        if (entity instanceof Strider strider)
            return ((StriderAccessor) strider).getSteering();
        return null;
    }
}
