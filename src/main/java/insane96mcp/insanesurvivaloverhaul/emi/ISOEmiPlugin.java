package insane96mcp.insanesurvivaloverhaul.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiWorldInteractionRecipe;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.module.base.Wetness;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.animals.AnimalProducts;
import insane96mcp.insanesurvivaloverhaul.module.animals.Breeding;
import insane96mcp.insanesurvivaloverhaul.module.animals.WellFed;
import insane96mcp.insanesurvivaloverhaul.module.blocks.Cacti;
import insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones.GlowingLodestones;
import insane96mcp.insanesurvivaloverhaul.module.blocks.FallingBreaksGlass;
import insane96mcp.insanesurvivaloverhaul.module.blocks.NoSneakBypass;
import insane96mcp.insanesurvivaloverhaul.module.blocks.noteblocks.NoteBlocks;
import insane96mcp.insanesurvivaloverhaul.module.combat.bows.Bows;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingFeature;
import insane96mcp.insanesurvivaloverhaul.module.death.DeathMaxHealthPenalty;
import insane96mcp.insanesurvivaloverhaul.module.death.DeathMaxHealthPenaltyCommon;
import insane96mcp.insanesurvivaloverhaul.module.effects.InvisibilitySplashOnInanimates;
import insane96mcp.insanesurvivaloverhaul.module.effects.TotemResistance;
import insane96mcp.insanesurvivaloverhaul.module.farming.bonemeal.BoneMeal;
import insane96mcp.insanesurvivaloverhaul.module.farming.crops.Crops;
import insane96mcp.insanesurvivaloverhaul.module.farming.crops.CropsCommon;
import insane96mcp.insanesurvivaloverhaul.module.farming.hoes.Hoes;
import insane96mcp.insanesurvivaloverhaul.module.hungerhealth.fooddrinks.FoodDrinks;
import insane96mcp.insanesurvivaloverhaul.module.items.*;
import insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompassalignment.LodestoneCompassAlignment;
import insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompasscloning.LodestoneCompassCloning;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.Pouch;
import insane96mcp.insanesurvivaloverhaul.module.items.repairkit.RepairKitRepairRecipe;
import insane96mcp.insanesurvivaloverhaul.module.items.repairkit.RepairKits;
import insane96mcp.insanesurvivaloverhaul.module.items.shulkerboxes.ShulkerBoxesCommon;
import insane96mcp.insanesurvivaloverhaul.module.items.stonetoolsgone.StoneToolsGoneCommon;
import insane96mcp.insanesurvivaloverhaul.module.items.woodentoolsgone.WoodenToolsGoneCommon;
import insane96mcp.insanesurvivaloverhaul.module.mining.BreakSlabHalves;
import insane96mcp.insanesurvivaloverhaul.module.mining.MaterialsAndOresCommon;
import insane96mcp.insanesurvivaloverhaul.module.mining.ShovelsRemoveSnowLayers;
import insane96mcp.insanesurvivaloverhaul.module.mining.anvilcrafting.AnvilCrafting;
import insane96mcp.insanesurvivaloverhaul.module.mining.anvilcrafting.AnvilRecipeReloadListener;
import insane96mcp.insanesurvivaloverhaul.module.misc.Conduit;
import insane96mcp.insanesurvivaloverhaul.module.misc.EmiInfoPages;
import insane96mcp.insanesurvivaloverhaul.module.misc.Packs;
import insane96mcp.insanesurvivaloverhaul.module.misc.WetEntities;
import insane96mcp.insanesurvivaloverhaul.module.misc.beacon.BeaconFeature;
import insane96mcp.insanesurvivaloverhaul.module.misc.beacon.ISOBeaconBlockEntity;
import insane96mcp.insanesurvivaloverhaul.module.misc.beacon.QuarkBeaconRedirection;
import insane96mcp.insanesurvivaloverhaul.module.misc.lowfish.LowFish;
import insane96mcp.insanesurvivaloverhaul.module.mobs.MiscMobsCommon;
import insane96mcp.insanesurvivaloverhaul.module.mobs.SpiderProofBlocks;
import insane96mcp.insanesurvivaloverhaul.module.mobs.UnsaddleWithShears;
import insane96mcp.insanesurvivaloverhaul.module.mobs.villager.Villagers;
import insane96mcp.insanesurvivaloverhaul.module.mobs.villager.VillagersCommon;
import insane96mcp.insanesurvivaloverhaul.module.movement.Elytra;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Minecarts;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Rails;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.EnergyBoostItem;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.Tiredness;
import insane96mcp.insanesurvivaloverhaul.module.world.*;
import insane96mcp.insanesurvivaloverhaul.module.world.coalfire.CoalFire;
import insane96mcp.insanesurvivaloverhaul.module.world.fallingblocksdamage.FallingBlocksDamage;
import insane96mcp.insanesurvivaloverhaul.module.world.spawners.Spawners;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Fallable;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.Tags;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@EmiEntrypoint
public class ISOEmiPlugin implements EmiPlugin {
	@Override
	public void register(EmiRegistry registry) {
		if (Feature.isEnabled(AnvilCrafting.class)) {
			registry.addCategory(EmiIsoAnvilRecipe.CATEGORY);
			registry.addWorkstation(EmiIsoAnvilRecipe.CATEGORY, EmiStack.of(Items.ANVIL));
			registry.addWorkstation(EmiIsoAnvilRecipe.CATEGORY, EmiStack.of(Items.CHIPPED_ANVIL));
			registry.addWorkstation(EmiIsoAnvilRecipe.CATEGORY, EmiStack.of(Items.DAMAGED_ANVIL));
			registry.addRecipeHandler(MenuType.ANVIL, new AnvilRecipeHandler());

			if (AnvilRecipeReloadListener.RECIPES != null) {
				for (var recipe : AnvilRecipeReloadListener.RECIPES) {
					registry.addRecipe(new EmiIsoAnvilRecipe(recipe));
				}
			}
		}
		if (Feature.isEnabled(Minecarts.class))
			registry.removeEmiStacks(emiStack -> emiStack.getItemStack().is(Items.POWERED_RAIL));
		if (Feature.isEnabled(CoalFire.class) && CoalFire.burntLogsChance > 0) {
			Ingredient fire = Ingredient.of(Items.FLINT, CoalFire.FIRESTARTER.get(), Items.FLINT_AND_STEEL);
			registry.addRecipe(EmiWorldInteractionRecipe.builder()
					.id(InsaneSO.id("/burnt_log"))
					.leftInput(EmiIngredient.of(ItemTags.LOGS_THAT_BURN))
					.rightInput(EmiIngredient.of(fire), false, slotWidget -> slotWidget.appendTooltip(Component.literal("Basically fire").withStyle(ChatFormatting.GREEN)))
					.output(EmiStack.of(CoalFire.BURNT_LOG.item().get())).build());
		}
		if (Feature.isEnabled(FletchingFeature.class)) {
			registry.addCategory(EmiFletchingRecipe.CATEGORY);
			registry.addWorkstation(EmiFletchingRecipe.CATEGORY, EmiStack.of(Items.FLETCHING_TABLE));
			registry.addRecipeHandler(FletchingFeature.FLETCHING_MENU_TYPE.get(), new FletchingRecipeHandler());
			for (var recipe : registry.getRecipeManager().getAllRecipesFor(FletchingFeature.FLETCHING_RECIPE_TYPE.get())) {
				registry.addRecipe(new EmiFletchingRecipe(recipe.id(), recipe.value()));
			}
		}
		if (Feature.isEnabled(RepairKits.class)) {
			// Every repair kit variant is the same Item with different components (material/color); without this,
			// looking up "how to craft" any one variant shows every crafting recipe for repair_kit, since EMI's
			// default recipe lookup only keys by item type.
			registry.setDefaultComparison(RepairKits.ITEM.get(), Comparison.compareComponents());
			addRepairKitRecipes(registry);
		}
		if (Feature.isEnabled(LodestoneCompassCloning.class)) {
			// The tracked position is irrelevant, it's just to show a Lodestone Compass
			ItemStack lodestoneCompass = new ItemStack(Items.COMPASS);
			lodestoneCompass.set(DataComponents.LODESTONE_TRACKER, new LodestoneTracker(Optional.of(GlobalPos.of(Level.OVERWORLD, BlockPos.ZERO)), true));
			registry.addRecipe(new EmiCraftingRecipe(List.of(EmiStack.of(lodestoneCompass), EmiStack.of(Items.COMPASS)), EmiStack.of(lodestoneCompass.copyWithCount(2)),
					InsaneSO.id("/lodestone_compass_cloning"), true));
		}
		if (Feature.isEnabled(EmiInfoPages.class))
			addInfos(registry);
		else
			registry.removeRecipes(ISOEmiPlugin::isStaticInfo);
	}

