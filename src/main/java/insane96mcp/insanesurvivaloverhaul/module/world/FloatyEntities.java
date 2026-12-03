package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@LoadFeature(module = ISOModules.WORLD, name = "[EXPERIMENTAL] Floaty entities", enabledByDefault = false, description = "Entities will float in water")
public class FloatyEntities extends Feature {
    @SubscribeEvent
    public void onEntityTick(EntityTickEvent.Pre event) {
        if (!this.isEnabled()
                || event.getEntity() instanceof WaterAnimal
                || event.getEntity().getFluidTypeHeight(NeoForgeMod.WATER_TYPE.value()) < event.getEntity().getBbHeight() / 3f
                || (event.getEntity() instanceof Player player && player.getAbilities().flying))
            return;
        Vec3 deltaMovement = event.getEntity().getDeltaMovement();
        event.getEntity().setDeltaMovement(deltaMovement.x, deltaMovement.y + /*(double)(deltaMovement.y < (double)0.06F ? 5.0E-4F : 0.0F)*/0.035, deltaMovement.z);
    }
}
