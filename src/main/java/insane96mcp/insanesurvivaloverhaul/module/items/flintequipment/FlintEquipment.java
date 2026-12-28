package insane96mcp.insanesurvivaloverhaul.module.items.flintequipment;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.module.misc.Packs;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import insane96mcp.insanesurvivaloverhaul.setup.ModIds;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.registries.DeferredHolder;

@ConfigType(ModConfig.Type.COMMON)
@LoadFeature(module = ISOModules.ITEMS, description = "Adds flint equipment, with the same stats as wooden equipment.")
public class FlintEquipment extends Feature {
	//Same as Tiers.WOOD, but repaired with flint
	public static final SimpleTier ITEM_TIER = new SimpleTier(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 2f, 0f, 15, () -> Ingredient.of(Items.FLINT));

	public static final DeferredHolder<Item, SwordItem> SWORD = ISORegistries.ITEMS.register(
			"flint_sword", () -> new SwordItem(ITEM_TIER, new Item.Properties().attributes(SwordItem.createAttributes(ITEM_TIER, 3, -2.4F)))
	);
	public static final DeferredHolder<Item, ShovelItem> SHOVEL = ISORegistries.ITEMS.register(
			"flint_shovel", () -> new ShovelItem(ITEM_TIER, new Item.Properties().attributes(ShovelItem.createAttributes(ITEM_TIER, 1.5F, -3.0F)))
	);
	public static final DeferredHolder<Item, PickaxeItem> PICKAXE = ISORegistries.ITEMS.register(
			"flint_pickaxe", () -> new PickaxeItem(ITEM_TIER, new Item.Properties().attributes(PickaxeItem.createAttributes(ITEM_TIER, 1.0F, -2.8F)))
	);
	public static final DeferredHolder<Item, AxeItem> AXE = ISORegistries.ITEMS.register(
			"flint_axe", () -> new AxeItem(ITEM_TIER, new Item.Properties().attributes(AxeItem.createAttributes(ITEM_TIER, 6.0F, -3.2F)))
	);
	public static final DeferredHolder<Item, HoeItem> HOE = ISORegistries.ITEMS.register(
			"flint_hoe", () -> new HoeItem(ITEM_TIER, new Item.Properties().attributes(HoeItem.createAttributes(ITEM_TIER, 0.0F, -3.0F)))
	);

	//Registered only if Shields+ is installed, see FlintShieldIntegration
	public static final ResourceLocation SHIELD_ID = InsaneSO.id("flint_shield");

	static {
		if (ModList.get().isLoaded(ModIds.SHIELDS_PLUS))
			FlintShieldIntegration.init();
	}

	@Override
	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
		super.init(module, enabledByDefault, canBeDisabled);
		InsaneSO.addServerPack("flint_equipment", "Insane's Survival Overhaul Flint Equipment", () -> this.isEnabled() && !Packs.disableAllDataPacks);
	}
}
