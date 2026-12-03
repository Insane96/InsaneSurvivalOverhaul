package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.suggestion.Suggestion;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.EnterSelectsSuggestion;
import net.minecraft.client.gui.components.CommandSuggestions;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(CommandSuggestions.SuggestionsList.class)
public abstract class SuggestionsListMixin_EnterSelectsSuggestion {
    @Shadow boolean tabCycles;
    @Shadow @Final private List<Suggestion> suggestionList;
    @Shadow private int current;
    @Shadow @Final private String originalContents;

    @Shadow public abstract void useSuggestion();

    /**
     * Pressing Enter applies the highlighted suggestion, unless it has already been applied or wouldn't change the text, so the command is sent with the next Enter.
     */
    @ModifyReturnValue(method = "keyPressed", at = @At("RETURN"))
    private boolean insanesurvivaloverhaul$enterSelectsSuggestion(boolean original, @Local(argsOnly = true, ordinal = 0) int keyCode) {
        if (original
                || (keyCode != GLFW.GLFW_KEY_ENTER && keyCode != GLFW.GLFW_KEY_KP_ENTER)
                || this.tabCycles
                || !Feature.isEnabled(EnterSelectsSuggestion.class)
                || this.suggestionList.get(this.current).apply(this.originalContents).equals(this.originalContents))
            return original;
        this.useSuggestion();
        return true;
    }
}
