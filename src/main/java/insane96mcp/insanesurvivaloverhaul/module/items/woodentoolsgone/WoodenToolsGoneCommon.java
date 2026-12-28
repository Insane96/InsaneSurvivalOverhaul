package insane96mcp.insanesurvivaloverhaul.module.items.woodentoolsgone;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.module.misc.Packs;
import net.neoforged.fml.config.ModConfig;

import static insane96mcp.insanesurvivaloverhaul.InsaneSO.addServerPack;

@ConfigType(ModConfig.Type.COMMON)
@LoadFeature(module = ISOModules.ITEMS, description = "Data pack that disables wooden tools crafting, replaces them with flint ones in chests and guides the player to flint tools with advancements.")
public class WoodenToolsGoneCommon extends Feature {
    @Config
    public static Boolean dataPack = true;

    @Override
    public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
        super.init(module, enabledByDefault, canBeDisabled);
        //Higher priority than Disable Stone Tools, as both override the "In the Beginning" (story/mine_stone) advancement
        addServerPack(1, "disable_wooden_tools", "Insane's Survival Overhaul Disable Wooden Tools", () -> this.isEnabled() && !Packs.disableAllDataPacks && dataPack);
    }

    public static boolean isDataPackEnabled() {
        return Feature.isEnabled(WoodenToolsGoneCommon.class) && dataPack && !Packs.disableAllDataPacks;
    }
}
