package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client.rightclickclearstextfields;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin_RightClickClearsTextFields {
    @Shadow private EditBox searchBox;

    @Shadow private void refreshSearchResults() {}

    /**
     * Stores the search text before the click, to check if it has been cleared with a right click.
     */
    @Inject(method = "mouseClicked", at = @At("HEAD"))
    private void insanesurvivaloverhaul$storeSearchBeforeClick(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir, @Share("search") LocalRef<String> search) {
        search.set(this.searchBox.getValue());
    }

    /**
     * Updates the search results if the search text changed after the click (cleared with a right click).
     */
    @ModifyReturnValue(method = "mouseClicked", at = @At("RETURN"))
    private boolean insanesurvivaloverhaul$updateSearchOnClear(boolean original, @Share("search") LocalRef<String> search) {
        if (!Objects.equals(search.get(), this.searchBox.getValue()))
            this.refreshSearchResults();
        return original;
    }
}
