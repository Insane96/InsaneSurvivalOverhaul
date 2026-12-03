package insane96mcp.insanesurvivaloverhaul.module.mobs;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@LoadFeature(module = ISOModules.MOBS, description = "Mobs in the `insanesurvivaloverhaul:passive_regen` entity type tag slowly regenerate health")
public class PassiveRegen extends Feature {
    public static final TagKey<EntityType<?>> PASSIVE_REGEN = TagKey.create(Registries.ENTITY_TYPE, InsaneSO.id("passive_regen"));

    //TODO JsonFeature
    @Config(min = 1, description = "1 in X chance each tick to regain 1 health")
    public static Integer chance = 200;

    @SubscribeEvent
    public void onLivingTick(EntityTickEvent.Pre event) {
        if (!this.isEnabled()
                || !event.getEntity().getType().is(PASSIVE_REGEN)
                || !(event.getEntity() instanceof LivingEntity livingEntity))
            return;

        if (livingEntity.getRandom().nextInt(chance) == 0)
            livingEntity.heal(1f);
    }
}
