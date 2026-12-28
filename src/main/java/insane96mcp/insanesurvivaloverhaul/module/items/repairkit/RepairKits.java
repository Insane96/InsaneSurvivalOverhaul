package insane96mcp.insanesurvivaloverhaul.module.items.repairkit;

import com.mojang.datafixers.util.Either;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.data.ObjTag;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

import javax.annotation.Nullable;
import java.util.List;

@LoadFeature(module = ISOModules.ITEMS, description = "Adds repair kits: crafted from a material, they let you repair items using that material in the crafting grid.")
public class RepairKits extends Feature {

    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<RepairKitRepairRecipe>> REPAIR_RECIPE_SERIALIZER =
            ISORegistries.RECIPE_SERIALIZERS.register("crafting_special_repair_kit", () -> new SimpleCraftingRecipeSerializer<>(RepairKitRepairRecipe::new));
    public static final DeferredHolder<Item, RepairKitItem> ITEM = ISORegistries.ITEMS.register("repair_kit", () -> new RepairKitItem(new Item.Properties().stacksTo(16)));
    public static final DeferredHolder<SoundEvent, SoundEvent> REPAIR_SOUND = ISORegistries.SOUND_EVENTS.register("repair_kit_repair", () -> SoundEvent.createVariableRangeEvent(InsaneSO.id("repair_kit_repair")));

    /**
     * A material the default crafting recipes (see ISORecipeProvider) produce a repair kit for: the binder crafted
     * together with it (an amethyst shard for metals, a flint for copper and non-metals), the crafting ingredient (any
     * item in it can craft the kit, e.g. any plank type for the "planks" kit), the item/tag the resulting kit is
     * valid for repairing with (e.g. any plank type repairs a wooden tool), the texture tint, and optional
     * per-material overrides of {@link #repairKitMaterialRatio}/{@link #maxRepair} (carried over from the 1.20.1
     * repair kits, whose recipe generator allowed the same overrides per material). Metals use NeoForge's common
     * convention tags so items from other mods (e.g. another mod's iron ingot) work too.
     */
    public record RepairKitMaterial(String name, Item binder, Either<Item, TagKey<Item>> ingredient, ObjTag<Item> material, int color,
                                     @Nullable Double materialRatio, @Nullable Double maxRepair) {
        public static RepairKitMaterial of(String name, Item binder, TagKey<Item> ingredient, TagKey<Item> material, int color) {
            return new RepairKitMaterial(name, binder, Either.right(ingredient), ObjTag.tagOf(material, BuiltInRegistries.ITEM), color, null, null);
        }

        public static RepairKitMaterial of(String name, Item binder, Item ingredient, int color) {
            return new RepairKitMaterial(name, binder, Either.left(ingredient), ObjTag.objOf(ingredient, BuiltInRegistries.ITEM), color, null, null);
        }
    }

