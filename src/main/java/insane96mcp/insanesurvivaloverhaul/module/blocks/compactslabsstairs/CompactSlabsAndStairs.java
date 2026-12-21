package insane96mcp.insanesurvivaloverhaul.module.blocks.compactslabsstairs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ModIds;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

import java.util.*;

@LoadFeature(module = ISOModules.BLOCKS, name = "Compact slabs and stairs", description = "Slabs and stairs can be crafted in the inventory: 2 blocks side by side make 4 slabs, 3 blocks in a corner make 3 stairs. Replaces the recipes of every slab and stairs with the vanilla shape, from data packs and other mods too. A recipe is left as is if something else is already crafted that way (written in the log). Changes apply on the next /reload.")
public class CompactSlabsAndStairs extends Feature {
	private static final String[] SLAB_PATTERN = {"###"};
	private static final String[] STAIRS_PATTERN = {"#  ", "## ", "###"};
	private static final String[] MIRRORED_STAIRS_PATTERN = {"  #", " ##", "###"};
	private static final String[] COMPACT_SLAB_PATTERN = {"##"};
	private static final String[] COMPACT_STAIRS_PATTERN = {"# ", "##"};

	/**
	 * First resource load: when the first {@link TagsUpdatedEvent} fires the server doesn't exist yet, while here
	 * recipes, tags and the server config are all loaded.
	 * Runs with low priority, after InsaneLib's recipe removal.
	 */
	@SubscribeEvent(priority = EventPriority.LOW)
	public void onServerAboutToStart(ServerAboutToStartEvent event) {
		if (!this.isEnabled())
			return;
		MinecraftServer server = event.getServer();
		compactRecipes(server.getRecipeManager(), server.registryAccess());
	}

	/**
	 * Every following reload (e.g. /reload). Fires before the recipes are sent to the players.
	 */
	@SubscribeEvent(priority = EventPriority.LOW)
	public void onTagsUpdated(TagsUpdatedEvent event) {
		if (!this.isEnabled()
				|| event.getUpdateCause() != TagsUpdatedEvent.UpdateCause.SERVER_DATA_LOAD)
			return;
		MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
		if (server == null)
			return;
		compactRecipes(server.getRecipeManager(), event.getRegistryAccess());
	}

	/**
	 * Replaces the slabs and stairs recipes with the compact ones, keeping their id, so recipe unlocks still work
	 */
	private static void compactRecipes(RecipeManager recipeManager, HolderLookup.Provider registries) {
		Map<ResourceLocation, ShapedRecipe> compactRecipes = new HashMap<>();
		//Every recipe that's not replaced, so the ones a compact recipe could conflict with
		List<RecipeHolder<CraftingRecipe>> otherRecipes = new ArrayList<>();
		for (RecipeHolder<CraftingRecipe> holder : recipeManager.getAllRecipesFor(RecipeType.CRAFTING)) {
			ShapedRecipe compactRecipe = getCompactRecipe(holder.value(), registries);
			if (compactRecipe != null)
				compactRecipes.put(holder.id(), compactRecipe);
			else
				otherRecipes.add(holder);
		}
		if (compactRecipes.isEmpty())
			return;

		boolean isQuarkLoaded = ModList.get().isLoaded(ModIds.QUARK);
		List<RecipeHolder<?>> recipes = new ArrayList<>();
		int replaced = 0;
		for (RecipeHolder<?> holder : recipeManager.getRecipes()) {
			ShapedRecipe compactRecipe = compactRecipes.get(holder.id());
			if (compactRecipe == null) {
				recipes.add(holder);
				continue;
			}
			ResourceLocation conflict = findConflict(compactRecipe, otherRecipes);
			if (conflict != null) {
				InsaneSO.LOGGER.warn("Compact slabs and stairs: {} not changed, its compact recipe conflicts with {}", holder.id(), conflict);
				recipes.add(holder);
				continue;
			}
			recipes.add(new RecipeHolder<>(holder.id(), compactRecipe));
			replaced++;

			ItemStack result = compactRecipe.getResultItem(registries);
			if (isQuarkLoaded && isSlab(result))
				QuarkSlabsToBlocks.add(result.getItem(), compactRecipe.getIngredients().getFirst().getItems()[0].getItem());
		}
		recipeManager.replaceRecipes(recipes);
		InsaneSO.LOGGER.info("Compact slabs and stairs: replaced {} recipes, {} left as they were due to conflicts", replaced, compactRecipes.size() - replaced);
	}

