package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.MOBS, description = "Shulker bullets stop following their target and fall when the shulker that shot them dies")
public class ShulkerBulletsFall extends Feature {
    /**
     * Returns true only if the owner is dead, not if it's missing, as that's also the case for unloaded shulkers
     */
    public static boolean shouldFall(@Nullable Entity owner) {
        return owner instanceof LivingEntity livingOwner
                && livingOwner.isDeadOrDying()
                && Feature.isEnabled(ShulkerBulletsFall.class);
    }
}
