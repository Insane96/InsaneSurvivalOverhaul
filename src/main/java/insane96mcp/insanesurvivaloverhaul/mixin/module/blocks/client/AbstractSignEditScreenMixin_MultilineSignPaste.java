package insane96mcp.insanesurvivaloverhaul.mixin.module.blocks.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.blocks.MultilineSignPaste;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.TextFieldHelper;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractSignEditScreen.class)
public class AbstractSignEditScreenMixin_MultilineSignPaste {
    @Shadow @Final private String[] messages;
    @Shadow private int line;

    /**
     * Ctrl+Shift+C copies all the sign lines. Pasting text with multiple lines fills the current line and the ones below it (extra lines are dropped).
     */
    @WrapOperation(method = "keyPressed", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/font/TextFieldHelper;keyPressed(I)Z"))
    private boolean insanesurvivaloverhaul$multilineCopyPaste(TextFieldHelper signField, int keyCode, Operation<Boolean> original) {
        if (!Feature.isEnabled(MultilineSignPaste.class))
            return original.call(signField, keyCode);

        Minecraft minecraft = Minecraft.getInstance();
        if (keyCode == GLFW.GLFW_KEY_C && Screen.hasControlDown() && Screen.hasShiftDown() && !Screen.hasAltDown()) {
            TextFieldHelper.setClipboardContents(minecraft, String.join("\n", this.messages).stripTrailing());
            return true;
        }
        if (Screen.isPaste(keyCode)) {
            String clipboard = TextFieldHelper.getClipboardContents(minecraft);
            if (clipboard.indexOf('\n') != -1 || clipboard.indexOf('\r') != -1) {
                String[] pastedLines = clipboard.split("\r\n|\r|\n");
                for (int i = 0; i < pastedLines.length; i++) {
                    signField.insertText(pastedLines[i]);
                    if (i + 1 >= pastedLines.length || this.line >= this.messages.length - 1)
                        break;
                    this.line++;
                    signField.setCursorToEnd();
                }
                return true;
            }
        }
        return original.call(signField, keyCode);
    }
}
