package insane96mcp.insanesurvivaloverhaul.mixin.module.misc.client;

import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanesurvivaloverhaul.module.misc.discretenametags.DiscreteNameTags;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin_DiscreteNameTags {
	/**
	 * Switches name tag rendering to {@link Font.DisplayMode#NORMAL} when discrete name tags
	 * are enabled, making tags visible only when the player looks directly at the entity
	 * rather than through walls.
	 */
	@ModifyArg(method = "renderNameTag", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;drawInBatch(Lnet/minecraft/network/chat/Component;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/gui/Font$DisplayMode;II)I", ordinal = 0), index = 7)
    public Font.DisplayMode insanesurvivaloverhaul$modifyNameTagDisplayMode(Font.DisplayMode original, @Local(argsOnly = true) Entity entity) {
		if (!(entity instanceof Player))
			return original;
        return DiscreteNameTags.areActive() ? Font.DisplayMode.NORMAL : original;
    }
}
