package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client.rightclickclearstextfields;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RecipeBookComponent.class)
public abstract class RecipeBookComponentMixin_RightClickClearsTextFields {
    @Shadow private void checkSearchStringUpdate() {}

    /**
     * Updates the recipe book results after clicking the search field, as it might have been cleared with a right click.
     */
    @WrapOperation(method = "mouseClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;mouseClicked(DDI)Z"))
    private boolean insanesurvivaloverhaul$updateSearchOnClear(EditBox searchBox, double mouseX, double mouseY, int button, Operation<Boolean> original) {
        boolean clicked = original.call(searchBox, mouseX, mouseY, button);
        //Only updates if the search text changed
        if (clicked)
            this.checkSearchStringUpdate();
        return clicked;
    }
}
