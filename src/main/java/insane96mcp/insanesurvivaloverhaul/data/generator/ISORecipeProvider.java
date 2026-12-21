package insane96mcp.insanesurvivaloverhaul.data.generator;

import insane96mcp.insanelib.data.FeatureEnabledCondition;
import insane96mcp.insanelib.data.ObjTag;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.combat.bows.Bows;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingFeature;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingRecipe;
import insane96mcp.insanesurvivaloverhaul.module.farming.crops.Crops;
import insane96mcp.insanesurvivaloverhaul.module.items.dagger.DaggerEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.explosivebarrel.ExplosiveBarrel;
import insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompasscloning.LodestoneCompassCloningRecipe;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.Pouch;
import insane96mcp.insanesurvivaloverhaul.module.items.repairkit.RepairKitRepairRecipe;
import insane96mcp.insanesurvivaloverhaul.module.items.repairkit.RepairKits;
import insane96mcp.insanesurvivaloverhaul.module.mining.miningcharge.MiningCharge;
import insane96mcp.insanesurvivaloverhaul.module.misc.glowblock.GlowBlockFeature;
import insane96mcp.insanesurvivaloverhaul.module.mobs.spawning.Spawning;
import insane96mcp.insanesurvivaloverhaul.module.sleep.Cloth;
import insane96mcp.insanesurvivaloverhaul.module.world.CyanFlower;
import insane96mcp.insanesurvivaloverhaul.module.world.Sextant;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.NotCondition;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ISORecipeProvider extends RecipeProvider {
    public ISORecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, Bows.SHORTBOW.get(), 1)
                .pattern("WS")
                .pattern("WS")
                .define('S', Items.STRING)
                .define('W', Items.STICK)
                .unlockedBy("has_string", has(Items.STRING))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Bows")));

        new ShapedRecipeBuilder(RecipeCategory.BUILDING_BLOCKS, Spawning.ECHO_LANTERN.item().get(), 1)
                .pattern(" S ")
                .pattern("SNS")
                .pattern(" S ")
                .define('S', Items.ECHO_SHARD)
                .define('N', Items.NETHER_STAR)
                .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Spawning")));

        new ShapedRecipeBuilder(RecipeCategory.TOOLS, Pouch.ITEM.get(), 1)
                .pattern("LSL")
                .pattern("I I")
                .pattern("LLL")
                .define('S', Items.STRING)
                .define('I', Items.IRON_INGOT)
                .define('L', Cloth.ITEM.get())
                .unlockedBy("has_cloth", has(Cloth.ITEM.get()))
                .unlockedBy("has_string", has(Items.STRING))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Pouch"), new FeatureEnabledCondition("Cloth")));
        // Same recipe with Leather when Cloth is disabled
        new ShapedRecipeBuilder(RecipeCategory.TOOLS, Pouch.ITEM.get(), 1)
                .pattern("LSL")
                .pattern("I I")
                .pattern("LLL")
                .define('S', Items.STRING)
                .define('I', Items.IRON_INGOT)
                .define('L', Items.LEATHER)
                .unlockedBy("has_leather", has(Items.LEATHER))
                .unlockedBy("has_string", has(Items.STRING))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Pouch"), new NotCondition(new FeatureEnabledCondition("Cloth"))), InsaneSO.id("pouch_from_leather"));

        new ShapelessRecipeBuilder(RecipeCategory.TOOLS, Sextant.ITEM.get(), 1)
                .requires(Items.SPYGLASS)
                .requires(Items.IRON_INGOT)
                .requires(Items.GOLD_NUGGET)
                .unlockedBy("has_spyglass", has(Items.SPYGLASS))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Sextant")));

        new ShapelessRecipeBuilder(RecipeCategory.MISC, Items.FLINT, 1)
                .requires(Items.GRAVEL, 3)
                .unlockedBy("has_gravel", has(Items.GRAVEL))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Coal & Fire")));

        new ShapelessRecipeBuilder(RecipeCategory.MISC, Items.CYAN_DYE, 1)
                .requires(CyanFlower.FLOWER.item().get(), 1)
                .unlockedBy("has_flower", has(CyanFlower.FLOWER.item().get()))
                .save(recipeOutput);

        new ShapelessRecipeBuilder(RecipeCategory.MISC, Items.PURPLE_DYE, 1)
                .requires(Crops.SOLANUM_NEOROSSII.item().get(), 1)
                .unlockedBy("has_flower", has(Crops.SOLANUM_NEOROSSII.item().get()))
                .save(recipeOutput);

        new ShapedRecipeBuilder(RecipeCategory.BUILDING_BLOCKS, GlowBlockFeature.GLOW_BLOCK.item().get(), 1)
                .pattern("ASA")
                .pattern("SCS")
                .pattern("ASA")
                .define('A', Items.AMETHYST_SHARD)
                .define('S', Items.GLOW_BERRIES)
                .define('C', Items.COPPER_BLOCK)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .unlockedBy("has_glow_berries", has(Items.GLOW_BERRIES))
                .unlockedBy("has_copper_block", has(Items.COPPER_BLOCK))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Glow block")));

        new ShapelessRecipeBuilder(RecipeCategory.REDSTONE, ExplosiveBarrel.BLOCK.item().get(), 1)
                .requires(Items.BARREL)
                .requires(Items.TNT)
                .unlockedBy("has_tnt", has(Items.TNT))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Explosive barrel")));

        new ShapedRecipeBuilder(RecipeCategory.REDSTONE, MiningCharge.BLOCK.item().get(), 2)
                .pattern(" T ")
                .pattern(" S ")
                .pattern("NNN")
                .define('T', Items.TNT)
                .define('S', Items.SLIME_BALL)
                .define('N', Items.IRON_NUGGET)
                .unlockedBy("has_tnt", has(Items.TNT))
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Mining charge")));

        RecipeOutput daggerOutput = recipeOutput.withConditions(new FeatureEnabledCondition("Daggers"));
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.WOODEN_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(daggerOutput);
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.STONE_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', ItemTags.STONE_TOOL_MATERIALS)
                .define('S', Items.STICK)
                .unlockedBy("has_stone_tool_materials", has(ItemTags.STONE_TOOL_MATERIALS))
                .save(daggerOutput);
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.IRON_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', Items.IRON_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(daggerOutput);
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.GOLDEN_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', Items.GOLD_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(daggerOutput);
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.DIAMOND_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', Items.DIAMOND)
                .define('S', Items.STICK)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(daggerOutput);
        new ShapedRecipeBuilder(RecipeCategory.COMBAT, DaggerEquipment.COPPER_DAGGER.get(), 1)
                .pattern("I ")
                .pattern(" S")
                .define('I', Items.COPPER_INGOT)
                .define('S', Items.STICK)
                .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
                .save(daggerOutput);
        netheriteSmithing(daggerOutput, DaggerEquipment.DIAMOND_DAGGER.get(), RecipeCategory.COMBAT, DaggerEquipment.NETHERITE_DAGGER.get());

        RecipeOutput repairKitOutput = recipeOutput.withConditions(new FeatureEnabledCondition("Repair Kits"));
        SpecialRecipeBuilder.special(RepairKitRepairRecipe::new)
                .save(repairKitOutput, InsaneSO.id("repair_kit_repairing"));

        for (RepairKits.RepairKitMaterial entry : RepairKits.DEFAULT_MATERIALS) {
            entry.ingredient().left().ifPresent(item -> repairKit(repairKitOutput, entry.name(), entry.binder(), item, entry.material(), entry.color(), entry.materialRatio(), entry.maxRepair()));
            entry.ingredient().right().ifPresent(tag -> repairKit(repairKitOutput, entry.name(), entry.binder(), tag, entry.material(), entry.color(), entry.materialRatio(), entry.maxRepair()));
        }

        SpecialRecipeBuilder.special(LodestoneCompassCloningRecipe::new)
                .save(recipeOutput.withConditions(new FeatureEnabledCondition("Lodestone compass cloning")), InsaneSO.id("lodestone_compass_cloning"));

        RecipeOutput fletchingOutput = recipeOutput.withConditions(new FeatureEnabledCondition("Fletching"));
        fletchingRecipe(fletchingOutput, "quartz_arrow", Items.ARROW, 1, Items.QUARTZ,
                new ItemStack(FletchingFeature.QUARTZ_ARROW_ITEM.get(), 1));
        fletchingRecipe(fletchingOutput, "diamond_arrow", Items.ARROW, 12, Items.DIAMOND,
                new ItemStack(FletchingFeature.DIAMOND_ARROW_ITEM.get(), 12));
        fletchingRecipe(fletchingOutput, "explosive_arrow", Items.ARROW, 4, Items.TNT,
                new ItemStack(FletchingFeature.EXPLOSIVE_ARROW_ITEM.get(), 4));
        fletchingRecipe(fletchingOutput, "torch_arrow", Items.ARROW, 1, Items.TORCH,
                new ItemStack(FletchingFeature.TORCH_ARROW_ITEM.get(), 1));
        fletchingRecipe(fletchingOutput, "ice_arrow", Items.ARROW, 4, Items.BLUE_ICE,
                new ItemStack(FletchingFeature.ICE_ARROW_ITEM.get(), 4));

        // Additional (non-overriding) way to make vanilla arrows via the fletching table, on top of their normal crafting table recipe.
        fletchingRecipe(fletchingOutput, "arrow_from_feather", Items.STICK, 1, Items.FEATHER, Items.FLINT,
                new ItemStack(Items.ARROW, 6));
        // Spectral arrows are only made in the fletching table while the feature is enabled.
        fletchingRecipe(fletchingOutput, "spectral_arrow", Items.ARROW, 2, Items.GLOWSTONE_DUST,
                new ItemStack(Items.SPECTRAL_ARROW, 2));
        // Overrides the vanilla recipe with an identical one that only loads when the feature is disabled.
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.SPECTRAL_ARROW, 2)
                .define('#', Items.GLOWSTONE_DUST)
                .define('X', Items.ARROW)
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput.withConditions(new NotCondition(new FeatureEnabledCondition("Fletching"))));

        fletchingRecipe(fletchingOutput.withConditions(new FeatureEnabledCondition("Cloth")), "arrow_from_cloth", Items.STICK, 1, Cloth.ITEM.get(), Items.FLINT,
                new ItemStack(Items.ARROW, 3));
    }

    /**
     * A fletching recipe upgrading {@code ingredientCount} vanilla arrows into an equal count of one of the
     * mod's arrows, using one of {@code catalyst} as the second ingredient. Quantities are carried over from
     * the 1.20.1 port.
     */
    private static void fletchingRecipe(RecipeOutput recipeOutput, String name, Item ingredient, int ingredientCount, Item catalyst, ItemStack result) {
        fletchingRecipe(recipeOutput, name, ingredient, ingredientCount, catalyst, null, result);
    }

    private static void fletchingRecipe(RecipeOutput recipeOutput, String name, Item ingredient, int ingredientCount, Item catalyst1, @Nullable Item catalyst2, ItemStack result) {
        ResourceLocation id = InsaneSO.id("fletching/" + name);
        FletchingRecipe recipe = new FletchingRecipe(
                SizedIngredient.of(ingredient, ingredientCount),
                SizedIngredient.of(catalyst1, 1),
                Optional.ofNullable(catalyst2).map(item -> SizedIngredient.of(item, 1)),
                result);
        Advancement.Builder advancement = recipeOutput.advancement()
                .addCriterion("has_ingredient", has(ingredient))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        recipeOutput.accept(id, recipe, advancement.build(id.withPrefix("recipes/combat/")));
    }

    /**
     * A repair kit is crafted from a binder (amethyst shard for metals, flint for copper and non-metals) plus its target material; the resulting stack carries
     * the material's id in its {@link ISORegistries#REPAIR_KIT_MATERIAL} component and a tint color in its
     * {@link ISORegistries#REPAIR_KIT_COLOR} component.
     */
    private static void repairKit(RecipeOutput recipeOutput, String materialName, ItemLike binder, ItemLike ingredient, ObjTag<Item> material, int color, @Nullable Double materialRatio, @Nullable Double maxRepair) {
        new ShapelessRecipeBuilder(RecipeCategory.TOOLS, RepairKits.of(material, color, materialRatio, maxRepair))
                .requires(binder)
                .requires(ingredient)
                .unlockedBy("has_" + materialName, has(ingredient))
                .save(recipeOutput, InsaneSO.id("repair_kit/from_" + materialName));
    }

    private static void repairKit(RecipeOutput recipeOutput, String materialName, ItemLike binder, TagKey<Item> ingredient, ObjTag<Item> material, int color, @Nullable Double materialRatio, @Nullable Double maxRepair) {
        new ShapelessRecipeBuilder(RecipeCategory.TOOLS, RepairKits.of(material, color, materialRatio, maxRepair))
                .requires(binder)
                .requires(ingredient)
                .unlockedBy("has_" + materialName, has(ingredient))
                .save(recipeOutput, InsaneSO.id("repair_kit/from_" + materialName));
    }
}
