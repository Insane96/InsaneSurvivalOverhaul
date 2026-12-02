package insane96mcp.insanesurvivaloverhaul.mixin.accessor;

import net.minecraft.world.entity.ItemBasedSteering;
import net.minecraft.world.entity.monster.Strider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Strider.class)
public interface StriderAccessor {
    @Accessor
    ItemBasedSteering getSteering();
}
