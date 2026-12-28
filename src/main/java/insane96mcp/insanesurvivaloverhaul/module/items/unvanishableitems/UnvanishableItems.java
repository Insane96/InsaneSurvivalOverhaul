package insane96mcp.insanesurvivaloverhaul.module.items.unvanishableitems;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.event.HurtItemStackEvent;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.ITEMS, description = "Items no longer break, will sit at one durability and can't be used. Items in the item tag `insanesurvivaloverhaul:not_unvanishable` are not affected and items in the item tag `insanesurvivaloverhaul:unvanishable` are always unvanishable.")
public class UnvanishableItems extends Feature {
	public static final DeferredHolder<SoundEvent, SoundEvent> BROKEN_ARMOR_UNEQUIP = ISORegistries.SOUND_EVENTS.register("broken_armor_unequip", () -> SoundEvent.createVariableRangeEvent(InsaneSO.id("broken_armor_unequip")));

	public static final String TOOL_DURABILITY_LANG = InsaneSO.lang("tool_durability");
	public static final String BROKEN_DURABILITY_LANG = InsaneSO.lang("broken_durability");
	public static final String BROKEN_ITEM_LANG = InsaneSO.lang("broken_item");
	public static final String HEAVILY_BROKEN_DURABILITY = InsaneSO.lang("heavily_broken_durability");
	public static final TagKey<Item> NOT_UNVANISHABLE = ISOItemTagsProvider.create("not_unvanishable");
	public static final TagKey<Item> UNVANISHABLE = ISOItemTagsProvider.create("unvanishable");
	public static final TagKey<Item> NO_DURABILITY_TOOLTIP = ISOItemTagsProvider.create("no_durability_tooltip");

	@Config(description = "If set to true only enchanted items will no longer break")
	public static Boolean enchantedItemsOnly = false;

