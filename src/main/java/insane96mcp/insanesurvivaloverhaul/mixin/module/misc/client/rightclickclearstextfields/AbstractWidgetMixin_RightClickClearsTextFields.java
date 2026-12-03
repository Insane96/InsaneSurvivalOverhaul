package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client.rightclickclearstextfields;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanesurvivaloverhaul.mixin.accessor.EditBoxAccessor;
import insane96mcp.insanesurvivaloverhaul.module.misc.RightClickClearsTextFields;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractWidget.class)
public abstract class AbstractWidgetMixin_RightClickClearsTextFields {
    /**
     * Lets editable text fields be clicked with the right mouse button.
     */
    @WrapOperation(method = "mouseClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/AbstractWidget;isValidClickButton(I)Z"))
    private boolean insanesurvivaloverhaul$allowRightClickOnTextFields(AbstractWidget widget, int button, Operation<Boolean> original) {
        return original.call(widget, button) || insanesurvivaloverhaul$canBeCleared(widget, button);
    }

    /**
     * Right clicking a text field clears it instead of moving the cursor.
     */
    @WrapOperation(method = "mouseClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/AbstractWidget;onClick(DDI)V"))
    private void insanesurvivaloverhaul$clearTextFieldOnRightClick(AbstractWidget widget, double mouseX, double mouseY, int button, Operation<Void> original) {
        if (insanesurvivaloverhaul$canBeCleared(widget, button))
            ((EditBox) widget).setValue("");
        else
            original.call(widget, mouseX, mouseY, button);
    }

    /**
     * Returns true if the widget is an editable text field and the right mouse button was pressed
     */
    @Unique
    private static boolean insanesurvivaloverhaul$canBeCleared(AbstractWidget widget, int button) {
        return button == GLFW.GLFW_MOUSE_BUTTON_RIGHT
                && widget instanceof EditBox editBox
                && ((EditBoxAccessor) editBox).getIsEditable()
                && RightClickClearsTextFields.isActive();
    }
}
