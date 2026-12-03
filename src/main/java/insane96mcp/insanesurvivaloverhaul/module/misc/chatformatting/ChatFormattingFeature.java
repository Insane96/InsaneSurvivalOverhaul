package insane96mcp.insanesurvivaloverhaul.module.misc.chatformatting;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, description = "Formats the player chat messages. Applied on your client only.")
public class ChatFormattingFeature extends Feature {
    @Config(description = "Player chat messages support markdown: **bold** or __bold__, *italic* or _italic_, ~underline~ and ~~strikethrough~~.")
    public static Boolean markdown = true;
    @Config(description = "Links in player chat messages can be clicked to open them.")
    public static Boolean clickableLinks = true;

    /**
     * Applies markdown and clickable links to a player chat message content. Returns the content itself if nothing changed.
     */
    public static Component formatMessage(Component content) {
        if (!isEnabled(ChatFormattingFeature.class)
                || (!markdown && !clickableLinks))
            return content;
        return ChatFormatter.format(content, markdown, clickableLinks);
    }
}
