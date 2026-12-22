package insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import insane96mcp.insanelib.core.feature.Feature;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

/**
 * A glowing Lodestone drops a Glowing Lodestone item instead of a Lodestone, so that it keeps glowing once placed again.
 * Works for every way of breaking it (players, explosions, ...) as the glow is only removed at the end of the tick.
 * <pre>
 * {
 *   "type": "insanesurvivaloverhaul:glowing_lodestone",
 *   "conditions": []
 * }
 * </pre>
 */
public class GlowingLodestoneLootModifier extends LootModifier {
    public static final MapCodec<GlowingLodestoneLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance)
            .apply(instance, GlowingLodestoneLootModifier::new));

    public GlowingLodestoneLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (state == null || origin == null || !state.is(Blocks.LODESTONE) || !Feature.isEnabled(GlowingLodestones.class)
                || !GlowingLodestones.isGlowing(context.getLevel(), BlockPos.containing(origin)))
            return generatedLoot;
        generatedLoot.replaceAll(stack -> stack.is(Items.LODESTONE)
                ? stack.transmuteCopy(GlowingLodestones.GLOW_BLOCK.item().get(), stack.getCount())
                : stack);
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return GlowingLodestones.LOOT_MODIFIER.get();
    }
}
