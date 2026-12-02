package insane96mcp.insanesurvivaloverhaul.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredHolder;

@LoadFeature(module = ISOModules.WORLD, description = "Adds the Sextant, an item that tells the biome you're in when used. If Item & Block Info Hud is installed, the biome is shown in the HUD just by carrying it.")
public class Sextant extends Feature {
    public static final DeferredHolder<Item, SextantItem> ITEM = ISORegistries.ITEMS.register("sextant", () -> new SextantItem(new Item.Properties()));

    public static class SextantItem extends Item {
        public SextantItem(Properties properties) {
            super(properties);
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!Feature.isEnabled(Sextant.class))
                return InteractionResultHolder.pass(stack);

            //Biomes are synced, so the client already knows the one the player is in
            if (level.isClientSide)
                level.getBiome(player.blockPosition()).unwrapKey().ifPresent(biome ->
                        player.displayClientMessage(Component.translatable(Util.makeDescriptionId("biome", biome.location())), true));
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }
    }
}
