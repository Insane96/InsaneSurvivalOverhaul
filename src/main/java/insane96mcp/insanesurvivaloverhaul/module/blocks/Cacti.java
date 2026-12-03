package insane96mcp.insanesurvivaloverhaul.module.blocks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

@LoadFeature(module = ISOModules.BLOCKS, description = "Various changes to Cacti")
public class Cacti extends Feature {
    @Config(description = "Cacti no longer break when next to other blocks or lava, so they can be placed and can grow anywhere there's sand. Farms that rely on cacti breaking when growing next to a block no longer work. World generation is not affected.")
    public static Boolean stable = true;
    @Config(description = "Cacti no longer deal damage when touching their sides with a chestplate or when standing on them with boots")
    public static Boolean noDamageIfDressed = true;
    @Config(description = "Cacti no longer destroy items and experience orbs")
    public static Boolean itemSafe = true;

    //Height of the collision shape of cacti, entities stand at this height
    private static final double HEIGHT = 15d / 16d;

    /**
     * Only in actual levels, as in world generation (WorldGenRegion) cacti must still generate away from other blocks
     */
    public static boolean areStable(LevelReader level) {
        return level instanceof Level && Feature.isEnabled(Cacti.class) && stable;
    }

    /**
     * Returns true if the entity can't be hurt by the cactus at pos: items and experience orbs always are protected, other entities only if their armor protects them (boots when standing on it, chestplate when touching the sides)
     */
    public static boolean isProtected(Entity entity, BlockPos pos) {
        if (!Feature.isEnabled(Cacti.class))
            return false;
        if (entity instanceof ItemEntity || entity instanceof ExperienceOrb)
            return itemSafe;
        if (!noDamageIfDressed
                || !(entity instanceof LivingEntity livingEntity))
            return false;
        boolean isOnTop = entity.getY() >= pos.getY() + HEIGHT - 1.0E-5d;
        return !livingEntity.getItemBySlot(isOnTop ? EquipmentSlot.FEET : EquipmentSlot.CHEST).isEmpty();
    }
}
