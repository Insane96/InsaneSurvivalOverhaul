package insane96mcp.insanesurvivaloverhaul.mixin.module.item.unvanishable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.items.unvanishableitems.UnvanishableItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;

/**
 * Reliable Gliders lets players glide with any Glider they hold, with no check on its durability
 */
@Pseudo
@Mixin(targets = "com.evandev.reliable_gliders.api.GlidingState", remap = false)
public class GlidingStateMixin_UnvanishableItems {
	@Unique
	private static final ResourceLocation insanesurvivaloverhaul$GLIDER = ResourceLocation.fromNamespaceAndPath("reliable_gliders", "glider");

	/**
	 * Players can't glide while the Glider they use is broken. The Glider is looked for in the same order as Reliable Gliders' (main hand, offhand, chest), accessory slots are not checked.
	 */
	@WrapMethod(method = "isGliding(Lnet/minecraft/world/entity/player/Player;)Z", remap = false, require = 0)
	private static boolean insanesurvivaloverhaul$preventGlidingWithBrokenGlider(Player player, Operation<Boolean> original) {
		if (Feature.isEnabled(UnvanishableItems.class)) {
			for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.CHEST}) {
				ItemStack stack = player.getItemBySlot(slot);
				if (!BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(insanesurvivaloverhaul$GLIDER))
					continue;
				if (UnvanishableItems.isBroken(stack))
					return false;
				break;
			}
		}
		return original.call(player);
	}
}
