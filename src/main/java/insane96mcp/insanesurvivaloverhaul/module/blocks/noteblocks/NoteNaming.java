package insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks;

import java.util.Locale;
import java.util.Set;

/**
 * How notes are called
 */
public enum NoteNaming {
    /**
     * Based on the language of the system, as many people play in English even if they're used to other note names
     */
    AUTO,
    LETTERS("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"),
    DO_RE_MI("Do", "Do#", "Re", "Re#", "Mi", "Fa", "Fa#", "Sol", "Sol#", "La", "La#", "Si");

    //Languages of countries where notes are called Do, Re, Mi...
    private static final Set<String> DO_RE_MI_LANGUAGES = Set.of("it", "fr", "es", "ca", "gl", "eu", "pt", "ro", "el", "ru", "uk", "be", "bg", "mk", "sq", "tr", "ar", "fa", "he", "hy", "ka");

    private final String[] names;

    NoteNaming(String... names) {
        this.names = names;
    }

    /**
     * @param semitones semitones from C (Do)
     */
    public String getName(int semitones) {
        String[] names = this.resolve().names;
        return names[semitones % names.length];
    }

    private NoteNaming resolve() {
        if (this != AUTO)
            return this;
        return DO_RE_MI_LANGUAGES.contains(Locale.getDefault().getLanguage()) ? DO_RE_MI : LETTERS;
    }
}
