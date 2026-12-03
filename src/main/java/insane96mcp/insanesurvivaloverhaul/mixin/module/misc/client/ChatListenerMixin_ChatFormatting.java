package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.chatformatting.ChatFormattingFeature;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.UUID;

@Mixin(ChatListener.class)
public class ChatListenerMixin_ChatFormatting {
    /**
     * Applies markdown and clickable links to the content of player chat messages. It's done after the chat trust level has been evaluated, so removing the markdown characters doesn't mark the message as modified by the server.
     */
    @WrapOperation(method = "showMessageToPlayer", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/ClientHooks;onClientPlayerChat(Lnet/minecraft/network/chat/ChatType$Bound;Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/PlayerChatMessage;Ljava/util/UUID;)Lnet/minecraft/network/chat/Component;", ordinal = 0))
    private Component insanesurvivaloverhaul$formatChatMessage(ChatType.Bound boundChatType, Component message, PlayerChatMessage chatMessage, UUID sender, Operation<Component> original, @Local(argsOnly = true) boolean onlyShowSecureChat) {
        //Same content vanilla decorates in handlePlayerChatMessage
        Component content = (onlyShowSecureChat ? chatMessage.removeUnsignedContent() : chatMessage).decoratedContent();
        Component formatted = ChatFormattingFeature.formatMessage(content);
        if (formatted != content)
            message = boundChatType.decorate(formatted);
        return original.call(boundChatType, message, chatMessage, sender);
    }
}