	/**
	 * Whether the recipe is one of the static info pages in {@code assets/emi/recipe/additions/insanesurvivaloverhaul_*.json}.
	 * EMI gives them the id {@code emi:/generated/recipe/additions/<file name>}.
	 */
	private static boolean isStaticInfo(EmiRecipe recipe) {
		ResourceLocation id = recipe.getId();
		return recipe instanceof EmiInfoRecipe && id != null && id.getNamespace().equals("emi")
				&& id.getPath().startsWith("/generated/recipe/additions/" + InsaneSO.MOD_ID + "_");
	}

	/**
	 * Registers the info pages about changes to vanilla blocks/items, and the ones whose lines depend on config or
	 * that list stacks computed at runtime. Each info is only added when the feature (and config option) it describes
	 * is active. Static pages about ISO's own blocks/items are in {@code assets/emi/recipe/additions/}.
	 * Things already explained by recipes, tooltips or advancements are left out.
	 * Only called when {@link EmiInfoPages} is enabled.
	 */
	private void addInfos(EmiRegistry registry) {
		boolean mobLootChanges = Feature.isEnabled(MiscMobsCommon.class) && MiscMobsCommon.lootChanges && !Packs.disableAllDataPacks;
		boolean earlyShulkerBoxes = Feature.isEnabled(ShulkerBoxesCommon.class) && ShulkerBoxesCommon.earlyGameShulkerBoxes && !Packs.disableAllDataPacks;
		if (Feature.isEnabled(NameTags.class))
			addInfo(registry, emiIngredientOf(Items.NAME_TAG), "name_tag", "items.name_tags");
		if (Feature.isEnabled(NetherPortals.class) && NetherPortals.requireCryingObsidian)
			addInfo(registry, EmiIngredient.of(NetherPortals.PORTAL_CORNERS), "portal_corners", "portal_corners");
		if (Feature.isEnabled(Crops.class))
			addInfo(registry, emiIngredientOf(Items.WHEAT_SEEDS, Items.BEETROOT_SEEDS, Crops.CARROT_SEEDS.get(), Crops.ROOTED_POTATO.get()), "crops",
					CropsCommon.dataPack() ? "crops.wild" : "crops.seeds");
		if (Feature.isEnabled(Tiredness.class)) {
			addInfo(registry, EmiIngredient.of(ItemTags.BEDS), "beds",
					!Tiredness.allowSleepingEvenWhenNotTired ? "beds" : null,
					Tiredness.tiredTiedPhantoms ? "beds.phantoms" : null);
			List<EmiIngredient> energyBoostItems = new ArrayList<>();
			for (EnergyBoostItem energyBoostItem : Tiredness.energyBoostItems) {
				for (Item item : energyBoostItem.getEdible().getAllObjects())
					energyBoostItems.add(EmiStack.of(item));
			}
			if (!energyBoostItems.isEmpty())
				addInfo(registry, EmiIngredient.of(energyBoostItems), "energy_boost", "energy_boost");
		}
		if (Feature.isEnabled(DeathMaxHealthPenalty.class) && Feature.isEnabled(DeathMaxHealthPenaltyCommon.class) && !Packs.disableAllDataPacks)
			addInfo(registry, emiIngredientOf(Items.HEART_OF_THE_SEA, DeathMaxHealthPenalty.CRYSTAL_HEART.get()), "max_health", "max_health", "max_health.sources",
					mobLootChanges ? "max_health.piglin_brute" : null,
					VillagersCommon.isOverhaulEnabled() ? "max_health.librarian" : null);
		if (earlyShulkerBoxes)
			addInfo(registry, emiIngredientOf(Items.SHULKER_SHELL), "shulker_shell", "shulker_shell",
					ModList.get().isLoaded("runeenchanting") ? "shulker_shell.part_breaker" : null);
		if (mobLootChanges)
			addInfo(registry, emiIngredientOf(Items.NETHERITE_SCRAP), "netherite_scrap", "netherite_scrap");
		if (Feature.isEnabled(Elytra.class))
			addInfo(registry, emiIngredientOf(Items.ELYTRA), "elytra",
					Elytra.airResistance < 0.99d ? "elytra.air_resistance" : null,
					Elytra.fireworkBoostTargetSpeed < 1.5d || Elytra.fireworkBoostLerp < 0.5d ? "elytra.firework_boost" : null,
					Elytra.fireworkBoostOffGround ? "elytra.off_ground" : null);
		if (Feature.isEnabled(Bows.class)) {
			addInfo(registry, emiIngredientOf(Items.CROSSBOW), "crossbow",
					Bows.piercingCrossbow ? "crossbow.piercing" : null,
					Bows.crossbowVelocity < 3.15d ? "crossbow.velocity" : null,
					Bows.crossbowInaccuracy < 1d ? "crossbow.accuracy" : null);
			if (Bows.arrowsWaterInertia > 0.6d)
				addInfo(registry, EmiIngredient.of(ItemTags.ARROWS), "arrows", "arrows.water");
		}
		if (Feature.isEnabled(EvaporatingCauldrons.class))
			addInfo(registry, emiIngredientOf(Items.CAULDRON), "cauldron", "cauldron");
		if (Feature.isEnabled(Hoes.class))
			addInfo(registry, EmiIngredient.of(ItemTags.HOES), "hoes", "hoes");
		if (Feature.isEnabled(EnchantedItemsRestrictions.class))
			addInfo(registry, emiIngredientOf(Items.CRAFTING_TABLE, Items.CRAFTER, Items.FURNACE, Items.SMOKER, Items.BLAST_FURNACE), "enchanted_items_restrictions",
					EnchantedItemsRestrictions.noCrafting ? "enchanted_items_restrictions.crafting" : null,
					EnchantedItemsRestrictions.noSmelting ? "enchanted_items_restrictions.smelting" : null,
					EnchantedItemsRestrictions.noFuel ? "enchanted_items_restrictions.fuel" : null);
		if (Feature.isEnabled(EcologicWood.class))
			addInfo(registry, EmiIngredient.of(List.of(EmiIngredient.of(ISOItemTagsProvider.WOODEN_HAND_EQUIPMENT), EmiIngredient.of(EcologicWood.WOODEN_SHIELD))), "wooden_equipment", "wooden_equipment");
		boolean oreGeneration = MaterialsAndOresCommon.oreGenerationDataPack();
		addInfo(registry, emiIngredientOf(Items.COPPER_ORE, Items.DEEPSLATE_COPPER_ORE), "copper_ore",
				Feature.isEnabled(StoneToolsGoneCommon.class) && StoneToolsGoneCommon.dataPack && !Packs.disableAllDataPacks
						? (WoodenToolsGoneCommon.isDataPackEnabled() ? "copper_ore.flint" : "copper_ore")
						: null,
				oreGeneration ? "copper_ore.bigger_veins" : null);
		if (oreGeneration) {
			addInfo(registry, emiIngredientOf(Items.IRON_ORE, Items.DEEPSLATE_IRON_ORE), "iron_ore", "iron_ore.bigger_veins");
			addInfo(registry, emiIngredientOf(Items.COAL_ORE, Items.DEEPSLATE_COAL_ORE), "coal_ore", "coal_ore.bigger_veins");
			addInfo(registry, emiIngredientOf(Items.DIAMOND_ORE, Items.DEEPSLATE_DIAMOND_ORE), "diamond_ore", "diamond_ore.bigger_veins");
			addInfo(registry, emiIngredientOf(Items.LAPIS_ORE, Items.DEEPSLATE_LAPIS_ORE), "lapis_ore", "lapis_ore.bigger_veins");
			addInfo(registry, emiIngredientOf(Items.REDSTONE_ORE, Items.DEEPSLATE_REDSTONE_ORE), "redstone_ore", "redstone_ore.bigger_veins");
		}
		if (Feature.isEnabled(Conduit.class))
			addInfo(registry, emiIngredientOf(Items.CONDUIT), "conduit", "conduit", Conduit.removeHaste ? "conduit.no_haste" : null);
		if (Feature.isEnabled(BeaconFeature.class) && ISOBeaconBlockEntity.isQuarkRedirectionEnabled())
			addInfo(registry, emiIngredientOf(BeaconFeature.BEACON.item().get()), "beacon_redirection",
					QuarkBeaconRedirection.usesCorundum() ? "beacon_redirection.corundum" : "beacon_redirection.amethyst");
		if (Feature.isEnabled(LowFish.class))
			addInfo(registry, emiIngredientOf(Items.FISHING_ROD), "fishing_rod", "fishing_rod");
		if (Feature.isEnabled(Berries.class))
			addInfo(registry, emiIngredientOf(Items.SWEET_BERRIES, Berries.SWEET_BERRY_SEEDS.get()), "sweet_berry_bush",
					Berries.noDamageIfDressed ? "sweet_berry_bush" : null,
					BerriesCommon.dataPack() ? "sweet_berry_seeds" : null,
					BerriesCommon.dataPack() && VillagersCommon.isOverhaulEnabled() ? "sweet_berry_seeds.trades" : null);
		if (Feature.isEnabled(FoodDrinks.class) && FoodDrinks.buffCake)
			addInfo(registry, emiIngredientOf(Items.CAKE), "cake", "cake");
		if (Feature.isEnabled(Sponges.class))
			addInfo(registry, emiIngredientOf(Items.SPONGE, Items.WET_SPONGE), "sponge", "sponge", Sponges.dryWetWeather ? "sponge.weather" : null);
		if (Feature.isEnabled(Minecarts.class)) {
			if (Minecarts.uniformSpeed)
				addInfo(registry, emiIngredientOf(Items.MINECART, Items.CHEST_MINECART, Items.HOPPER_MINECART, Items.TNT_MINECART), "minecarts", "minecarts");
			if (Minecarts.furnaceMinecartsAcceptAnyFuel)
				addInfo(registry, emiIngredientOf(Items.FURNACE_MINECART), "furnace_minecart", "furnace_minecart");
			if (Minecarts.shearsRemoveBlocks)
				addInfo(registry, emiIngredientOf(Items.CHEST_MINECART, Items.FURNACE_MINECART, Items.HOPPER_MINECART, Items.TNT_MINECART, Items.SHEARS), "minecart_shears", "minecart_shears");
		}
		if (Rails.canExtendLine())
			addInfo(registry, EmiIngredient.of(ItemTags.RAILS), "rail_placement", "rail_placement");
		if (Feature.isEnabled(ShovelsRemoveSnowLayers.class))
			addInfo(registry, EmiIngredient.of(ItemTags.SHOVELS), "shovels", "shovels");
		if (Feature.isEnabled(BreakSlabHalves.class))
			addInfo(registry, EmiIngredient.of(ItemTags.SLABS), "slabs", "slabs");
		if (Feature.isEnabled(SpiderProofBlocks.class)) {
			List<EmiIngredient> spidersCantClimb = getBlocksInTag(SpiderProofBlocks.SPIDERS_CANT_CLIMB);
			if (!spidersCantClimb.isEmpty())
				addInfo(registry, EmiIngredient.of(spidersCantClimb), "spiders_cant_climb", "spiders_cant_climb");
		}
		if (Feature.isEnabled(UnsaddleWithShears.class))
			addInfo(registry, emiIngredientOf(Items.SADDLE, Items.SHEARS), "unsaddle", "unsaddle");
		if (Feature.isEnabled(InvisibilitySplashOnInanimates.class))
			addInfo(registry, EmiIngredient.of(List.of(
					EmiStack.of(PotionContents.createItemStack(Items.SPLASH_POTION, Potions.INVISIBILITY)),
					EmiStack.of(PotionContents.createItemStack(Items.SPLASH_POTION, Potions.LONG_INVISIBILITY)))), "invisibility_splash", "invisibility_splash");
		if (Feature.isEnabled(WetEntities.class) && Wetness.duration > 0d)
			addInfo(registry, EmiIngredient.of(List.of(
					EmiStack.of(PotionContents.createItemStack(Items.SPLASH_POTION, Potions.WATER)),
					EmiStack.of(PotionContents.createItemStack(Items.LINGERING_POTION, Potions.WATER)))), "wet_entities",
					"wet_entities",
					WetEntities.extinguishFire ? "wet_entities.fire" : null,
					WetEntities.preventSunBurn ? "wet_entities.sun" : null,
					WetEntities.spidersCantClimb ? "wet_entities.spiders" : null);
		if (Feature.isEnabled(EnderPearlLifespan.class))
			addInfo(registry, emiIngredientOf(Items.ENDER_PEARL), "ender_pearl", "ender_pearl");
		boolean chickensCantBreed = Breeding.isBreedingDisabled(EntityType.CHICKEN);
		addInfo(registry, emiIngredientOf(Items.EGG), "egg",
				chickensCantBreed ? "egg.no_breeding" : null,
				chickensCantBreed && Feature.isEnabled(WellFed.class) && Feature.isEnabled(AnimalProducts.class) && Feature.isEnabled(Packs.class) && !Packs.disableAllDataPacks && Packs.livestock ? "egg.well_fed" : null,
				Feature.isEnabled(AnimalProducts.class) ? "egg.crowd" : null);
		if (Feature.isEnabled(FallingBlocksDamage.class)) {
			List<EmiIngredient> fallingBlocks = new ArrayList<>();
			BuiltInRegistries.BLOCK.forEach(block -> {
				if (block instanceof Fallable && FallingBlocksDamage.hurtsEntities(block.defaultBlockState()) && block.asItem() != Items.AIR)
					fallingBlocks.add(EmiStack.of(block.asItem()));
			});
			if (!fallingBlocks.isEmpty())
				addInfo(registry, EmiIngredient.of(fallingBlocks), "falling_blocks_damage", "falling_blocks_damage");
		}
		if (Feature.isEnabled(CoalFire.class))
			addInfo(registry, emiIngredientOf(Items.CAMPFIRE, Items.SOUL_CAMPFIRE), "campfire",
					CoalFire.unlitCampfires ? "campfire.unlit" : null,
					CoalFire.campfireTurnOffUnderRain ? "campfire.rain" : null);
		if (Feature.isEnabled(Spawners.class))
			addInfo(registry, emiIngredientOf(Items.SPAWNER), "spawner",
					Spawners.ignoreLight ? "spawner.ignore_light" : null,
					Spawners.disableSpawners$enabled ? "spawner.disable" : null,
					Spawners.disableSpawners$enabled && Spawners.reEnableWithSpawnerReactivator ? "spawner.reactivate" : null);
		if (Feature.isEnabled(BoneMeal.class)) {
			addInfo(registry, emiIngredientOf(Items.BONE_MEAL), "bone_meal",
					BoneMeal.richFarmland$enable ? "bone_meal.rich_farmland" : null,
					BoneMeal.richFarmland$enable && BoneMeal.richFarmland$disableBoneMeal ? "bone_meal.no_crops" : null,
					BoneMeal.boneMealDirtToGrass ? "bone_meal.dirt_to_grass" : null,
					BoneMeal.boneMealCanesAndCactus.max > 0 ? "bone_meal.canes_and_cactus" : null);
		}
		if (Feature.isEnabled(FallingBreaksGlass.class)) {
			List<EmiIngredient> breakOnFall = getBlocksInTag(FallingBreaksGlass.BREAK_ON_FALL);
			if (!breakOnFall.isEmpty())
				addInfo(registry, EmiIngredient.of(breakOnFall), "break_on_fall", "break_on_fall");
		}
		if (Feature.isEnabled(TotemResistance.class))
			addInfo(registry, emiIngredientOf(Items.TOTEM_OF_UNDYING), "totem_of_undying", "totem_of_undying");
		if (Feature.isEnabled(NoteBlocks.class))
			addInfo(registry, emiIngredientOf(Items.NOTE_BLOCK), "note_block",
					NoteBlocks.lessRestrictive ? "note_block" : null,
					NoteBlocks.reverseTuning ? "note_block.reverse_tuning" : null,
					NoteBlocks.exactTuning ? "note_block.exact_tuning" : null,
					NoteBlocks.playOnLanding ? "note_block.landing" : null);
		if (Feature.isEnabled(TridentsToggleLevers.class))
			addInfo(registry, emiIngredientOf(Items.TRIDENT, Items.LEVER), "trident", "trident");
		if (Feature.isEnabled(GlowingLodestones.class))
			addInfo(registry, emiIngredientOf(Items.LODESTONE, GlowingLodestones.GLOW_BLOCK.item().get()), "glowing_lodestones",
					"glowing_lodestones", "glowing_lodestones.alignment");
		if (Feature.isEnabled(LodestoneCompassAlignment.class)) {
			// The tracked position is irrelevant, it's just to show a Lodestone Compass
			ItemStack lodestoneCompass = new ItemStack(Items.COMPASS);
			lodestoneCompass.set(DataComponents.LODESTONE_TRACKER, new LodestoneTracker(Optional.of(GlobalPos.of(Level.OVERWORLD, BlockPos.ZERO)), true));
			addInfo(registry, EmiStack.of(lodestoneCompass), "lodestone_compass_alignment", "lodestone_compass_alignment");
		}
		if (Feature.isEnabled(Cacti.class))
			addInfo(registry, emiIngredientOf(Items.CACTUS), "cactus",
					Cacti.stable ? "cactus" : null,
					Cacti.noDamageIfDressed ? "cactus.dressed" : null,
					Cacti.itemSafe ? "cactus.item_safe" : null);
		if (Feature.isEnabled(NoSneakBypass.class)) {
			List<EmiIngredient> noSneakBypass = new ArrayList<>();
			for (Block block : List.of(Blocks.MAGMA_BLOCK, Blocks.SLIME_BLOCK, Blocks.TURTLE_EGG, Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE)) {
				if (!block.defaultBlockState().is(NoSneakBypass.BLACKLIST))
					noSneakBypass.add(EmiStack.of(block));
			}
			if (!noSneakBypass.isEmpty())
				addInfo(registry, EmiIngredient.of(noSneakBypass), "no_sneak_bypass", "no_sneak_bypass");
		}
		if (earlyShulkerBoxes)
			addInfo(registry, EmiIngredient.of(Tags.Items.SHULKER_BOXES), "shulker_box", "shulker_box.fire_resistant",
					Feature.isEnabled(Pouch.class) ? "shulker_box_from_pouches" : null);
		if (Villagers.isActive())
			addInfo(registry, EmiIngredient.of(Villagers.CURE_ITEMS), "zombie_villager_cure", "zombie_villager_cure",
					Villagers.unemployedZombieVillagers ? "zombie_villager_cure.unemployed" : null,
					Villagers.zombieKillsRemoveProfession ? "zombie_villager_cure.lose_job" : null,
					Villagers.convalescence ? "zombie_villager_cure.convalescence" : null,
					Villagers.restockOnlyAfterSleeping ? "zombie_villager_cure.restock_after_sleeping" : null);
	}