    public static final List<RepairKitMaterial> DEFAULT_MATERIALS = List.of(
            RepairKitMaterial.of("iron_ingot", Items.AMETHYST_SHARD, Tags.Items.INGOTS_IRON, Tags.Items.INGOTS_IRON, 14211288),
            RepairKitMaterial.of("gold_ingot", Items.AMETHYST_SHARD, Tags.Items.INGOTS_GOLD, Tags.Items.INGOTS_GOLD, 16643423),
            RepairKitMaterial.of("diamond", Items.AMETHYST_SHARD, Tags.Items.GEMS_DIAMOND, Tags.Items.GEMS_DIAMOND, 10615784),
            RepairKitMaterial.of("netherite_ingot", Items.AMETHYST_SHARD, Tags.Items.INGOTS_NETHERITE, Tags.Items.INGOTS_NETHERITE, 4997443),
            RepairKitMaterial.of("copper_ingot", Items.FLINT, Tags.Items.INGOTS_COPPER, Tags.Items.INGOTS_COPPER, 13723717),
            RepairKitMaterial.of("chain", Items.AMETHYST_SHARD, Items.CHAIN, 10395294),
            RepairKitMaterial.of("planks", Items.FLINT, ItemTags.PLANKS, ItemTags.PLANKS, 12096607),
            //Flint is both the binder and the material, so this kit is crafted from a single Flint
            RepairKitMaterial.of("flint", Items.FLINT, Items.FLINT, 0x565656),
            //Disabled by the Disable Stone Tools pack
            RepairKitMaterial.of("stone", Items.FLINT, ItemTags.STONE_TOOL_MATERIALS, ItemTags.STONE_TOOL_MATERIALS, 0x8A8A8A),
            RepairKitMaterial.of("leather", Items.FLINT, Items.LEATHER, 0xA06540),
            RepairKitMaterial.of("string", Items.FLINT, Items.STRING, 0xD8D8D8),
            RepairKitMaterial.of("feather", Items.FLINT, Items.FEATHER, 0xF4F4F4),
            RepairKitMaterial.of("phantom_membrane", Items.FLINT, Items.PHANTOM_MEMBRANE, 0xD4C9B4),
            RepairKitMaterial.of("turtle_scute", Items.FLINT, Items.TURTLE_SCUTE, 0x47BF4A),
            RepairKitMaterial.of("armadillo_scute", Items.FLINT, Items.ARMADILLO_SCUTE, 0xAD716D),
            RepairKitMaterial.of("breeze_rod", Items.FLINT, Items.BREEZE_ROD, 0xA9B5E6),
            RepairKitMaterial.of("prismarine_shard", Items.FLINT, Items.PRISMARINE_SHARD, 0x5DA48F),
            RepairKitMaterial.of("prismarine_crystals", Items.FLINT, Items.PRISMARINE_CRYSTALS, 0xC4E3D6),
            RepairKitMaterial.of("blaze_powder", Items.FLINT, Items.BLAZE_POWDER, 0xF2A93B)
    );

    @Config(min = 0, description = "Default repair bonus multiplier applied to the durability a repair kit restores per material used. Each repair kit repairs based on the material it was crafted with, up to Max repair. Can be overridden by item component.")
    public static Double repairKitMaterialRatio = 1.2d;
    @Config(min = 0, max = 1, name = "Max repair", description = "Maximum repair percentage of an item that repair kits can reach. Can be overridden by item component.")
    public static Double maxRepair = 1d;

    public static ItemStack of(ObjTag<Item> material, int color) {
        return of(material, color, null, null);
    }

    /**
     * @param materialRatio override of {@link #repairKitMaterialRatio} for this specific kit, or null to use the (live-configurable) default
     * @param maxRepairOverride override of {@link #maxRepair} for this specific kit, or null to use the (live-configurable) default
     */
    public static ItemStack of(ObjTag<Item> material, int color, @Nullable Double materialRatio, @Nullable Double maxRepairOverride) {
        ItemStack stack = new ItemStack(ITEM.get());
        stack.set(ISORegistries.REPAIR_KIT_MATERIAL.get(), material.toSerializedString());
        stack.set(ISORegistries.REPAIR_KIT_COLOR.get(), color);
        if (materialRatio != null)
            stack.set(ISORegistries.REPAIR_KIT_AMOUNT.get(), materialRatio);
        if (maxRepairOverride != null)
            stack.set(ISORegistries.REPAIR_KIT_MAX_REPAIR.get(), maxRepairOverride);
        return stack;
    }

    /**
     * Plays a sound when an item is repaired with repair kits in a crafting grid. The event is fired before the
     * ingredients are consumed, so the grid still holds the kits. Kit crafting recipes don't trigger it as their
     * result (a repair kit) isn't damageable.
     */
    @SubscribeEvent
    public void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        Player player = event.getEntity();
        if (!this.isEnabled()
                || player.level().isClientSide()
                || !event.getCrafting().isDamageableItem())
            return;

        Container grid = event.getInventory();
        for (int i = 0; i < grid.getContainerSize(); i++) {
            if (grid.getItem(i).is(ITEM.get())) {
                player.level().playSound(null, player.getX(), player.getY(), player.getZ(), REPAIR_SOUND.get(), SoundSource.PLAYERS, 0.25f, 1f);
                return;
            }
        }
    }
}
