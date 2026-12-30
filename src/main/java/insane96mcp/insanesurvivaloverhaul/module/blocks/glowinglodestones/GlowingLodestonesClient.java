package insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones;

import com.mojang.blaze3d.vertex.PoseStack;
import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

import javax.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.BLOCKS, canBeDisabled = false)
public class GlowingLodestonesClient extends Feature {
    // Orange-yellow, like Glow Berries
    private static final int RED = 255, GREEN = 175, BLUE = 40;

    // Glowing Lodestones rendered (i.e. loaded and in the view frustum, regardless of occlusion) this frame.
    // Read by the GUI layer to tell whether the player is looking at one, even through walls.
    private static final Set<BlockPos> VISIBLE_THIS_FRAME = new HashSet<>();

    /**
     * Renders the glowing Lodestones in the entity outline buffer, the same used by the Glowing effect, so they get
     * an outline visible through walls. AFTER_ENTITIES is right before the outline buffer is drawn.
     */
    @SubscribeEvent
    public void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES)
            return;
        VISIBLE_THIS_FRAME.clear();
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || !Feature.isEnabled(GlowingLodestones.class) || !event.getLevelRenderer().shouldShowEntityOutlines())
            return;

        OutlineBufferSource outlineBufferSource = mc.renderBuffers().outlineBufferSource();
        outlineBufferSource.setColor(RED, GREEN, BLUE, 255);
        // Only draws in the outline buffer, while the OutlineBufferSource would also draw the block itself again
        RenderType outlineRenderType = RenderType.outline(TextureAtlas.LOCATION_BLOCKS);
        MultiBufferSource outlineOnly = renderType -> outlineBufferSource.getBuffer(outlineRenderType);
        BlockState lodestone = Blocks.LODESTONE.defaultBlockState();
        PoseStack poseStack = event.getPoseStack();
        Vec3 cameraPos = event.getCamera().getPosition();

        ChunkPos cameraChunk = new ChunkPos(event.getCamera().getBlockPosition());
        int radius = mc.options.getEffectiveRenderDistance();
        for (int x = cameraChunk.x - radius; x <= cameraChunk.x + radius; x++) {
            for (int z = cameraChunk.z - radius; z <= cameraChunk.z + radius; z++) {
                LevelChunk chunk = level.getChunkSource().getChunk(x, z, ChunkStatus.FULL, false);
                if (chunk == null)
                    continue;
                Set<BlockPos> glowing = chunk.getExistingDataOrNull(GlowingLodestones.GLOWING_LODESTONES);
                if (glowing == null)
                    continue;
                for (BlockPos pos : glowing) {
                    if (!chunk.getBlockState(pos).is(Blocks.LODESTONE) || !event.getFrustum().isVisible(new AABB(pos)))
                        continue;
                    poseStack.pushPose();
                    poseStack.translate(pos.getX() - cameraPos.x, pos.getY() - cameraPos.y, pos.getZ() - cameraPos.z);
                    mc.getBlockRenderer().renderSingleBlock(lodestone, poseStack, outlineOnly, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                    poseStack.popPose();
                    VISIBLE_THIS_FRAME.add(pos);
                }
            }
        }
        // Vanilla only processes the outline effect if there's a glowing entity on screen
        if (!VISIBLE_THIS_FRAME.isEmpty())
            event.getLevelRenderer().requestOutlineEffect();
    }

    /**
     * The glowing Lodestone closest to the crosshair (smallest angle between the view vector and the direction
     * to its center), among those within {@link GlowingLodestones#lookAngle} degrees or whose AABB the view
     * ray crosses directly (so close blocks still count when looking at their edges). Works through walls
     * since it's not a real clip against level collision. Null if none or if the feature is disabled.
     */
    @Nullable
    public static BlockPos getLookedAtGlowingLodestone(Player player, float partialTick) {
        if (VISIBLE_THIS_FRAME.isEmpty())
            return null;

        Vec3 eye = player.getEyePosition(partialTick);
        Vec3 look = player.getViewVector(partialTick);
        Vec3 end = eye.add(look.scale(256));
        double minCos = Math.cos(Math.toRadians(GlowingLodestones.lookAngle));

        BlockPos closest = null;
        double bestCos = -1;
        for (BlockPos pos : VISIBLE_THIS_FRAME) {
            double cos = pos.getCenter().subtract(eye).normalize().dot(look);
            if (cos < minCos && new AABB(pos).clip(eye, end).isEmpty())
                continue;
            if (cos > bestCos) {
                bestCos = cos;
                closest = pos;
            }
        }
        return closest;
    }
}