	/**
	 * Returns the compact version of a slab or stairs recipe with the vanilla shape, null for any other recipe
	 */
	@Nullable
	private static ShapedRecipe getCompactRecipe(CraftingRecipe recipe, HolderLookup.Provider registries) {
		//Subclasses might do more than a normal shaped recipe, that would be lost
		if (recipe.getClass() != ShapedRecipe.class)
			return null;
		ShapedRecipe shaped = (ShapedRecipe) recipe;
		ItemStack result = shaped.getResultItem(registries);
		int count = result.getCount();
		if (isSlab(result)) {
			Ingredient ingredient = getIngredientIfShaped(shaped, SLAB_PATTERN);
			//Same slabs per block as the original recipe
			if (ingredient != null && count % 3 == 0)
				return createRecipe(shaped, ingredient, result.copyWithCount(count / 3 * 2), COMPACT_SLAB_PATTERN);
		}
		else if (isStairs(result)) {
			Ingredient ingredient = getIngredientIfShaped(shaped, STAIRS_PATTERN);
			if (ingredient == null)
				ingredient = getIngredientIfShaped(shaped, MIRRORED_STAIRS_PATTERN);
			//1 stairs per block like the Stonecutter, or more if the original recipe already gave more
			if (ingredient != null)
				return createRecipe(shaped, ingredient, result.copyWithCount(Math.max(3, count / 2)), COMPACT_STAIRS_PATTERN);
		}
		return null;
	}

	/**
	 * Returns the ingredient of the recipe if it's the only one and is placed like in the pattern, otherwise null
	 */
	@Nullable
	private static Ingredient getIngredientIfShaped(ShapedRecipe recipe, String[] pattern) {
		int width = pattern[0].length();
		if (recipe.getWidth() != width || recipe.getHeight() != pattern.length)
			return null;
		Ingredient found = null;
		for (int i = 0; i < recipe.getIngredients().size(); i++) {
			Ingredient ingredient = recipe.getIngredients().get(i);
			boolean shouldBeEmpty = pattern[i / width].charAt(i % width) == ' ';
			if (ingredient.isEmpty() != shouldBeEmpty)
				return null;
			if (shouldBeEmpty)
				continue;
			if (found == null)
				found = ingredient;
			else if (!found.equals(ingredient))
				return null;
		}
		//E.g. an empty tag
		return found == null || found.hasNoItems() ? null : found;
	}

	private static ShapedRecipe createRecipe(ShapedRecipe original, Ingredient ingredient, ItemStack result, String[] pattern) {
		return new ShapedRecipe(original.getGroup(), original.category(), ShapedRecipePattern.of(Map.of('#', ingredient), pattern), result, original.showNotification());
	}

	/**
	 * Returns the id of the first recipe that would match the same items in the same places as the given one, null if
	 * there are none. Only checks normal shaped and shapeless recipes, as the special ones might need a level.
	 */
	@Nullable
	private static ResourceLocation findConflict(ShapedRecipe recipe, List<RecipeHolder<CraftingRecipe>> otherRecipes) {
		NonNullList<Ingredient> ingredients = recipe.getIngredients();
		for (ItemStack stack : ingredients.getLast().getItems()) {
			List<ItemStack> grid = ingredients.stream().map(ingredient -> ingredient.isEmpty() ? ItemStack.EMPTY : stack).toList();
			CraftingInput input = CraftingInput.of(recipe.getWidth(), recipe.getHeight(), grid);
			for (RecipeHolder<CraftingRecipe> holder : otherRecipes) {
				CraftingRecipe other = holder.value();
				if ((other.getClass() == ShapedRecipe.class || other.getClass() == ShapelessRecipe.class)
						//The level is not used by these two
						&& other.matches(input, null))
					return holder.id();
			}
		}
		return null;
	}

	private static boolean isSlab(ItemStack stack) {
		return getBlock(stack) instanceof SlabBlock;
	}

	private static boolean isStairs(ItemStack stack) {
		return getBlock(stack) instanceof StairBlock;
	}

	@Nullable
	private static Block getBlock(ItemStack stack) {
		return stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock() : null;
	}
}
