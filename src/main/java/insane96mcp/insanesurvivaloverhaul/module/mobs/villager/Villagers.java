package insane96mcp.insanesurvivaloverhaul.module.mobs.villager;

import com.mojang.serialization.Codec;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.core.feature.config.MinMaxConfig;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.living.LivingConversionEvent;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import javax.annotation.Nullable;
import java.util.List;

@LoadFeature(module = ISOModules.MOBS, description = "Villagers can only be obtained by curing zombie villagers: no breeding, no nitwits, conversion to zombie villager on every difficulty, zombie villagers without a profession, cure with the items in the `insanesurvivaloverhaul:zombie_villager_cure_items` item tag, convalescence after the cure, prices that only rise (demand and mistreatment, no discounts), restock only after sleeping in a bed, emeralds from advancements that give experience. Requires the villagers overhaul data pack (VillagersCommon).")
public class Villagers extends Feature {
    public static final TagKey<Item> CURE_ITEMS = ISOItemTagsProvider.create("zombie_villager_cure_items");
    /**
     * Set on cured villagers: no trading, no work and no restock until they wake up in a bed.
     */
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> CONVALESCENT =
            ISORegistries.ATTACHMENT_TYPES.register("convalescent", () -> AttachmentType.builder(() -> false)
                    .serialize(Codec.BOOL, convalescent -> convalescent)
                    .build());

    @Config(description = "If true, villagers killed by zombies always turn into zombie villagers, whatever the difficulty.")
    public static Boolean alwaysConvertZombie = true;
    @Config(description = "If true, villagers killed by zombies lose their profession, level, trades and trading experience, so once cured they can take a new job.")
    public static Boolean zombieKillsRemoveProfession = true;
    @Config(description = "If true, zombie villagers spawn without a profession (vanilla picks a random one), so cured ones are unemployed and can take any job.")
    public static Boolean unemployedZombieVillagers = true;
    @Config(min = 1, description = "Ticks it takes to cure a zombie villager. Vanilla is 3600-6000.")
    public static MinMaxConfig cureDuration = new MinMaxConfig(3600, 6000);
    @Config(description = "If true, cured nitwits become unemployed villagers that can take a job.")
    public static Boolean noNitwits = true;
    @Config(description = "If true, cured zombie villagers are convalescent until they wake up in a bed during the day (being woken up at night doesn't count): they don't trade, work or restock.")
    public static Boolean convalescence = true;
    @Config(description = "If true, zombie villagers placed by structures (e.g. abandoned villages) get infinite Fire Resistance, so they don't burn before being found.")
    public static Boolean fireResistantStructureZombieVillagers = true;
    @Config(min = 0d, max = 1d, description = "When a trade's demand is above 0 and goes down at a restock, the decrease is multiplied by this value, so expensive trades go back to the base price more slowly. 1 is vanilla.")
    public static Double positiveDemandDecayMultiplier = 0.6d;
    @Config(min = -1d, description = "A trade's demand can't go below -(this value × max uses), so an unused trade doesn't need many restocks to get more expensive again. 0 keeps the demand at 0 or above, 1 lets it go down to -max uses. Negative values disable the limit (vanilla).")
    public static Double negativeDemandLimit = 0d;
    @Config(min = 1, description = "How many times per day villagers can restock. When a new day starts the demand is also updated once for each missed restock, so this is also how many times per day the demand changes. Vanilla is 2.")
    public static Integer restocksPerDay = 1;
    @Config(description = "If true, when a new day starts (or half a day passed since the last restock) and the villager restocked less than 'Restocks per day' times, the first missed restock counts the trades used since the last restock. Vanilla resets the uses first, so the used trades count as unused and their demand goes down instead of up.")
    public static Boolean catchUpDemandCountsUses = true;
    @Config(description = "If true, villagers restock only if they slept in a bed in the last day (24000 ticks), so villagers without a bed never restock and their prices don't change.")
    public static Boolean restockOnlyAfterSleeping = true;
    @Config(description = "If true, villagers get 1 trading experience as soon as they take a job, so they keep it (and their trades) even if they lose their job site.")
    public static Boolean lockTrades = true;
    @Config(min = 0d, description = "Multiplier to the experience villagers need to level up. 1 is vanilla.")
    public static Double experienceToLevelUpMultiplier = 0.6d;
    @Config(min = 0, description = "Advancements that give experience as a reward also give 1 emerald every this much experience (rounded down). 0 disables it.")
    public static Integer advancementExperiencePerEmerald = 25;

    /**
     * The feature does nothing when the villagers overhaul data pack is disabled.
     */
    public static boolean isActive() {
        return isEnabled(Villagers.class) && VillagersCommon.isOverhaulEnabled();
    }

