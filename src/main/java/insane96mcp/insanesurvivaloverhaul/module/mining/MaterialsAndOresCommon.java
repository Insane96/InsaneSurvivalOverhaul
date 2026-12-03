package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.module.misc.Packs;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.COMMON)
@LoadFeature(module = ISOModules.MINING, description = "Data packs for materials and ores.")
public class MaterialsAndOresCommon extends Feature {
	@Config(description = """
			Enables a data pack with the following changes:
			* Ores are no longer discarded if exposed to air. This applies to: coal, diamonds, gold and lapis (to incentivize cave mining instead of strip mining)
			* Buried (the ones that never generate exposed to air) and medium diamond veins no longer generate (same)
			* Ores generate bigger veins with twice the ore in some biomes: iron in Taigas and Lush Caves, coal in Deserts, copper in Savannas, diamonds in Jungles, lapis in Plains and Meadows, redstone in Oceans
			* Adds advancements telling where each ore is mostly found""")
	public static Boolean oreGenerationOverhaul = true;
	@Config(description = """
			Enables a data pack with the following changes:
			* Stone (Broken with a non Silk-Touch tool) can drop Iron Nuggets
			* Silverfish can drop Iron Nuggets""")
	public static Boolean farmableIronDataPack = false;

	@Config(description = """
			Enables the following changes to vanilla data pack:
			* Smelting Raw Copper takes 2x time, Raw Iron 4x
			* Blasting raw minerals takes 1x time
			* Blasting ores now takes 2x time but yields 2x materials from minerals (2x the normal drops without Fortune), and yields 3x raw minerals for iron, gold and copper
			* You can no longer smelt anything other than Raw Copper and Raw Iron. A Blast Furnace is required
			* Heavily increased experience from smelting ores
			""")
	public static Boolean oreSmelting = true;

	@Override
	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
		super.init(module, enabledByDefault, canBeDisabled);
		InsaneSO.addServerPack("farmable_iron", "Insane's Survival Overhaul Farmable Iron", () -> this.isEnabled() && !Packs.disableAllDataPacks && farmableIronDataPack);
		InsaneSO.addServerPack("ore_smelting", "Insane's Survival Overhaul Ore Smelting", () -> this.isEnabled() && !Packs.disableAllDataPacks && oreSmelting);
		InsaneSO.addServerPack("ore_generation", "Insane's Survival Overhaul Ore Generation Overhaul", MaterialsAndOresCommon::oreGenerationDataPack);
	}

	/**
	 * Whether the Ore Generation Overhaul data pack is active
	 */
	public static boolean oreGenerationDataPack() {
		return isEnabled(MaterialsAndOresCommon.class) && !Packs.disableAllDataPacks && oreGenerationOverhaul;
	}
}
