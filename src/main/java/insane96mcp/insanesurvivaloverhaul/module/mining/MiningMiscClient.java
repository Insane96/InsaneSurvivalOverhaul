package insane96mcp.insanesurvivaloverhaul.module.mining;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.common.util.AttributeUtil;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MINING, canBeDisabled = false)
public class MiningMiscClient extends Feature {
	@Config(description = "Tools with a mining speed set via the minecraft:tool component show it as a tooltip.")
	public static Boolean miningSpeedTooltip = true;

	/**
	 * Adds the mining speed line right after the attribute lines, so it stays grouped with them instead of ending up
	 * after other mods' lines (e.g. runes) appended to the tooltip.
	 */
	@SubscribeEvent
	public void onAttributeTooltips(AddAttributeTooltipsEvent event) {
		if (!isEnabled(MiningMisc.class) || !miningSpeedTooltip)
			return;
		ItemStack stack = event.getStack();
		Tool toolComponent = stack.get(DataComponents.TOOL);
		if (toolComponent == null)
			return;
		toolComponent.rules().stream()
				.filter(r -> r.speed().isPresent())
				.mapToDouble(r -> r.speed().get())
				.findFirst()
				.ifPresent(speed -> {
					// Tools without shown main hand attributes (e.g. shears) need the "When in Main Hand:" header
					if (!event.shouldShow() || AttributeUtil.getSortedModifiers(stack, EquipmentSlotGroup.MAINHAND).isEmpty())
						event.addTooltipLines(Component.empty(), Component.translatable("item.modifiers." + EquipmentSlotGroup.MAINHAND.getSerializedName()).withStyle(ChatFormatting.GRAY));
					event.addTooltipLines(CommonComponents.space()
							.append(Component.translatable("insanesurvivaloverhaul.tool_mining_speed", speed))
							.withStyle(ChatFormatting.DARK_GREEN));
				});
	}
}
