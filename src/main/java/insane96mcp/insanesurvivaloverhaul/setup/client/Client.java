package insane96mcp.insanesurvivaloverhaul.setup.client;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.combat.CriticalRework;
import insane96mcp.insanesurvivaloverhaul.module.combat.PiercingDamage;
import insane96mcp.insanesurvivaloverhaul.module.combat.bows.Bows;
import insane96mcp.insanesurvivaloverhaul.module.combat.bows.ShortbowItem;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingFeature;
import insane96mcp.insanesurvivaloverhaul.module.combat.fletching.FletchingScreen;
import insane96mcp.insanesurvivaloverhaul.module.death.DeathMaxHealthPenalty;
import insane96mcp.insanesurvivaloverhaul.module.farming.bonemeal.BoneMeal;
import insane96mcp.insanesurvivaloverhaul.module.farming.crops.Crops;
import insane96mcp.insanesurvivaloverhaul.module.hungerhealth.fooddrinks.FoodDrinks;
import insane96mcp.insanesurvivaloverhaul.module.items.CopperEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.flintequipment.FlintEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.flintequipment.FlintShieldIntegration;
import insane96mcp.insanesurvivaloverhaul.setup.ModIds;
import insane96mcp.insanesurvivaloverhaul.module.items.dagger.DaggerEquipment;
import insane96mcp.insanesurvivaloverhaul.module.items.explosivebarrel.ExplosiveBarrel;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.ClientPouchTooltip;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.Pouch;
import insane96mcp.insanesurvivaloverhaul.module.items.pouch.PouchTooltip;
import insane96mcp.insanesurvivaloverhaul.module.items.repairkit.RepairKits;
import insane96mcp.insanesurvivaloverhaul.module.mining.beegoreveins.BigOreVeins;
import insane96mcp.insanesurvivaloverhaul.module.mining.miningcharge.MiningCharge;
import insane96mcp.insanesurvivaloverhaul.module.misc.beacon.BeaconFeature;
import insane96mcp.insanesurvivaloverhaul.module.misc.beacon.ISOBeaconScreen;
import insane96mcp.insanesurvivaloverhaul.module.blocks.glowinglodestones.GlowingLodestones;
import insane96mcp.insanesurvivaloverhaul.module.mobs.spawning.Spawning;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Minecarts;
import insane96mcp.insanesurvivaloverhaul.module.respawn.echopillar.EchoPillar;
import insane96mcp.insanesurvivaloverhaul.module.sleep.Cloth;
import insane96mcp.insanesurvivaloverhaul.module.world.CyanFlower;
import insane96mcp.insanesurvivaloverhaul.module.world.Sextant;
import insane96mcp.insanesurvivaloverhaul.module.world.coalfire.CoalFire;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.common.util.AttributeUtil;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.ArrayList;
import java.util.List;

import static insane96mcp.insanelib.util.CreativeTabsUtils.*;

public class Client {

