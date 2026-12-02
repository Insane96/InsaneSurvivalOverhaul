package insane96mcp.insanesurvivaloverhaul.module.misc.tweaks;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.neoforged.fml.config.ModConfig;

//Explicit name, as "Tweaks" in the client config is already used by ClientTweaks
@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.MISC, name = "Tweaks Client", canBeDisabled = false)
public class TweaksClient extends Feature {
    /**
     * Spawns a note particle coming out of the side of the note block
     */
    public static void addNoteParticle(BlockPos pos, Direction side, double color) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.options.particles().get() == ParticleStatus.MINIMAL)
            return;
        Particle particle = minecraft.particleEngine.createParticle(ParticleTypes.NOTE,
                pos.getX() + 0.5d + side.getStepX() * 0.7d,
                pos.getY() + 0.5d + side.getStepY() * 0.7d,
                pos.getZ() + 0.5d + side.getStepZ() * 0.7d,
                color, 0d, 0d);
        //Note particles always fly up, make them fly out of the side instead
        if (particle != null)
            particle.setParticleSpeed(side.getStepX() * 0.2d, side.getStepY() * 0.2d, side.getStepZ() * 0.2d);
    }
}
