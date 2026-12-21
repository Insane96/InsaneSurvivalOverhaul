package insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompasscloning;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;

@LoadFeature(module = ISOModules.ITEMS, description = "Lodestone Compasses can be cloned by crafting them with blank Compasses, like maps.")
public class LodestoneCompassCloning extends Feature {
    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<LodestoneCompassCloningRecipe>> SERIALIZER =
            ISORegistries.RECIPE_SERIALIZERS.register("crafting_special_lodestone_compass_cloning", () -> new SimpleCraftingRecipeSerializer<>(LodestoneCompassCloningRecipe::new));
}
