package insane96mcp.insanesurvivaloverhaul.module.items.despawningitemsblink;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@LoadFeature(module = ISOModules.ITEMS, description = "Items about to despawn blink during their last 10 seconds, faster and faster as despawn approaches.")
public class DespawningItemsBlink extends Feature {
    /**
     * Item entities blink during these last ticks before despawning
     */
    public static final int BLINK_TICKS = 200;

    /**
     * Returns true if the item entity is about to despawn and must not be rendered this frame to make it blink
     */
    public static boolean shouldHide(ItemEntity itemEntity) {
        if (!Feature.isEnabled(DespawningItemsBlink.class))
            return false;
        int ticksLeft = ((IDespawningItem) itemEntity).insanesurvivaloverhaul$getTicksUntilDespawn();
        if (ticksLeft < 0)
            return false;
        //The closer to despawning, the faster the blinking
        if (ticksLeft < 20)
            return ticksLeft % 2 == 0;
        else if (ticksLeft < 40)
            return (ticksLeft / 5) % 2 == 0;
        else if (ticksLeft < 100)
            return ticksLeft % 10 < 5;
        else if (ticksLeft < BLINK_TICKS)
            return ticksLeft % 20 < 5;
        return false;
    }

    /**
     * Sends the time left before despawning to the players tracking items about to despawn, as the age of item entities isn't synced
     */
    @SubscribeEvent
    public void onItemTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof ItemEntity itemEntity)
                || itemEntity.level().isClientSide
                || !this.isEnabled()
                //Items that never despawn
                || itemEntity.getAge() == -32768)
            return;
        int ticksLeft = itemEntity.lifespan - itemEntity.getAge();
        //Synced every 10 ticks, the client counts down in between
        if (ticksLeft > 0 && ticksLeft <= BLINK_TICKS && ticksLeft % 10 == 0)
            PacketDistributor.sendToPlayersTrackingEntity(itemEntity, new ClientboundItemDespawnPacket(itemEntity.getId(), ticksLeft));
    }
}