	/**
	 * Returns the blocks in the tag that have an item
	 */
	private static List<EmiIngredient> getBlocksInTag(TagKey<Block> tag) {
		List<EmiIngredient> blocks = new ArrayList<>();
		BuiltInRegistries.BLOCK.getTagOrEmpty(tag).forEach(holder -> {
			Item item = holder.value().asItem();
			if (item != Items.AIR)
				blocks.add(EmiStack.of(item));
		});
		return blocks;
	}

	/**
	 * Adds an info page with a line for each non-null lang key (relative to "emi.info.insanesurvivaloverhaul."). Nothing is added if every key is null.
	 */
	private void addInfo(EmiRegistry registry, EmiIngredient ingredient, String id, @Nullable String... langKeys) {
		List<Component> lines = new ArrayList<>();
		for (String langKey : langKeys) {
			if (langKey != null)
				lines.add(Component.translatable("emi.info.insanesurvivaloverhaul." + langKey));
		}
		if (lines.isEmpty())
			return;
		registry.addRecipe(new EmiInfoRecipe(List.of(ingredient), lines, InsaneSO.id("/info/" + id)));
	}

	/**
	 * Repair Kit repairs are a special crafting recipe, which EMI can't display. For every repair kit obtainable via
	 * crafting, shows a crafting recipe for each item it can repair: the item at 0 durability plus as many kits as
	 * needed to fully repair it (or as much as kits can). The result is computed by the actual recipe, so it reflects
	 * config and integrations.
	 */
	private void addRepairKitRecipes(EmiRegistry registry) {
		Level level = Minecraft.getInstance().level;
		if (level == null)
			return;
		RegistryAccess registryAccess = level.registryAccess();
		RepairKitRepairRecipe repairRecipe = new RepairKitRepairRecipe(CraftingBookCategory.EQUIPMENT);

		// Collect one kit per material from the crafting recipes producing a repair kit
		Map<String, ItemStack> kits = new LinkedHashMap<>();
		for (RecipeHolder<CraftingRecipe> holder : registry.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
			ItemStack result = holder.value().getResultItem(registryAccess);
			if (!result.is(RepairKits.ITEM.get()))
				continue;
			String material = result.get(ISORegistries.REPAIR_KIT_MATERIAL.get());
			if (material != null)
				kits.putIfAbsent(material, result.copyWithCount(1));
		}

		for (ItemStack kit : kits.values()) {
			for (Item item : BuiltInRegistries.ITEM) {
				ItemStack damaged = new ItemStack(item);
				if (!damaged.isDamageableItem())
					continue;
				damaged.setDamageValue(damaged.getMaxDamage());
				// Add kits until the item is fully repaired, an extra kit doesn't repair any further (e.g. Max repair < 1) or the grid is full
				ItemStack repaired = ItemStack.EMPTY;
				int kitsUsed = 0;
				for (int kitAmount = 1; kitAmount <= 8; kitAmount++) {
					List<ItemStack> grid = new ArrayList<>(9);
					grid.add(damaged);
					for (int i = 0; i < 8; i++)
						grid.add(i < kitAmount ? kit : ItemStack.EMPTY);
					CraftingInput input = CraftingInput.of(3, 3, grid);
					if (!repairRecipe.matches(input, level))
						break;
					ItemStack result = repairRecipe.assemble(input, registryAccess);
					if (result.isEmpty() || (!repaired.isEmpty() && result.getDamageValue() >= repaired.getDamageValue()))
						break;
					repaired = result;
					kitsUsed = kitAmount;
					if (repaired.getDamageValue() == 0)
						break;
				}
				if (repaired.isEmpty())
					continue;
				List<EmiIngredient> inputs = new ArrayList<>();
				inputs.add(EmiStack.of(damaged));
				for (int i = 0; i < kitsUsed; i++)
					inputs.add(EmiStack.of(kit));
				ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(item);
				String material = kit.get(ISORegistries.REPAIR_KIT_MATERIAL.get()).replace("#", "").replace(':', '/');
				registry.addRecipe(new EmiCraftingRecipe(inputs, EmiStack.of(repaired),
						InsaneSO.id("/repair_kit/%s/%s/%s".formatted(material, itemId.getNamespace(), itemId.getPath())), true));
			}
		}
	}

	public static EmiIngredient emiIngredientOf(Item... item) {
		return EmiIngredient.of(Ingredient.of(item));
	}
}