    public static boolean canVillagersBreed() {
        return !isActive();
    }

    public static boolean shouldAlwaysConvertZombie() {
        return isActive() && alwaysConvertZombie;
    }

    public static int getCureDuration(RandomSource random, int vanillaDuration) {
        if (!isActive())
            return vanillaDuration;
        return cureDuration.getIntRandBetween(random);
    }

    /**
     * Only negative reputation raises the prices: no discounts from positive reputation (e.g. the cure) or Hero of the Village.
     * Only the negative gossip types are summed, otherwise the permanent positive gossip of the cure would cancel any mistreatment.
     * Returns false if vanilla must run instead.
     */
    public static boolean updateSpecialPrices(Villager villager, Player player) {
        if (!isActive())
            return false;
        int negativeReputation = villager.getGossips().getReputation(player.getUUID(), gossipType -> gossipType.weight < 0);
        if (negativeReputation < 0) {
            for (MerchantOffer offer : villager.getOffers())
                offer.addToSpecialPriceDiff(Math.max(0, -Mth.floor(negativeReputation * offer.getPriceMultiplier())));
        }
        return true;
    }

    /**
     * The Hero of the Village gift loot table of a profession for an effect level: {@code <profession namespace>:gameplay/hero_of_the_village/<profession>_gift_level_<level>}.
     */
    public static ResourceLocation heroGiftLootTable(ResourceLocation professionId, int level) {
        return professionId.withPath(path -> "gameplay/hero_of_the_village/" + path + "_gift_level_" + level);
    }

