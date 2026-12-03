package insane96mcp.insanesurvivaloverhaul.module.misc;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Enchantment and effect levels without a translation (vanilla only has up to X) are shown as roman numerals instead of the raw translation key. Effects above level X also show their level in the inventory.")
public class BoundlessLevels extends Feature {
    /**
     * Null-safe enabled check, as the hook can run before the features are loaded
     */
    public static boolean isActive() {
        Feature feature = Feature.get(BoundlessLevels.class);
        return feature != null && feature.isEnabled();
    }

    private static final String ENCHANTMENT_LEVEL_KEY = "enchantment.level.";
    private static final String POTION_POTENCY_KEY = "potion.potency.";

    /**
     * Returns the level text for an enchantment level or potion potency translation key, or null if the key isn't one of them
     */
    public static String getLevelTranslation(String key) {
        String number;
        int offset;
        if (key.startsWith(ENCHANTMENT_LEVEL_KEY)) {
            number = key.substring(ENCHANTMENT_LEVEL_KEY.length());
            offset = 0;
        }
        //Potency is the amplifier, so 0 is level I
        else if (key.startsWith(POTION_POTENCY_KEY)) {
            number = key.substring(POTION_POTENCY_KEY.length());
            offset = 1;
        }
        else
            return null;
        int level;
        try {
            level = Integer.parseInt(number);
        }
        catch (NumberFormatException e) {
            return null;
        }
        //Vanilla shows no level for potency 0
        if (offset == 1 && level == 0)
            return "";
        return toRomanNumeral(level + offset);
    }

    private static final int[] ROMAN_VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN_SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    /**
     * Roman numeral for 1 to 3999, plain number otherwise
     */
    public static String toRomanNumeral(int number) {
        if (number <= 0 || number >= 4000)
            return Integer.toString(number);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROMAN_VALUES.length; i++) {
            while (number >= ROMAN_VALUES[i]) {
                sb.append(ROMAN_SYMBOLS[i]);
                number -= ROMAN_VALUES[i];
            }
        }
        return sb.toString();
    }
}
