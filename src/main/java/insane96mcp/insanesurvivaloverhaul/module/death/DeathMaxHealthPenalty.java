package insane96mcp.insanesurvivaloverhaul.module.death;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.Module;
import insane96mcp.insanesurvivaloverhaul.InsaneSO;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@LoadFeature(module = ISOModules.DEATH,
		description = "Makes players lose max health on death and adds a new item to gain them back.\nControlled via the insanesurvivaloverhaul:death_health_lost game rule.")
public class DeathMaxHealthPenalty extends Feature {
	public static final DeferredHolder<SoundEvent, SoundEvent> CRYSTAL_HEART_USE = ISORegistries.SOUND_EVENTS.register("crystal_heart_use", () -> SoundEvent.createVariableRangeEvent(InsaneSO.id("crystal_heart_use")));
	public static final GameRules.Key<GameRules.IntegerValue> RULE_DEATHHEALTHLOST = GameRules.register("insanesurvivaloverhaul:death_health_lost", GameRules.Category.PLAYER, GameRules.IntegerValue.create(2));
	public static final GameRules.Key<GameRules.IntegerValue> RULE_MAXHEALTHFROMCRYSTAL = GameRules.register("insanesurvivaloverhaul:max_health_from_crystal", GameRules.Category.PLAYER, GameRules.IntegerValue.create(30));
	public static final GameRules.Key<GameRules.IntegerValue> RULE_DEATHMINHEALTH = GameRules.register("insanesurvivaloverhaul:death_min_health", GameRules.Category.PLAYER, GameRules.IntegerValue.create(20));

	public static final DeferredHolder<Item, CrystalHeartItem> CRYSTAL_HEART = ISORegistries.ITEMS.register("crystal_heart", () -> new CrystalHeartItem(new Item.Properties().rarity(Rarity.RARE)));

	public static ResourceLocation DEATH_PENALTY_ID;

	@Override
	public void init(Module module, boolean enabledByDefault, boolean canBeDisabled) {
		super.init(module, enabledByDefault, canBeDisabled);
		DEATH_PENALTY_ID = this.createDataKey("death_penalty");	}

	/**
	 * Vanilla only copies the base values of the attributes to the new player, so without this the max health modifier
	 * is lost when respawning and when coming back from the End
	 */
	@SubscribeEvent
	public void onPlayerClone(PlayerEvent.Clone event) {
		if (!this.isEnabled())
			return;

		Player player = event.getEntity();
		AttributeInstance originalInstance = event.getOriginal().getAttribute(Attributes.MAX_HEALTH);
		AttributeInstance instance = player.getAttribute(Attributes.MAX_HEALTH);
		if (originalInstance == null || instance == null)
			return;
		AttributeModifier modifier = originalInstance.getModifier(DEATH_PENALTY_ID);
		double amount = modifier != null ? modifier.amount() : 0d;
		if (event.isWasDeath())
			amount = applyDeathPenalty(amount, player.level().getGameRules());
		if (amount == 0d)
			return;
		instance.addOrReplacePermanentModifier(new AttributeModifier(DEATH_PENALTY_ID, amount, AttributeModifier.Operation.ADD_VALUE));
		//Vanilla already set the health, but without the modifier
		player.setHealth(event.isWasDeath() ? player.getMaxHealth() : event.getOriginal().getHealth());
	}

	/**
	 * Returns the max health modifier amount after a death
	 */
	private static double applyDeathPenalty(double amount, GameRules gameRules) {
		int healthLost = gameRules.getInt(RULE_DEATHHEALTHLOST);
		if (healthLost <= 0)
			return amount;
		return Math.max(amount - healthLost, gameRules.getInt(RULE_DEATHMINHEALTH) - 20);
	}

	public static class CrystalHeartItem extends Item {

		public CrystalHeartItem(Properties properties) {
			super(properties);
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
			ItemStack stackInHand = player.getItemInHand(usedHand);
			if (level.isClientSide)
				return InteractionResultHolder.pass(stackInHand);

			int maxHealth = level.getGameRules().getInt(RULE_MAXHEALTHFROMCRYSTAL);
			AttributeInstance instance = player.getAttribute(Attributes.MAX_HEALTH);
			if (instance == null)
				return InteractionResultHolder.pass(stackInHand);
			AttributeModifier modifier = instance.getModifier(DEATH_PENALTY_ID);
			double modifierAmount = modifier != null ? modifier.amount() : 0d;
			int playerMaxHealth = (int) (20 + modifierAmount);
			if (playerMaxHealth >= maxHealth) {
				player.displayClientMessage(Component.translatable("insanesurvivaloverhaul.crystal_heart.max_health"), true);
				return InteractionResultHolder.pass(stackInHand);
			}
			instance.addOrReplacePermanentModifier(new AttributeModifier(DEATH_PENALTY_ID, modifierAmount + 2, AttributeModifier.Operation.ADD_VALUE));
			stackInHand.shrink(1);
			player.playSound(CRYSTAL_HEART_USE.get(), 1f, 0.5f);
			player.swing(usedHand);
			player.displayClientMessage(Component.translatable("insanesurvivaloverhaul.crystal_heart.use"), true);
			return InteractionResultHolder.consume(stackInHand);
		}
	}
}
