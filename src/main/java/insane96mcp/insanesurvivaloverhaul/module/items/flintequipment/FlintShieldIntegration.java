package insane96mcp.insanesurvivaloverhaul.module.items.flintequipment;

import insane96mcp.insanelib.util.CreativeTabsUtils;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import insane96mcp.shieldsplus.setup.SPItems;
import insane96mcp.shieldsplus.world.item.SPShieldItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Shields+ integration, only loaded when Shields+ is installed.
 */
public class FlintShieldIntegration {
	//Same stats as Shields+'s Wooden Shield
	public static final DeferredHolder<Item, SPShieldItem> SHIELD = ISORegistries.ITEMS.register(
			FlintEquipment.SHIELD_ID.getPath(), () -> new SPShieldItem(new Item.Properties().durability(84), 2f, Ingredient.of(Items.FLINT))
	);

	public static void init() {
		//Shields+ registers the "blocking" item property for every shield in this list on client setup
		SPItems.SHIELDS.add(SHIELD);
	}

	public static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
		//ISO loads after Shields+, so the Wooden Shield is already in the tab
		CreativeTabsUtils.addAfter(event, SPItems.WOODEN_SHIELD.get(), SHIELD);
	}
}
