package insane96mcp.insanesurvivaloverhaul.module.misc.tweaks;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.fml.config.ModConfig;

//Explicit name, as "Tweaks" in the client config is already used by ClientTweaks
@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, name = "Tweaks Client", canBeDisabled = false)
public class TweaksClient extends Feature {
    @Config(description = "Tuning or punching a Note Block shows its note and instrument above the hotbar")
    public static Boolean showNoteBlockNote = true;
    @Config(description = "How the notes of Note Blocks are called. LETTERS: C, D, E... DO_RE_MI: Do, Re, Mi... AUTO: the one used in the language of the system (not the one of the game).")
    public static NoteNaming noteNaming = NoteNaming.AUTO;

    /**
     * Shows the note and the instrument of a note block above the hotbar
     */
    public static void showNote(int note, NoteBlockInstrument instrument) {
        if (!showNoteBlockNote)
            return;
        Component message = Component.translatable(InsaneSO.lang("note_block.instrument." + instrument.getSerializedName()));
        //Mob heads can't be tuned
        if (instrument.isTunable()) {
            //The lowest note is F#, 6 semitones above C
            int semitones = note + 6;
            String noteName = noteNaming.getName(semitones) + (getBaseOctave(instrument) + semitones / 12);
            message = Component.translatable(InsaneSO.lang("note_block.note"), Component.literal(noteName).withColor(getNoteColor(note)), message);
        }
        Minecraft.getInstance().gui.setOverlayMessage(message, false);
    }

    /**
     * Returns the octave of the lowest note the instrument can play. Drums have no actual pitch, so they're treated like the harp
     */
    private static int getBaseOctave(NoteBlockInstrument instrument) {
        return switch (instrument) {
            case BASS, DIDGERIDOO -> 1;
            case GUITAR -> 2;
            case FLUTE, COW_BELL -> 4;
            case BELL, CHIME, XYLOPHONE -> 5;
            default -> 3;
        };
    }

    /**
     * Same color as the particle of the note
     */
    private static int getNoteColor(int note) {
        return FastColor.ARGB32.colorFromFloat(1f, getNoteColorChannel(note, 0f), getNoteColorChannel(note, 1f / 3f), getNoteColorChannel(note, 2f / 3f));
    }

    private static float getNoteColorChannel(int note, float offset) {
        return Math.max(0f, Mth.sin((note / 24f + offset) * Mth.TWO_PI) * 0.65f + 0.35f);
    }

    /**
     * Spawns a note particle coming out of the side of the note block
     */
    public static void addNoteParticle(BlockPos pos, Direction side, double color) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.options.particles().get() == ParticleStatus.MINIMAL)
            return;
        Particle particle = minecraft.particleEngine.createParticle(ParticleTypes.NOTE,
                pos.getX() + 0.5d + side.getStepX() * 0.7d,
                pos.getY() + 0.5d + side.getStepY() * 0.7d,
                pos.getZ() + 0.5d + side.getStepZ() * 0.7d,
                color, 0d, 0d);
        //Note particles always fly up, make them fly out of the side instead
        if (particle != null)
            particle.setParticleSpeed(side.getStepX() * 0.2d, side.getStepY() * 0.2d, side.getStepZ() * 0.2d);
    }
}
