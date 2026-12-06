package insane96mcp.insanesurvivaloverhaul.module.misc.beacon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/**
 * Renders the beam with the vanilla Beacon renderer, so mods changing it (e.g. Quark's Beacon Redirection) work on this Beacon too.
 */
public class ISOBeaconRenderer implements BlockEntityRenderer<ISOBeaconBlockEntity> {
    private final BeaconRenderer vanillaRenderer;

    public ISOBeaconRenderer(BlockEntityRendererProvider.Context context) {
        this.vanillaRenderer = new BeaconRenderer(context);
    }

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(BeaconFeature.BEACON_BLOCK_ENTITY.get(), ISOBeaconRenderer::new);
    }

    @Override
    public void render(ISOBeaconBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        this.vanillaRenderer.render(blockEntity.getVanillaBeacon(), partialTick, poseStack, bufferSource, packedLight, packedOverlay);
    }

    @Override
    public boolean shouldRenderOffScreen(ISOBeaconBlockEntity blockEntity) {
        return this.vanillaRenderer.shouldRenderOffScreen(blockEntity.getVanillaBeacon());
    }

    @Override
    public int getViewDistance() {
        return this.vanillaRenderer.getViewDistance();
    }

    @Override
    public boolean shouldRender(ISOBeaconBlockEntity blockEntity, Vec3 cameraPos) {
        return this.vanillaRenderer.shouldRender(blockEntity.getVanillaBeacon(), cameraPos);
    }

    @Override
    public AABB getRenderBoundingBox(ISOBeaconBlockEntity blockEntity) {
        return this.vanillaRenderer.getRenderBoundingBox(blockEntity.getVanillaBeacon());
    }
}