    public static void onBuildCreativeModeTabContents(final BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            if (Feature.isEnabled(Spawning.class)) {
                addAfter(event, Items.SOUL_TORCH, Spawning.ECHO_LANTERN.item());
            }
            if (Feature.isEnabled(EchoPillar.class)) {
                addBefore(event, Items.RESPAWN_ANCHOR, EchoPillar.ECHO_PILLAR.item());
            }
            if (Feature.isEnabled(BeaconFeature.class)) {
                addAfter(event, Items.BEACON, BeaconFeature.BEACON.item());
                remove(event, Items.BEACON);
            }
            if (Feature.isEnabled(GlowingLodestones.class)) {
                addAfter(event, Items.LODESTONE, GlowingLodestones.GLOW_BLOCK.item());
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            if (Feature.isEnabled(CopperEquipment.class)) {
                addAfter(event, Items.WOODEN_HOE, CopperEquipment.HOE);
                addAfter(event, Items.WOODEN_HOE, CopperEquipment.AXE);
                addAfter(event, Items.WOODEN_HOE, CopperEquipment.PICKAXE);
                addAfter(event, Items.WOODEN_HOE, CopperEquipment.SHOVEL);
            }
            if (Feature.isEnabled(FlintEquipment.class)) {
                addAfter(event, Items.WOODEN_HOE, FlintEquipment.HOE);
                addAfter(event, Items.WOODEN_HOE, FlintEquipment.AXE);
                addAfter(event, Items.WOODEN_HOE, FlintEquipment.PICKAXE);
                addAfter(event, Items.WOODEN_HOE, FlintEquipment.SHOVEL);
            }
            if (Feature.isEnabled(CoalFire.class)) {
                addBefore(event, Items.FLINT_AND_STEEL, CoalFire.FIRESTARTER);
            }
            if (Feature.isEnabled(Minecarts.class)) {
                addAfter(event, Items.RAIL, Minecarts.GOLDEN_POWERED_RAIL.item());
                addAfter(event, Items.RAIL, Minecarts.COPPER_POWERED_RAIL.item());
                remove(event, Items.POWERED_RAIL);
            }
            if (Feature.isEnabled(Pouch.class)) {
                addAfter(event, Items.LEAD, Pouch.ITEM);
            }
            if (Feature.isEnabled(Sextant.class)) {
                addAfter(event, Items.CLOCK, Sextant.ITEM);
            }
            if (Feature.isEnabled(RepairKits.class) && Minecraft.getInstance().level != null) {
                // Discover every crafted repair kit variant (any material, from any recipe - including ones
                // added by other data packs) instead of hardcoding a material list, mirroring 1.20.1's approach.
                List<ItemStack> variants = new ArrayList<>();
                for (RecipeHolder<?> recipeHolder : Minecraft.getInstance().level.getRecipeManager().getRecipes()) {
                    ItemStack stack = recipeHolder.value().getResultItem(event.getParameters().holders());
                    if (stack.is(RepairKits.ITEM.get()))
                        variants.add(stack);
                }
                // Every variant is inserted right after Shears, so add them back to front to end up in the
                // intended order (each insertAfter's target must already exist in the tab, and our
                // component-bearing stacks never match each other, only the plain Shears anchor).
                for (int i = variants.size() - 1; i >= 0; i--) {
                    addAfter(event, Items.SHEARS, variants.get(i));
                }
            }
            if (Feature.isEnabled(Cloth.class)
                    && !event.getParameters().enabledFeatures().contains(FeatureFlags.BUNDLE))
                addAfter(event, Items.LEAD, Items.BUNDLE);
            if (Feature.isEnabled(DeathMaxHealthPenalty.class)) {
                addAfter(event, Items.ELYTRA, DeathMaxHealthPenalty.CRYSTAL_HEART);
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            if (Feature.isEnabled(CopperEquipment.class)) {
                addAfter(event, Items.WOODEN_SWORD, CopperEquipment.SWORD);
                addAfter(event, Items.WOODEN_AXE, CopperEquipment.AXE);
                addAfter(event, Items.LEATHER_BOOTS, CopperEquipment.BOOTS);
                addAfter(event, Items.LEATHER_BOOTS, CopperEquipment.LEGGINGS);
                addAfter(event, Items.LEATHER_BOOTS, CopperEquipment.CHESTPLATE);
                addAfter(event, Items.LEATHER_BOOTS, CopperEquipment.HELMET);
            }
            if (Feature.isEnabled(FlintEquipment.class)) {
                addAfter(event, Items.WOODEN_SWORD, FlintEquipment.SWORD);
                addAfter(event, Items.WOODEN_AXE, FlintEquipment.AXE);
                if (ModList.get().isLoaded(ModIds.SHIELDS_PLUS))
                    FlintShieldIntegration.addToCreativeTab(event);
            }
            if (Feature.isEnabled(DaggerEquipment.class)) {
                addAfter(event, Items.NETHERITE_SWORD, DaggerEquipment.WOODEN_DAGGER);
                addAfter(event, DaggerEquipment.WOODEN_DAGGER.get(), DaggerEquipment.STONE_DAGGER);
                addAfter(event, DaggerEquipment.STONE_DAGGER.get(), DaggerEquipment.IRON_DAGGER);
                addAfter(event, DaggerEquipment.IRON_DAGGER.get(), DaggerEquipment.GOLDEN_DAGGER);
                addAfter(event, DaggerEquipment.GOLDEN_DAGGER.get(), DaggerEquipment.DIAMOND_DAGGER);
                addAfter(event, DaggerEquipment.DIAMOND_DAGGER.get(), DaggerEquipment.NETHERITE_DAGGER);
                addAfter(event, DaggerEquipment.STONE_DAGGER.get(), DaggerEquipment.COPPER_DAGGER);
                addAfter(event, DaggerEquipment.WOODEN_DAGGER.get(), DaggerEquipment.FLINT_DAGGER);
            }
            if (Feature.isEnabled(Bows.class)) {
                addAfter(event, Items.BOW, Bows.SHORTBOW);
            }
            if (Feature.isEnabled(FletchingFeature.class)) {
                addAfter(event, Items.ARROW, FletchingFeature.QUARTZ_ARROW_ITEM);
                addAfter(event, FletchingFeature.QUARTZ_ARROW_ITEM.get(), FletchingFeature.DIAMOND_ARROW_ITEM);
                addAfter(event, FletchingFeature.DIAMOND_ARROW_ITEM.get(), FletchingFeature.EXPLOSIVE_ARROW_ITEM);
                addAfter(event, FletchingFeature.EXPLOSIVE_ARROW_ITEM.get(), FletchingFeature.TORCH_ARROW_ITEM);
                addAfter(event, FletchingFeature.TORCH_ARROW_ITEM.get(), FletchingFeature.ICE_ARROW_ITEM);
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            if (Feature.isEnabled(CoalFire.class)) {
                addAfter(event, Items.COAL_BLOCK, CoalFire.BURNT_LOG.item());
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            if (Feature.isEnabled(MiningCharge.class)) {
                addAfter(event, Items.TNT, MiningCharge.BLOCK.item());
            }
            if (Feature.isEnabled(ExplosiveBarrel.class)) {
                addAfter(event, Items.TNT, ExplosiveBarrel.BLOCK.item());
            }
            if (Feature.isEnabled(Minecarts.class)) {
                addAfter(event, Items.RAIL, Minecarts.GOLDEN_POWERED_RAIL.item());
                addAfter(event, Items.RAIL, Minecarts.COPPER_POWERED_RAIL.item());
                remove(event, Items.POWERED_RAIL);
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            if (Feature.isEnabled(Crops.class)) {
                addAfter(event, Items.POPPY, Crops.SOLANUM_NEOROSSII.item());
                addAfter(event, Items.WHEAT_SEEDS, Crops.CARROT_SEEDS);
                addAfter(event, Items.BEETROOT_SEEDS, Crops.ROOTED_POTATO);
            }
            if (Feature.isEnabled(BoneMeal.class)) {
                addAfter(event, Items.FARMLAND, BoneMeal.RICH_FARMLAND.item());
            }
            if (Feature.isEnabled(CyanFlower.class)) {
                addAfter(event, Items.POPPY, CyanFlower.FLOWER.item());
            }
            if (Feature.isEnabled(BigOreVeins.class)) {
                addAfter(event, Items.IRON_ORE, BigOreVeins.IRON_ORE_ROCK.item());
                addAfter(event, Items.GOLD_ORE, BigOreVeins.GOLD_ORE_ROCK.item());
                addAfter(event, Items.COPPER_ORE, BigOreVeins.COPPER_ORE_ROCK.item());
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            if (Feature.isEnabled(FoodDrinks.class)) {
                addAfter(event, Items.MUSHROOM_STEW, FoodDrinks.FUNGI_STEW);
                addAfter(event, Items.COOKIE, FoodDrinks.OVER_EASY_EGG);
                addBefore(event, Items.PUMPKIN_PIE, FoodDrinks.PUMPKIN_PULP);
                addAfter(event, Items.PUMPKIN_PIE, FoodDrinks.APPLE_PIE);
                addAfter(event, Items.COOKED_COD, FoodDrinks.COD_CHOWDER);
                addAfter(event, Items.COOKED_COD, FoodDrinks.PUFFERFISH_CHOWDER);
            }
        }
        else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            if (Feature.isEnabled(Cloth.class)) {
                addBefore(event, Items.LEATHER, Cloth.ITEM);
            }
            if (Feature.isEnabled(CopperEquipment.class)) {
                addAfter(event, Items.GOLD_NUGGET, CopperEquipment.NUGGET);
            }
        }
    }

    /**
     * Removes Golden Carrots from the Food &amp; Drinks tab when they're not edible (e.g. Food Changes data pack). They're
     * still in the Ingredients tab, so the {@code insanelib:creative_removal} item tag can't be used.
     * Must be registered at {@code EventPriority.LOWEST}, as other mods crash if they add items next to a missing one.
     */
    public static void removeInedibleGoldenCarrots(final BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS
                && !Items.GOLDEN_CARROT.components().has(DataComponents.FOOD))
            remove(event, Items.GOLDEN_CARROT);
    }

    public static void init(FMLClientSetupEvent event) {
        /*event.enqueueWork(() ->
                ItemProperties.register(Altimeter.ITEM, InsaneSO.location("y"), (stack, clientLevel, livingEntity, entityId) -> {
                    if (livingEntity == null)
                        return 96f;
                    return (float) livingEntity.getY();
                }));*/
        event.enqueueWork(() -> {
            ItemProperties.register(Bows.SHORTBOW.get(), ResourceLocation.parse("pull"), (stack, clientLevel, livingEntity, seed) -> {
                if (livingEntity == null
                        || livingEntity.getUseItem() != stack)
                    return 0.0F;
                else
                    return (float) (stack.getUseDuration(livingEntity) - livingEntity.getUseItemRemainingTicks()) / (float) ShortbowItem.getFullChargeTicks();
            });
            ItemProperties.register(Bows.SHORTBOW.get(), ResourceLocation.parse("pulling"),
                    (stack, clientLevel, livingEntity, seed)
                            -> livingEntity != null && livingEntity.isUsingItem() && livingEntity.getUseItem() == stack ? 1.0F : 0.0F);
        });
    }

    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(FletchingFeature.FLETCHING_MENU_TYPE.get(), FletchingScreen::new);
        event.register(BeaconFeature.BEACON_MENU_TYPE.get(), ISOBeaconScreen::new);
    }

    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        //The vanilla TNT renderer renders the primed entity's block state, which holds the Mining Charge facing
        event.registerEntityRenderer(MiningCharge.PRIMED_MINING_CHARGE.get(), TntRenderer::new);
    }

    public static void registerTooltips(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(PouchTooltip.class, ClientPouchTooltip::new);
    }

    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        // The alpha byte of the returned color is used as-is for the quad's render alpha (see
        // ItemRenderer#renderQuadList), so it must be forced fully opaque or the item renders invisible.
        event.register((stack, tintIndex) -> 0xFF000000 | stack.getOrDefault(ISORegistries.REPAIR_KIT_COLOR.get(), 0xFFFFFF), RepairKits.ITEM.get());
    }

