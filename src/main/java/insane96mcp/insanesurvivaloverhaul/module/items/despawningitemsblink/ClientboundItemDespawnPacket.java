package insane96mcp.insanesurvivaloverhaul.module.items.despawningitemsblink;

import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Syncs the ticks left before an item entity despawns, to make it blink
 */
public record ClientboundItemDespawnPacket(int entityId, int ticksLeft) implements CustomPacketPayload {
	public static final Type<ClientboundItemDespawnPacket> TYPE =
			new Type<>(InsaneSO.id("item_despawn"));

	public static final StreamCodec<ByteBuf, ClientboundItemDespawnPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, ClientboundItemDespawnPacket::entityId,
			ByteBufCodecs.VAR_INT, ClientboundItemDespawnPacket::ticksLeft,
			ClientboundItemDespawnPacket::new
	);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(final ClientboundItemDespawnPacket payload, final IPayloadContext context) {
		context.enqueueWork(() -> {
			Entity entity = context.player().level().getEntity(payload.entityId());
			if (entity instanceof IDespawningItem despawningItem)
				despawningItem.insanesurvivaloverhaul$setTicksUntilDespawn(payload.ticksLeft());
		});
	}
}
