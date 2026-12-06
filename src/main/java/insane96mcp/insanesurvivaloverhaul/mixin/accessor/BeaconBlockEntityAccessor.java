package insane96mcp.insanesurvivaloverhaul.mixin.accessor;

import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(BeaconBlockEntity.class)
public interface BeaconBlockEntityAccessor {
    @Accessor
    int getLevels();

    /**
     * The beam sections even if there's no pyramid, as {@link BeaconBlockEntity#getBeamSections()} is empty without it.
     */
    @Accessor("beamSections")
    List<BeaconBlockEntity.BeaconBeamSection> getAllBeamSections();
}