    public static void onGatherSkippedAttributeTooltips(GatherSkippedAttributeTooltipsEvent event) {
        if (isUnchangedFromDefault(event, CriticalRework.CHANCE_ATTRIBUTE)) {
            event.skipId(CriticalRework.BASE_CHANCE_ATTRIBUTE_ID);
            // Critical Damage is meaningless without any Critical Chance, so hide it too regardless of its own value.
            event.skipId(CriticalRework.BASE_DAMAGE_ATTRIBUTE_ID);
        }
        if (isUnchangedFromDefault(event, PiercingDamage.PIERCING_DAMAGE))
            event.skipId(PiercingDamage.BASE_PIERCING_DAMAGE_ID);
    }

    /**
     * Checks whether the item's and enchantments' bonuses for {@code attribute} merge into the same value
     * as the attribute's own default (i.e. nothing is actually being changed).
     */
    private static boolean isUnchangedFromDefault(GatherSkippedAttributeTooltipsEvent event, Holder<Attribute> attribute) {
        double defaultValue = attribute.value().getDefaultValue();
        double amt = defaultValue;
        for (AttributeModifier modifier : AttributeUtil.getSortedModifiers(event.getStack(), EquipmentSlotGroup.MAINHAND).get(attribute)) {
            switch (modifier.operation()) {
                case ADD_VALUE -> amt += modifier.amount();
                case ADD_MULTIPLIED_BASE -> amt += modifier.amount() * defaultValue;
                case ADD_MULTIPLIED_TOTAL -> amt *= 1 + modifier.amount();
            }
        }
        return amt == defaultValue;
    }
}
