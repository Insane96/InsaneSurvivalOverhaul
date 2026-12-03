package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.misc.FloatyHotbar;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class GuiMixin_FloatyHotbar {
    /** Shifts the hotbar background sprite upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=22", ordinal = 0))
    public int insanesurvivaloverhaul$hotBarShift(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the selected-slot highlight upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=22", ordinal = 2))
    public int insanesurvivaloverhaul$selectedHotBarShift(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Vanilla has cut the selected-slot highlight texture for ... reasons. This increases back the size. Also requires the resource pack. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=23", ordinal = 0))
    public int insanesurvivaloverhaul$selectedHotBarHeight(int original) {
        return Feature.isEnabled(FloatyHotbar.class) && FloatyHotbar.fixSelectedSlotHighlight ? original + 1 : original;
    }

    /** Shifts the off-hand slot (left) upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=23", ordinal = 1))
    public int insanesurvivaloverhaul$offHandShiftLeft(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the off-hand slot (right) upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=23", ordinal = 2))
    public int insanesurvivaloverhaul$offHandShiftRight(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts main-hand items upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=16", ordinal = 0))
    public int insanesurvivaloverhaul$renderItems(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts off-hand items upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=16", ordinal = 1))
    public int insanesurvivaloverhaul$renderItemsOffhand(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the attack indicator upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "CONSTANT", args = "intValue=20", ordinal = 2))
    public int insanesurvivaloverhaul$renderAttackIndicator(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the experience bar and level number upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderExperienceBar", at = @At(value = "CONSTANT", args = "intValue=32", ordinal = 0))
    public int insanesurvivaloverhaul$experienceBarShift(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the experience bar and level number upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderExperienceLevel", at = @At(value = "CONSTANT", args = "intValue=31", ordinal = 0))
    public int insanesurvivaloverhaul$experienceLevelShift(int original) {
        return FloatyHotbar.raise(original);
    }

    /** Shifts the jump meter upward by {@link FloatyHotbar#pixels} pixels. */
    @ModifyExpressionValue(method = "renderJumpMeter", at = @At(value = "CONSTANT", args = "intValue=32", ordinal = 0))
    public int insanesurvivaloverhaul$jumpMeterShift(int original) {
        return FloatyHotbar.raise(original);
    }
}
