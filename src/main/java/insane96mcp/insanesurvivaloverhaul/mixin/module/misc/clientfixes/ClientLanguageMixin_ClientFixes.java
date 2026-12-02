package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.clientfixes;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.clientfixes.ClientFixes;
import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;

@Mixin(ClientLanguage.class)
public class ClientLanguageMixin_ClientFixes {
    @Shadow @Final private Map<String, String> storage;

    /**
     * Translates enchantment level and potion potency keys that have no translation (vanilla has them only up to X) to roman numerals.
     * Keys present in the language file are left untouched, so localized numerals keep working.
     */
    @ModifyReturnValue(method = "getOrDefault", at = @At("RETURN"))
    private String insanesurvivaloverhaul$boundlessLevels(String original, @Local(argsOnly = true, ordinal = 0) String key) {
        if (this.storage.containsKey(key)
                || !ClientFixes.areLevelsBoundless())
            return original;
        String level = ClientFixes.getLevelTranslation(key);
        return level != null ? level : original;
    }
}
