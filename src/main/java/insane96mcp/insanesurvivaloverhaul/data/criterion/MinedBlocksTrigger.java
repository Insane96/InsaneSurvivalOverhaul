package insane96mcp.insanesurvivaloverhaul.data.criterion;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Triggered when a player mines a block: passes once the player's "Mined" statistics of all the {@code blocks} add up
 * to at least {@code count}.
 */
public class MinedBlocksTrigger extends SimpleCriterionTrigger<MinedBlocksTrigger.TriggerInstance> {

    @Override
    @NotNull
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    /**
     * Must be called after the "Mined" statistic of the block has been awarded
     */
    public void trigger(ServerPlayer player, BlockState state) {
        this.trigger(player, instance -> instance.matches(player, state));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, HolderSet<Block> blocks, int count) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
                RegistryCodecs.homogeneousList(Registries.BLOCK).fieldOf("blocks").forGetter(TriggerInstance::blocks),
                ExtraCodecs.POSITIVE_INT.fieldOf("count").forGetter(TriggerInstance::count)
        ).apply(instance, TriggerInstance::new));

        public boolean matches(ServerPlayer player, BlockState state) {
            if (!state.is(this.blocks))
                return false;
            int mined = 0;
            for (Holder<Block> block : this.blocks)
                mined += player.getStats().getValue(Stats.BLOCK_MINED, block.value());
            return mined >= this.count;
        }
    }
}
