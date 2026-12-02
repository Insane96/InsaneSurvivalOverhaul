package insane96mcp.insanesurvivaloverhaul.module.misc.clientutility;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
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
@LoadFeature(module = ISOModules.MISC, description = "Small client-side quality of life additions.")
public class ClientUtility extends Feature {

    @Config(description = "Player chat messages support markdown: **bold** or __bold__, *italic* or _italic_, ~underline~ and ~~strikethrough~~. Formatting is applied on your client only.")
    public static Boolean chatMarkdown = true;
    @Config(description = "Links in player chat messages can be clicked to open them.")
    public static Boolean linkifyUrls = true;
    @Config(description = "Pressing Enter while a command suggestion is highlighted applies it instead of sending the command.")
    public static Boolean enterSelectsHighlightedSuggestion = true;
    @Config(description = "Right clicking a text field clears it.")
    public static Boolean rmbClearsTextFields = true;
    @Config(description = "Bee Nests and Beehives show the amount of contained bees in their tooltip.")
    public static Boolean showBeeCountInTooltip = true;

    /**
     * Null-safe enabled check, as the hooks can run before the features are loaded
     */
    private static boolean isActive(Boolean option) {
        Feature feature = Feature.get(ClientUtility.class);
        return feature != null && feature.isEnabled() && option;
    }

    public static boolean isChatMarkdownEnabled() {
        return isActive(chatMarkdown);
    }

    public static boolean areUrlsLinkified() {
        return isActive(linkifyUrls);
    }

    public static boolean doesEnterSelectHighlightedSuggestion() {
        return isActive(enterSelectsHighlightedSuggestion);
    }

    public static boolean doesRmbClearTextFields() {
        return isActive(rmbClearsTextFields);
    }

    /**
     * Applies markdown and clickable links to a player chat message content. Returns the content itself if nothing changed.
     */
    public static Component formatChatMessage(Component content) {
        boolean markdown = isChatMarkdownEnabled();
        boolean links = areUrlsLinkified();
        if (!markdown && !links)
            return content;
        return ChatFormatter.format(content, markdown, links);
    }

    @SubscribeEvent
    public void onItemTooltip(ItemTooltipEvent event) {
        if (!this.isEnabled()
                || !showBeeCountInTooltip)
            return;
        List<BeehiveBlockEntity.Occupant> bees = event.getItemStack().get(DataComponents.BEES);
        if (bees == null)
            return;
        event.getToolTip().add(Component.translatable(InsaneSO.lang("bees_in_hive"), bees.size(), BeehiveBlockEntity.MAX_OCCUPANTS).withStyle(ChatFormatting.GRAY));
    }
}
