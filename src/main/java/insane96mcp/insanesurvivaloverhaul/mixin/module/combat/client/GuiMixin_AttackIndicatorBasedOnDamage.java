package insane96mcp.insanesurvivaloverhaul.mixin.module.combat.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.combat.AttackIndicatorBasedOnDamage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public abstract class GuiMixin_AttackIndicatorBasedOnDamage {
    @Shadow
    @Final
    private Minecraft minecraft;

    /**
     * Shows the crosshair's "ready to attack" icon based on whether the held item actually has a
     * base_attack_damage modifier (i.e. is a weapon), instead of vanilla's attack-speed threshold, which
     * never shows the icon for weapons faster than 4 attacks/sec (e.g. Wooden/Golden Daggers).
     */
    @Definition(id = "minecraft", field = "Lnet/minecraft/client/gui/Gui;minecraft:Lnet/minecraft/client/Minecraft;")
    @Definition(id = "player", field = "Lnet/minecraft/client/Minecraft;player:Lnet/minecraft/client/player/LocalPlayer;")
    @Definition(id = "getDelay", method = "Lnet/minecraft/client/player/LocalPlayer;getCurrentItemAttackStrengthDelay()F")
    @Expression("this.minecraft.player.getDelay() > 5.0")
    @WrapOperation(method = "renderCrosshair", at = @At("MIXINEXTRAS:EXPRESSION"))
    public boolean insanesurvivaloverhaul$attackIndicatorForWeaponsOnly(float left, float right, Operation<Boolean> original) {
        if (!Feature.isEnabled(AttackIndicatorBasedOnDamage.class))
            return original.call(left, right);

        ItemStack stack = this.minecraft.player.getMainHandItem();
        ItemAttributeModifiers modifiers = stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        return modifiers.modifiers().stream().anyMatch(entry -> entry.modifier().id().equals(Item.BASE_ATTACK_DAMAGE_ID));
    }
}
