package insane96mcp.insanesurvivaloverhaul.module.items.woodentoolsgone;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

import java.util.ArrayList;
import java.util.List;

import static insane96mcp.insanesurvivaloverhaul.InsaneSO.LOGGER;

@LoadFeature(module = ISOModules.ITEMS, description = "Wooden tools held by mobs are replaced with flint ones.")
public class WoodenToolsGone extends Feature {

    @Config
    public static List<String> itemsToReplace = List.of("minecraft:wooden_axe, insanesurvivaloverhaul:flint_axe", "minecraft:wooden_pickaxe, insanesurvivaloverhaul:flint_pickaxe", "minecraft:wooden_shovel, insanesurvivaloverhaul:flint_shovel", "minecraft:wooden_hoe, insanesurvivaloverhaul:flint_hoe", "minecraft:wooden_sword, insanesurvivaloverhaul:flint_sword", "insanesurvivaloverhaul:wooden_dagger, insanesurvivaloverhaul:flint_dagger");
    private static final ArrayList<ToReplace> itemsToReplaceList = new ArrayList<>();

    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        itemsToReplaceList.clear();
        for (String entry : itemsToReplace) {
            String[] split = entry.trim().split("\\s*,\\s*");
            if (split.length < 2) {
                LOGGER.warn("Invalid entry for Wooden Tools Gone, expected 'item_to_replace, new_item[, keep_components]': {}", entry);
                continue;
            }
            ResourceLocation itemToReplaceId = ResourceLocation.tryParse(split[0]);
            if (itemToReplaceId == null) {
                LOGGER.warn("Unable to parse item ID for Wooden Tools Gone: {}", split[0]);
                continue;
            }
            Item itemToReplace = BuiltInRegistries.ITEM.get(itemToReplaceId);
            if (itemToReplace == Items.AIR && !split[0].equals("minecraft:air")) {
                LOGGER.warn("Non-existent item ID for Wooden Tools Gone: {}", split[0]);
                continue;
            }

            ResourceLocation newItemId = ResourceLocation.tryParse(split[1]);
            if (newItemId == null) {
                LOGGER.warn("Unable to parse item ID for Wooden Tools Gone: {}", split[1]);
                continue;
            }
            Item newItem = BuiltInRegistries.ITEM.get(newItemId);
            if (newItem == Items.AIR && !split[1].equals("minecraft:air")) {
                LOGGER.warn("Non-existent item ID for Wooden Tools Gone: {}", split[1]);
                continue;
            }
            if (newItem == itemToReplace) {
                LOGGER.warn("Same items for Wooden Tools Gone: {}, {}", split[0], split[1]);
                continue;
            }
            boolean keepComponents = true;
            if (split.length > 2)
                keepComponents = Boolean.parseBoolean(split[2]);
            itemsToReplaceList.add(new ToReplace(itemToReplace, newItem, keepComponents));
        }
    }

    //Lowest priority to run after what equips mobs when they join the level (e.g. Mobs Properties Randomness, that runs at low priority by default)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!this.isEnabled()
                || !(event.getEntity() instanceof LivingEntity livingEntity))
            return;

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stackInSlot = livingEntity.getItemBySlot(slot);
            for (ToReplace entry : itemsToReplaceList) {
                if (stackInSlot.is(entry.toReplace())) {
                    ItemStack newStack = entry.keepComponents() ? stackInSlot.transmuteCopy(entry.newItem()) : new ItemStack(entry.newItem(), stackInSlot.getCount());
                    livingEntity.setItemSlot(slot, newStack);
                    break;
                }
            }
        }
    }

    record ToReplace(Item toReplace, Item newItem, boolean keepComponents) {}
}