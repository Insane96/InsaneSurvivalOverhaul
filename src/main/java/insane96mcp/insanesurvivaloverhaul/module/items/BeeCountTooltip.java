package insane96mcp.insanesurvivaloverhaul.module.items;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.ITEMS, description = "Bee Nests and Beehives show the amount of contained bees in their tooltip.")
public class BeeCountTooltip extends Feature {
    @SubscribeEvent
    public void onItemTooltip(ItemTooltipEvent event) {
        if (!this.isEnabled())
            return;
        List<BeehiveBlockEntity.Occupant> bees = event.getItemStack().get(DataComponents.BEES);
        if (bees == null)
            return;
        event.getToolTip().add(Component.translatable(InsaneSO.lang("bees_in_hive"), bees.size(), BeehiveBlockEntity.MAX_OCCUPANTS).withStyle(ChatFormatting.GRAY));
    }
}
