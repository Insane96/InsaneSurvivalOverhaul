package insane96mcp.insanesurvivaloverhaul.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import dev.emi.emi.api.recipe.handler.StandardRecipeHandler;
import insane96mcp.insanesurvivaloverhaul.module.mining.anvilcrafting.AnvilCrafting;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Lets EMI fill the Anvil slots from the player's inventory ("+" button) and list the ISO anvil recipes in the
 * Craftables sidebar while the Anvil screen is open.
 */
public class AnvilRecipeHandler implements StandardRecipeHandler<AnvilMenu> {
	@Override
	public List<Slot> getInputSources(AnvilMenu menu) {
		// Input slots + player inventory, without the result slot.
		// Items that the anvil refuses as left input (enchanted/runed) are skipped, so EMI doesn't pick them;
		// the crafting slots are emptied by EMI before filling even if they're not listed here.
		List<Slot> slots = new ArrayList<>();
		for (Slot slot : menu.slots) {
			if (slot.index == AnvilMenu.RESULT_SLOT
					|| (slot.hasItem() && !AnvilCrafting.canBeUsedAsLeft(slot.getItem())))
				continue;
			slots.add(slot);
		}
		return slots;
	}

	@Override
	public List<Slot> getCraftingSlots(AnvilMenu menu) {
		// Must follow the order of EmiIsoAnvilRecipe#getInputs(): left, right
		return List.of(menu.getSlot(AnvilMenu.INPUT_SLOT), menu.getSlot(AnvilMenu.ADDITIONAL_SLOT));
	}

	@Override
	public @Nullable Slot getOutputSlot(AnvilMenu menu) {
		// Enables crafting straight to cursor/inventory with ctrl/shift + click on "+"
		return menu.getSlot(AnvilMenu.RESULT_SLOT);
	}

	@Override
	public boolean supportsRecipe(EmiRecipe recipe) {
		return recipe.getCategory() == EmiIsoAnvilRecipe.CATEGORY;
	}

	/**
	 * The anvil consumes the whole left stack and recipes require its exact count, so filling more than one batch
	 * (shift + click on "+") would put too many items on the left and break the recipe: always fill a single batch.
	 */
	@Override
	public boolean craft(EmiRecipe recipe, EmiCraftContext<AnvilMenu> context) {
		if (context.getAmount() != 1)
			context = new EmiCraftContext<>(context.getScreen(), context.getInventory(), context.getType(), context.getDestination(), 1);
		return StandardRecipeHandler.super.craft(recipe, context);
	}
}
