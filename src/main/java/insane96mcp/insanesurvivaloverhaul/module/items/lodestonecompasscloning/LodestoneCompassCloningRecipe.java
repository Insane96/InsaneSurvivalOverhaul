package insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompasscloning;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/**
 * Same as the vanilla map cloning: a Lodestone Compass plus any number of blank Compasses gives that many Lodestone
 * Compasses more, all pointing to the same Lodestone.
 */
public class LodestoneCompassCloningRecipe extends CustomRecipe {
    public LodestoneCompassCloningRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return !this.clone(input).isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return this.clone(input);
    }

    private ItemStack clone(CraftingInput input) {
        ItemStack lodestoneCompass = ItemStack.EMPTY;
        int blankCompasses = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty())
                continue;
            if (!stack.is(Items.COMPASS))
                return ItemStack.EMPTY;

            LodestoneTracker tracker = stack.get(DataComponents.LODESTONE_TRACKER);
            if (tracker == null)
                blankCompasses++;
            //A compass whose Lodestone was destroyed has no target and only spins, so it can't be cloned
            else if (!lodestoneCompass.isEmpty() || tracker.target().isEmpty())
                return ItemStack.EMPTY;
            else
                lodestoneCompass = stack;
        }
        if (lodestoneCompass.isEmpty() || blankCompasses == 0)
            return ItemStack.EMPTY;
        // Copy the source compass so every component (name, enchantments, other mods' data, ...) is kept
        return lodestoneCompass.copyWithCount(blankCompasses + 1);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return LodestoneCompassCloning.SERIALIZER.get();
    }
}
