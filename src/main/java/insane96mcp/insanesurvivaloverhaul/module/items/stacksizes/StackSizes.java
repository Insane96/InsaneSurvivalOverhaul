package insane96mcp.insanesurvivaloverhaul.module.items.stacksizes;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.module.base.items.ItemComponentsFeature;
import insane96mcp.insanelib.module.base.items.ItemComponentsReloadListener;
import insane96mcp.insanelib.util.MCUtils;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.Map;

@LoadFeature(module = ISOModules.ITEMS, description = "Make food, items and blocks less stackable. Changing stuff requires a /reload, but might require a Minecraft restart.")
public class StackSizes extends Feature {
    public static final TagKey<Item> NO_ITEM_STACK_SIZE_CHANGES = ISOItemTagsProvider.create("no_item_stack_size_changes");
    public static final TagKey<Item> NO_BLOCK_STACK_SIZE_CHANGES = ISOItemTagsProvider.create("no_block_stack_size_changes");
    public static final TagKey<Item> NO_FOOD_STACK_SIZE_CHANGES = ISOItemTagsProvider.create("no_food_stack_size_changes");

    @Config(description = "The formula to calculate the stack size of a food item. Variables as nutrition, saturation, eat_seconds as numbers and fast_food as boolean can be used. Set to empty to disable this. This is evaluated with EvalEx https://ezylang.github.io/EvalEx/concepts/parsing_evaluation.html.")
    public static String foodStackReductionFormula = "ROUND(MAX(64 / MAX(nutrition, 1), 1), 0)";
    @Config(min = 0.01d, name = "Item Stack Multiplier", description = "Items max stack sizes (excluding blocks and foods) will be multiplied by this value. Setting to 1 will disable this.")
    public static Double itemStackMultiplier = 2d;
    @Config(min = 0.01d, description = "All the blocks max stack sizes will be multiplied by this value. Setting to 1 will disable this.")
    public static Double blockStackMultiplier = 2d;

	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
        super.init(module, enabledByDefault, canBeDisabled);
        ItemComponentsReloadListener.PROGRAMMATIC_PROVIDERS.add((registryAccess, patches) -> {
            if (!this.isEnabled()) return;
            processItemStackSizes(patches);
            processBlockStackSizes(patches);
            processFoodStackSizes(patches);
        });
    }

    /**
     * @return the fullness shown in the tooltip of a full bundle: the vanilla one scaled by the highest between the item
     * and block multipliers, so that an item with the highest max stack size counts as 1
     */
    public static int getBundleTooltipMax(int vanillaMax) {
        if (!isEnabled(StackSizes.class))
            return vanillaMax;
        return Mth.clamp((int) Math.round(vanillaMax * Math.max(itemStackMultiplier, blockStackMultiplier)), 1, ItemComponentsFeature.getStackLimit());
    }

    private static void processItemStackSizes(Map<Item, DataComponentPatch> patches) {
        if (itemStackMultiplier == 1d)
            return;

        for (Item item : BuiltInRegistries.ITEM) {
            DataComponentMap components = ItemComponentsReloadListener.getUnpatchedComponents(item);
            int base = components.getOrDefault(DataComponents.MAX_STACK_SIZE, 1);
            if (item instanceof BlockItem
                    || base == 1
                    || (components.has(DataComponents.FOOD) && !item.builtInRegistryHolder().is(NO_FOOD_STACK_SIZE_CHANGES))
                    || item.builtInRegistryHolder().is(NO_ITEM_STACK_SIZE_CHANGES))
                continue;

            int stackSize = Mth.clamp((int) Math.round(base * itemStackMultiplier), 1, ItemComponentsFeature.getStackLimit());
            patches.put(item, DataComponentPatch.builder().set(DataComponents.MAX_STACK_SIZE, stackSize).build());
        }
    }

    private static void processBlockStackSizes(Map<Item, DataComponentPatch> patches) {
        if (blockStackMultiplier == 1d)
            return;

        for (Item item : BuiltInRegistries.ITEM) {
            int base = ItemComponentsReloadListener.getUnpatchedComponents(item).getOrDefault(DataComponents.MAX_STACK_SIZE, 1);
            if (!(item instanceof BlockItem)
                    || base == 1
                    || item.builtInRegistryHolder().is(NO_BLOCK_STACK_SIZE_CHANGES))
                continue;

            int stackSize = Mth.clamp((int) Math.round(base * blockStackMultiplier), 1, ItemComponentsFeature.getStackLimit());
            patches.put(item, DataComponentPatch.builder().set(DataComponents.MAX_STACK_SIZE, stackSize).build());
        }
    }

    private static void processFoodStackSizes(Map<Item, DataComponentPatch> patches) {
        if (foodStackReductionFormula.isBlank())
            return;

        for (Item item : BuiltInRegistries.ITEM) {
            FoodProperties food = ItemComponentsReloadListener.getUnpatchedComponents(item).get(DataComponents.FOOD);
            if (food == null || item.builtInRegistryHolder().is(NO_FOOD_STACK_SIZE_CHANGES))
                continue;

            int stackSize = Mth.clamp((int) MCUtils.computeFoodFormula(food, foodStackReductionFormula), 1, ItemComponentsFeature.getStackLimit());
            patches.put(item, DataComponentPatch.builder().set(DataComponents.MAX_STACK_SIZE, stackSize).build());
        }
    }
}