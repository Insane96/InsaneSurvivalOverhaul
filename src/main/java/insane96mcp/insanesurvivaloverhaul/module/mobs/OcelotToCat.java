package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.CatVariantTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Ocelot;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.AnimalTameEvent;

@LoadFeature(module = ISOModules.MOBS, enabledByDefault = false, description = "Ocelots transform into cats when tamed. Like pre ocelot-cat split.")
public class OcelotToCat extends Feature {
    @SubscribeEvent
    public void onAnimalTame(AnimalTameEvent event) {
        if (!this.isEnabled()
                || !(event.getAnimal() instanceof Ocelot ocelot)
                || ocelot.level().isClientSide)
            return;

        event.setCanceled(true);

        Cat cat = ocelot.convertTo(EntityType.CAT, true);
        if (cat == null)
            return;

        BuiltInRegistries.CAT_VARIANT.getRandomElementOf(CatVariantTags.DEFAULT_SPAWNS, cat.getRandom()).ifPresent(cat::setVariant);
        cat.tame(event.getTamer());

        ServerLevel level = (ServerLevel) cat.level();
        level.sendParticles(ParticleTypes.HEART, cat.getX(), cat.getY() + cat.getBbHeight() / 2d, cat.getZ(), 7, 0.3, 0.3, 0.3, 0.0);
        level.playSound(null, cat.blockPosition(), SoundEvents.CAT_PURR, SoundSource.NEUTRAL, 1f, 1f);
    }
}
