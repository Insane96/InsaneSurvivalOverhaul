package insane96mcp.insanesurvivaloverhaul.module.items.lodestonecompassalignment;

import insane96mcp.insanelib.core.feature.ConfigType;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.config.ModConfig;

import javax.annotation.Nullable;

@ConfigType(ModConfig.Type.CLIENT)
@LoadFeature(module = ISOModules.ITEMS, canBeDisabled = false)
public class LodestoneCompassAlignmentClient extends Feature {
    /**
     * The Lodestone tracked by a Lodestone Compass in the player's main hand, or else in the offhand, if it's in the
     * player's dimension. Null if none or if the feature is disabled.
     */
    @Nullable
    public static BlockPos getHeldLodestoneCompassTarget(Player player) {
        if (!Feature.isEnabled(LodestoneCompassAlignment.class))
            return null;
        Level level = player.level();
        for (InteractionHand hand : InteractionHand.values()) {
            LodestoneTracker tracker = player.getItemInHand(hand).get(DataComponents.LODESTONE_TRACKER);
            // The server clears the target of tracked compasses when the Lodestone is gone, even if it's far away
            if (tracker == null || tracker.target().isEmpty())
                continue;
            GlobalPos target = tracker.target().get();
            if (target.dimension() != level.dimension())
                continue;
            BlockPos pos = target.pos();
            // Untracked compasses (e.g. from commands) keep the target even if the Lodestone is gone: check it at least when loaded
            if (!tracker.tracked() && level.isLoaded(pos) && !level.getBlockState(pos).is(Blocks.LODESTONE))
                continue;
            return pos;
        }
        return null;
    }
}
