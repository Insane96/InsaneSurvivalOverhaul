package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.level.Level;

@LoadFeature(module = ISOModules.MOBS, description = "Ghasts outside the Nether play their scream sound, unused in vanilla, instead of the ambient one")
public class GhastPanicOutsideNether extends Feature {
    public static boolean isPanicking(Ghast ghast) {
        return Feature.isEnabled(GhastPanicOutsideNether.class) && !ghast.level().dimension().equals(Level.NETHER);
    }
}