	@Override
	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
		super.init(module, enabledByDefault, canBeDisabled);
	}

	public static boolean isUnvanishable(ItemStack stack) {
		if (stack.is(NOT_UNVANISHABLE))
			return false;
		else if (stack.is(UNVANISHABLE))
			return true;
        return !enchantedItemsOnly || stack.isEnchanted();
    }

	public static boolean isBroken(ItemStack stack) {
		return stack.isDamageableItem() && (isUnvanishable(stack) && stack.getDamageValue() >= stack.getMaxDamage() - 1);
	}

	@SubscribeEvent
	public void processAttackDamage(LivingIncomingDamageEvent event) {
		if (!this.isEnabled()
				|| !(event.getSource().getDirectEntity() instanceof Player player))
			return;

		ItemStack stack = player.getMainHandItem();

		if (stack.getMaxDamage() == 0)
			return;
		if (isBroken(stack)) {
            event.setCanceled(true);
            player.displayClientMessage(Component.translatable(BROKEN_ITEM_LANG), true);
        }
	}

	@SubscribeEvent
	public void onPlayerTick(PlayerTickEvent.Post event) {
		if (!this.isEnabled()
				|| event.getEntity().level().isClientSide
				|| (event.getEntity().tickCount + event.getEntity().getId()) % 10 != 0)
			return;

		for (ItemStack stack : event.getEntity().getArmorSlots()) {
			if (stack.isEmpty() || !isBroken(stack))
				continue;
			event.getEntity().level().playSound(null, event.getEntity(), BROKEN_ARMOR_UNEQUIP.get(), SoundSource.PLAYERS, 0.7f, 2f);
			EquipmentSlot equipmentSlot = event.getEntity().getEquipmentSlotForItem(stack);
			if (stack.getItem() instanceof Equipable) {
				event.getEntity().setItemSlot(equipmentSlot, ItemStack.EMPTY);
				if (!event.getEntity().addItem(stack))
					event.getEntity().drop(stack, true);
			}
		}
	}

	@SubscribeEvent
	public void processEfficiencyMultipliers(PlayerEvent.BreakSpeed event) {
		if (!this.isEnabled())
			return;

		Player player = event.getEntity();
		ItemStack stack = player.getMainHandItem();
		if (stack.getMaxDamage() == 0)
			return;
		if (isBroken(stack)){
			event.setCanceled(true);
			event.getEntity().displayClientMessage(Component.translatable(BROKEN_ITEM_LANG), true);
		}
	}

	/*@SubscribeEvent
	public void onEmptyRightClick(PlayerInteractEvent.RightClickEmpty event) {
		if (!this.isEnabled())
			return;

		ItemStack stack = event.getItemStack();
		if (stack.getMaxDamage() == 0)
			return;
		if (isBroken(stack)) {
			event.setCanceled(true);
			event.getEntity().displayClientMessage(Component.translatable(BROKEN_ITEM_LANG), true);
		}
	}*/

	@SubscribeEvent
	public void onItemRightClick(PlayerInteractEvent.RightClickItem event) {
		if (!this.isEnabled())
			return;

		ItemStack stack = event.getItemStack();
		if (stack.getMaxDamage() == 0)
			return;
		if (isBroken(stack)) {
			event.setCanceled(true);
			event.getEntity().displayClientMessage(Component.translatable(BROKEN_ITEM_LANG), true);
		}
	}

	/**
	 * Broken items can't be used on blocks (e.g. stripping logs, carving pumpkins), but the block can still be used as with an empty hand (e.g. opening chests)
	 */
	@SubscribeEvent
	public void onUseItemOnBlock(UseItemOnBlockEvent event) {
		if (!this.isEnabled()
				|| !isBroken(event.getItemStack()))
			return;

		event.cancelWithResult(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
	}

	@SubscribeEvent
	public void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
		if (!this.isEnabled())
			return;

		ItemStack stack = event.getItemStack();
		if (stack.getMaxDamage() == 0)
			return;
		if (isBroken(stack)) {
			event.setCanceled(true);
			event.getEntity().displayClientMessage(Component.translatable(BROKEN_ITEM_LANG), true);
		}
	}

	/**
	 * Body armor (e.g. Wolf and Horse Armor) doesn't break but stays on the mob
	 */
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public void processBodyArmorDamaging(HurtItemStackEvent event) {
		if (!this.isEnabled()
				|| !(event.getLivingEntity() instanceof Mob mob))
			return;

		ItemStack stack = event.getStack();
		if (stack != mob.getBodyArmorItem()
				|| !isUnvanishable(stack))
			return;
		if (isBroken(stack)) {
			event.setAmount(0);
			return;
		}
		if (event.getAmount() >= stack.getMaxDamage() - stack.getDamageValue() - 1) {
			stack.setDamageValue(stack.getMaxDamage() - 1);
			event.setAmount(0);
			mob.playSound(stack.getItem() instanceof AnimalArmorItem animalArmorItem ? animalArmorItem.getBreakingSound() : SoundEvents.ITEM_BREAK);
		}
	}

	/**
	 * Broken body armor (e.g. Wolf and Horse Armor) stays on the mob but no longer gives armor
	 */
	@SubscribeEvent
	public void onBodyArmorAttributes(ItemAttributeModifierEvent event) {
		if (!this.isEnabled()
				|| !(event.getItemStack().getItem() instanceof ArmorItem armorItem)
				|| armorItem.getEquipmentSlot() != EquipmentSlot.BODY
				|| !isBroken(event.getItemStack()))
			return;

		event.clearModifiers();
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public void processItemDamaging(HurtItemStackEvent event) {
		if (!this.isEnabled()
				|| !(event.getLivingEntity() instanceof Player player))
			return;

		ItemStack stack = event.getStack();
		if (!isUnvanishable(stack))
			return;
		if (isBroken(stack)) {
			event.setAmount(0);
			return;
		}
		if (event.getAmount() >= stack.getMaxDamage() - stack.getDamageValue() - 1) {
			event.getStack().setDamageValue(event.getStack().getMaxDamage() - 1);
			event.setAmount(0);
			EquipmentSlot equipmentSlot = getSlotHolding(player, stack);
			if (equipmentSlot == null)
				equipmentSlot = player.getEquipmentSlotForItem(stack);
			//Only broken equipment worn in its own slot (armor, Elytra, Shields in the offhand) is unequipped, never the main hand or the other hand's item
			else if (stack.getItem() instanceof Equipable
					&& equipmentSlot != EquipmentSlot.MAINHAND
					&& equipmentSlot == player.getEquipmentSlotForItem(stack)) {
				player.setItemSlot(equipmentSlot, ItemStack.EMPTY);
				if (!player.addItem(stack))
					player.drop(stack, true);
			}
			player.onEquippedItemBroken(stack.getItem(), equipmentSlot);
		}
	}

	/**
	 * Returns the equipment slot that holds this exact stack, or null if the stack is not equipped (e.g. it's in the inventory)
	 */
	@Nullable
	private static EquipmentSlot getSlotHolding(Player player, ItemStack stack) {
		for (EquipmentSlot slot : EquipmentSlot.values()) {
			if (player.getItemBySlot(slot) == stack)
				return slot;
		}
		return null;
	}
}