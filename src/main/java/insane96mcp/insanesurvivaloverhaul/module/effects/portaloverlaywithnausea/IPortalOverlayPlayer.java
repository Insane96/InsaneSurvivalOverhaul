package insane96mcp.insanesurvivaloverhaul.module.effects.portaloverlaywithnausea;

/**
 * Implemented by the LocalPlayer (via mixin) to track the Nether Portal overlay intensity separately from Nausea, as vanilla uses the same value for both
 */
public interface IPortalOverlayPlayer {
    float insanesurvivaloverhaul$getPortalOverlayIntensity(float partialTick);
}