    /**
     * Hero of the Village gifts scaling with the effect level (I-V): rolls the profession's {@link #heroGiftLootTable} for the hero's level.
     * Returns null, so the vanilla gift is thrown, when the feature isn't active, for babies, or when the loot table doesn't exist (e.g. unemployed and nitwits). An empty loot table gifts nothing.
     */
    @Nullable
    public static List<ItemStack> getHeroGift(Villager villager, LivingEntity hero) {
        if (!isActive()
                || villager.isBaby()
                || !(villager.level() instanceof ServerLevel level))
            return null;
        MobEffectInstance heroOfTheVillage = hero.getEffect(MobEffects.HERO_OF_THE_VILLAGE);
        if (heroOfTheVillage == null)
            return null;
        int heroLevel = Mth.clamp(heroOfTheVillage.getAmplifier() + 1, 1, 5);
        ResourceLocation professionId = BuiltInRegistries.VILLAGER_PROFESSION.getKey(villager.getVillagerData().getProfession());
        LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE, heroGiftLootTable(professionId, heroLevel)));
        if (lootTable == LootTable.EMPTY)
            return null;
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, villager.position())
                .withParameter(LootContextParams.THIS_ENTITY, villager)
                .create(LootContextParamSets.GIFT);
        return lootTable.getRandomItems(params);
    }

    /**
     * Vanilla demand update ({@code demand + uses - (maxUses - uses)}), with the decrease multiplied by {@link #positiveDemandDecayMultiplier} while demand is above 0
     * (stopping at 0 for this restock) and the negative demand limited to {@code -negativeDemandLimit × maxUses} (rounded down).
     */
    public static int getUpdatedDemand(int demand, int uses, int maxUses) {
        int change = uses - (maxUses - uses);
        int newDemand;
        if (change < 0 && demand > 0)
            newDemand = Math.max(0, demand - Mth.ceil(-change * positiveDemandDecayMultiplier));
        else
            newDemand = demand + change;
        if (negativeDemandLimit >= 0)
            newDemand = Math.max(newDemand, -Mth.floor(negativeDemandLimit * maxUses));
        return newDemand;
    }

    /**
     * Gives 1 experience to a villager taking a job, so it keeps it.
     */
    public static void lockTrades(Villager villager, VillagerData newData) {
        if (!isActive()
                || !lockTrades
                || villager.level().isClientSide()
                || newData.getProfession() == VillagerProfession.NONE
                || newData.getProfession() == villager.getVillagerData().getProfession()
                || villager.getVillagerXp() > 0)
            return;
        villager.setVillagerXp(1);
    }

    public static int getExperienceToLevelUp(int vanillaXp) {
        if (!isActive())
            return vanillaXp;
        return (int) (vanillaXp * experienceToLevelUpMultiplier);
    }

    public static void onZombieVillagerStructureSpawn(ZombieVillager zombieVillager) {
        if (!isActive()
                || !fireResistantStructureZombieVillagers)
            return;
        zombieVillager.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, MobEffectInstance.INFINITE_DURATION, 0, true, false));
    }

    /**
     * With {@link #unemployedZombieVillagers}, removes the random profession given by the zombie villager's constructor (or by the structure's NBT) when it spawns.
     * Conversions are skipped: the villager's data is copied after finalizeSpawn, see {@link #onZombieConversion}.
     */
    public static void onZombieVillagerSpawn(ZombieVillager zombieVillager, MobSpawnType spawnType) {
        if (!isActive()
                || !unemployedZombieVillagers
                || spawnType == MobSpawnType.CONVERSION)
            return;
        zombieVillager.setVillagerData(zombieVillager.getVillagerData().setProfession(VillagerProfession.NONE).setLevel(1));
    }

    /**
     * Whether the villager is still recovering from the cure. The flag is ignored while the feature, or convalescence, is disabled.
     */
    public static boolean isConvalescent(Villager villager) {
        return isActive()
                && convalescence
                && villager.getData(CONVALESCENT);
    }

    /**
     * The villager woke up in a bed during the day (morning wake up or night skipped): it's no longer convalescent.
     * Being woken up at night (e.g. when hit) doesn't count. Villagers go to bed at 12000, so the day is checked with the time of day instead of {@link net.minecraft.world.level.Level#isDay}, which is false during thunderstorms.
     */
    public static void onVillagerWakeUp(Villager villager) {
        if (villager.level().isClientSide()
                || !villager.hasData(CONVALESCENT)
                || villager.level().getDayTime() % 24000L >= 12000L)
            return;
        villager.removeData(CONVALESCENT);
    }

    /**
     * Tells the player trying to trade with a convalescent villager that it needs to sleep.
     */
    public static void onConvalescentTradeRefused(Player player) {
        player.displayClientMessage(Component.translatable("insanesurvivaloverhaul.villager.convalescent"), true);
    }

    /**
     * Whether the villager can restock: never while convalescent and, with {@link #restockOnlyAfterSleeping}, only if it started sleeping in the last 24000 ticks
     * (the {@link MemoryModuleType#LAST_SLEPT} memory, the same check as vanilla's iron golem spawning).
     */
    public static boolean canRestock(Villager villager) {
        if (isConvalescent(villager))
            return false;
        if (!isActive()
                || !restockOnlyAfterSleeping)
            return true;
        return villager.getBrain().getMemory(MemoryModuleType.LAST_SLEPT)
                .map(lastSlept -> villager.level().getGameTime() - lastSlept < 24000L)
                .orElse(false);
    }

    @SubscribeEvent
    public void onCuredConvalescence(LivingConversionEvent.Post event) {
        if (!isActive()
                || !convalescence
                || !(event.getEntity() instanceof ZombieVillager)
                || !(event.getOutcome() instanceof Villager villager)
                || villager.level().isClientSide())
            return;

        villager.setData(CONVALESCENT, true);
    }

    /**
     * With {@link #zombieKillsRemoveProfession}, a villager turned into a zombie villager loses the profession, level, trades and trading experience copied from it, so the cure gives an unemployed villager.
     * Gossips are kept. Fired after vanilla copies the villager's data.
     */
    @SubscribeEvent
    public void onZombieConversion(LivingConversionEvent.Post event) {
        if (!isActive()
                || !zombieKillsRemoveProfession
                || !(event.getEntity() instanceof Villager)
                || !(event.getOutcome() instanceof ZombieVillager zombieVillager)
                || zombieVillager.level().isClientSide())
            return;

        zombieVillager.setVillagerData(zombieVillager.getVillagerData().setProfession(VillagerProfession.NONE).setLevel(1));
        zombieVillager.setTradeOffers(null);
        zombieVillager.setVillagerXp(0);
    }

    @SubscribeEvent
    public void onCured(LivingConversionEvent.Post event) {
        if (!isActive()
                || !noNitwits
                || !(event.getEntity() instanceof ZombieVillager)
                || !(event.getOutcome() instanceof Villager villager)
                || !(villager.level() instanceof ServerLevel level)
                || villager.getVillagerData().getProfession() != VillagerProfession.NITWIT)
            return;

        villager.setVillagerData(villager.getVillagerData().setProfession(VillagerProfession.NONE));
        //The brain was built with the nitwit profile, which never looks for a job site
        villager.refreshBrain(level);
    }

    /**
     * Gives emeralds for the experience reward of the earned advancement, so it works for vanilla, ISO and mod advancements alike.
     */
    @SubscribeEvent
    public void onAdvancementEarned(AdvancementEvent.AdvancementEarnEvent event) {
        if (!isActive()
                || advancementExperiencePerEmerald <= 0
                || event.getEntity().level().isClientSide())
            return;

        int emeralds = event.getAdvancement().value().rewards().experience() / advancementExperiencePerEmerald;
        if (emeralds <= 0)
            return;
        ItemHandlerHelper.giveItemToPlayer(event.getEntity(), new ItemStack(Items.EMERALD, emeralds));
    }
}
