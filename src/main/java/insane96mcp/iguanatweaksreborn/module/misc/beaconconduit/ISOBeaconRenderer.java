package insane96mcp.iguanatweaksreborn.module.misc.beaconconduit;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

/**
 * Renders the beam with the vanilla Beacon renderer, so mods changing it (e.g. Quark's Beacon Redirection) work on this Beacon too.
 */
public class ISOBeaconRenderer implements BlockEntityRenderer<ISOBeaconBlockEntity> {
    private final BeaconRenderer vanillaRenderer;

    public ISOBeaconRenderer(BlockEntityRendererProvider.Context pContext) {
        this.vanillaRenderer = new BeaconRenderer(pContext);
    }

    public void render(ISOBeaconBlockEntity pBlockEntity, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        this.vanillaRenderer.render(pBlockEntity.getVanillaBeacon(), pPartialTick, pPoseStack, pBuffer, pPackedLight, pPackedOverlay);
    }

    public boolean shouldRenderOffScreen(ISOBeaconBlockEntity pBlockEntity) {
        return this.vanillaRenderer.shouldRenderOffScreen(pBlockEntity.getVanillaBeacon());
    }

    public int getViewDistance() {
        return this.vanillaRenderer.getViewDistance();
    }
}
