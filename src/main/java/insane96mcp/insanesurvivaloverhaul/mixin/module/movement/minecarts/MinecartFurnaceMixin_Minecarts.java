package insane96mcp.insanesurvivaloverhaul.mixin.module.movement.minecarts;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Minecarts;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.MinecartFurnace;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecartFurnace.class)
public abstract class MinecartFurnaceMixin_Minecarts {
    @Shadow
    private int fuel;

    /**
     * Accepts any fuel. How long it lasts is stored, as it can't be read anymore once the item is consumed.
     */
    @ModifyExpressionValue(method = "interact", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/Ingredient;test(Lnet/minecraft/world/item/ItemStack;)Z"))
    private boolean insanesurvivaloverhaul$acceptAnyFuel(boolean isVanillaFuel, @Local ItemStack stack, @Share("fuelTicks") LocalIntRef fuelTicks) {
        fuelTicks.set(Minecarts.getFurnaceMinecartFuel(stack, isVanillaFuel, 3600));
        return fuelTicks.get() > 0;
    }

    /**
     * Uses the duration of the fuel instead of the fixed one.
     */
    @ModifyExpressionValue(method = "interact", at = @At(value = "CONSTANT", args = "intValue=3600"))
    private int insanesurvivaloverhaul$fuelDuration(int original, @Share("fuelTicks") LocalIntRef fuelTicks) {
        return fuelTicks.get();
    }

    /**
     * Increases the max fuel, as better fuels than coal wouldn't fit.
     */
    @ModifyExpressionValue(method = "interact", at = @At(value = "CONSTANT", args = "intValue=32000"))
    private int insanesurvivaloverhaul$maxFuel(int original, @Share("fuelTicks") LocalIntRef fuelTicks) {
        return Minecarts.getFurnaceMinecartMaxFuel(original, fuelTicks.get());
    }

    /**
     * Gives back the container of the fuel (e.g. the Bucket of Lava Buckets).
     */
    @WrapOperation(method = "interact", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;consume(ILnet/minecraft/world/entity/LivingEntity;)V"))
    private void insanesurvivaloverhaul$giveBackFuelContainer(ItemStack stack, int amount, LivingEntity entity, Operation<Void> original, @Local(argsOnly = true) Player player, @Local(argsOnly = true) InteractionHand hand) {
        ItemStack container = stack.getCraftingRemainingItem();
        if (container.isEmpty() || player.hasInfiniteMaterials())
            original.call(stack, amount, entity);
        else
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, container));
    }

    /**
     * Vanilla saves the fuel as a short, too small for the increased max fuel.
     */
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void insanesurvivaloverhaul$saveFuel(CompoundTag compound, CallbackInfo ci) {
        compound.putInt("Fuel", this.fuel);
    }

    /**
     * Loads the fuel as an int, works with the short saved by vanilla too.
     */
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void insanesurvivaloverhaul$loadFuel(CompoundTag compound, CallbackInfo ci) {
        this.fuel = compound.getInt("Fuel");
    }
}
