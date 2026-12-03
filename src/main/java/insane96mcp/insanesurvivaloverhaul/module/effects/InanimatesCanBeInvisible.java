package insane96mcp.insanesurvivaloverhaul.module.effects;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.neoforged.fml.config.ModConfig;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.EFFECTS, description = "Non-living entities (minecarts, boats, items, ...) flagged as invisible are no longer rendered. Item Frames keep their own invisible behaviour.")
public class InanimatesCanBeInvisible extends Feature {
    /**
     * Returns true if the entity is a non-living entity flagged as invisible that the local player can't see
     */
    public static boolean isHiddenInanimate(Entity entity) {
        if (!isEnabled(InanimatesCanBeInvisible.class)
                || entity instanceof LivingEntity
                //Item Frames already handle the invisible flag by rendering only the item
                || entity instanceof ItemFrame
                || !entity.isInvisible())
            return false;
        Minecraft mc = Minecraft.getInstance();
        return mc.player == null || entity.isInvisibleTo(mc.player);
    }
}
