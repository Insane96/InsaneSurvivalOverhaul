package insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks;

import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.neoforge.network.codec.NeoForgeStreamCodecs;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Tells the player which note and instrument the note block they've just tuned or punched is set to
 */
public record ClientboundNoteBlockPacket(int note, NoteBlockInstrument instrument) implements CustomPacketPayload {
    public static final Type<ClientboundNoteBlockPacket> TYPE =
            new Type<>(InsaneSO.id("note_block"));

    public static final StreamCodec<FriendlyByteBuf, ClientboundNoteBlockPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ClientboundNoteBlockPacket::note,
            NeoForgeStreamCodecs.enumCodec(NoteBlockInstrument.class), ClientboundNoteBlockPacket::instrument,
            ClientboundNoteBlockPacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final ClientboundNoteBlockPacket payload, final IPayloadContext context) {
        context.enqueueWork(() -> NoteBlocksClient.showNote(payload.note(), payload.instrument()));
    }
}
