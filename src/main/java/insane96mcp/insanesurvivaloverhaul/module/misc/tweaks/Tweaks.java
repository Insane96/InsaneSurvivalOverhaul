package insane96mcp.insanesurvivaloverhaul.module.misc.tweaks;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanelib.core.feature.LoadFeature;
import insane96mcp.insanelib.core.feature.config.Config;
import insane96mcp.insanelib.setup.ILAttributes;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOBlockTagsProvider;
import insane96mcp.insanesurvivaloverhaul.data.generator.ISOItemTagsProvider;
import insane96mcp.insanesurvivaloverhaul.module.ISOModules;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.CatVariantTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.entity.living.AnimalTameEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingUseTotemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

@LoadFeature(module = ISOModules.MISC, description = "Various stuff that doesn't fit in any other Feature.")
public class Tweaks extends Feature {

    public static final GameRules.Key<GameRules.BooleanValue> RULE_DISCRETE_NAME_TAGS = GameRules.register("insanesurvivaloverhaul:discrete_name_tags", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true, (server, booleanValue) -> {
        for (ServerPlayer serverPlayer : server.getPlayerList().getPlayers()) {
            ClientboundDiscreteNameTagsPacket.sync(booleanValue.get(), serverPlayer);
        }
    }));

    public static final TagKey<Block> BREAK_ON_FALL = ISOBlockTagsProvider.create("break_on_fall");
    public static final TagKey<Block> NO_SNEAK_BYPASS_BLACKLIST = ISOBlockTagsProvider.create("no_sneak_bypass_blacklist");
    public static final TagKey<Item> WORLD_IMMUNE = ISOItemTagsProvider.create("world_immune");

    @Config(description = "Falling on glass has a chance of breaking it. The higher the fall, the higher the chance. insanesurvivaloverhaul:fall_on_break block tag can be used to add more blocks that break when falling onto them.")
    public static Boolean fallingBreakingGlass = true;

    @Config(description = "If enabled, the Totem of Undying will give Resistance IV for 5.5 seconds")
    public static Boolean totemResistance = true;

    @Config(min = -1, max = 0, description = "The speed modifier when frozen. Vanilla is -0.05")
    public static Double frozenMovementSpeedModifier = -0.1d;

    @Config(description = "Plays a sound effect when a mob is hit at least from this distance.")
    public static Integer dingDistance = 40;

    @Config
    public static Boolean blindnessNoLongerPreventsSprinting = true;

	@Config(min = 1d, description = "The speed divider when off ground. Vanilla is 5")
	public static Double offGroundSpeedDivider = 3d;

    @Config(description = "How much damage vehicles require to be broken, vanilla is 4")
    public static Integer damageToBreakVehicles = 2;

    @Config(min = 0d, description = "The fall distance (in blocks) needed before parrots (and other shoulder entities) get knocked off the player's shoulder. Vanilla is 0.5")
    public static Double parrot$shoulderDismountFallDistance = 4d;

    @Config(description = "If true, makes ocelots transform into cats when tamed. Like pre ocelot-cat split.")
    public static Boolean ocelotToCat = false;

    @Config(min = 2, max = 9, description = "Max amount of matching, repairable items that can be merged together in a crafting grid to combine their durability (vanilla's repair recipe). Vanilla is 2.")
    public static Integer repairMergeMaxItems = 9;

    @Config(description = "Dragon Egg will no longer teleport on left-click")
    public static Boolean teleportDragonEggOnlyOnRightClick = true;

    @Config(description = "Eyes of Ender will never break when thrown. Vanilla has a 20% chance to break")
    public static Boolean unbreakableEyesOfEnder = true;

    @Config(description = "Honeycombs from sheared Beehives and Bee Nests drop out of a free face (the front one if possible) instead of spawning inside the block")
    public static Boolean honeycombsDropFromFace = true;

    @Config(description = "Items about to despawn blink during their last 10 seconds, faster and faster as despawn approaches.")
    public static Boolean despawningItemsBlink = true;

    @Config(description = "Note Blocks play if any of their sides isn't covered by a full face, instead of only when the block above is air. The note particle comes out of the free side.")
    public static Boolean lessRestrictiveNoteBlocks = true;

    @Config(description = "Punching a Note Block while sneaking in Creative plays it instead of breaking it.")
    public static Boolean playNoteBlocksInCreative = true;

    @Config(description = "Tuning a Note Block while sneaking (with empty hands) lowers the pitch instead of raising it.")
    public static Boolean reverseNoteBlockTuning = true;

    @Config(description = "Using Sticks on a Note Block tunes it to the note matching the amount of Sticks in the stack: 1 Stick is the lowest note, 25 (or more) the highest. Sticks are not consumed.")
    public static Boolean exactNoteBlockTuning = true;

    @Config(description = "Note Blocks play, and trigger the Observers facing them, when something lands on them. The higher the fall, the louder the note.")
    public static Boolean noteBlocksPlayOnLanding = true;

    @Config(description = "Thrown Tridents toggle the Levers they hit")
    public static Boolean tridentsToggleLevers = true;

    @Config(description = "Cacti no longer break when next to other blocks or lava, so they can be placed and can grow anywhere there's sand. Farms that rely on cacti breaking when growing next to a block no longer work. World generation is not affected.")
    public static Boolean stableCacti = true;

    @Config(description = "Cacti no longer deal damage when touching their sides with a chestplate or when standing on them with boots")
    public static Boolean noCactusDamageIfDressed = true;

    @Config(description = "Cacti no longer destroy items and experience orbs")
    public static Boolean itemSafeCacti = true;

    @Config(description = "Sneaking no longer prevents the effects of walking on blocks (e.g. Magma Blocks damage, Turtle Eggs breaking, Slime Blocks slowdown). Blocks in the insanesurvivaloverhaul:no_sneak_bypass_blacklist block tag are not affected.")
    public static Boolean noSneakBypass = true;

    /**
     * Item entities blink during these last ticks before despawning
     */
    public static final int DESPAWN_BLINK_TICKS = 200;
    //Height of the collision shape of cacti, entities stand at this height
    private static final double CACTUS_HEIGHT = 15d / 16d;
    //Sides checked for Less Restrictive Note Blocks, the first free one is used. Up first, as in vanilla
    private static final Direction[] NOTE_BLOCK_SIDES = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};
    //The block event parameter is synced as an unsigned byte: the lowest 3 bits are the free side, the other 5 the volume
    private static final int NOTE_BLOCK_SIDE_BITS = 3;
    private static final int NOTE_BLOCK_SIDE_MASK = (1 << NOTE_BLOCK_SIDE_BITS) - 1;
    private static final int NOTE_BLOCK_MAX_VOLUME = 31;
    //Stepping down from slabs doesn't play note blocks, jumping on them does
    private static final float NOTE_BLOCK_MIN_FALL_DISTANCE = 0.75f;
    //At this fall distance note blocks play at their normal volume
    private static final float NOTE_BLOCK_MAX_FALL_DISTANCE = 8f;

    public static boolean areEyesOfEnderUnbreakable() {
        return Feature.isEnabled(Tweaks.class) && unbreakableEyesOfEnder;
    }

    /**
     * Only in actual levels, as in world generation (WorldGenRegion) cacti must still generate away from other blocks
     */
    public static boolean areCactiStable(LevelReader level) {
        return level instanceof Level && Feature.isEnabled(Tweaks.class) && stableCacti;
    }

    /**
     * Returns true if the entity can't be hurt by the cactus at pos: items and experience orbs always are protected, other entities only if their armor protects them (boots when standing on it, chestplate when touching the sides)
     */
    public static boolean isProtectedFromCactus(Entity entity, BlockPos pos) {
        if (!Feature.isEnabled(Tweaks.class))
            return false;
        if (entity instanceof ItemEntity || entity instanceof ExperienceOrb)
            return itemSafeCacti;
        if (!noCactusDamageIfDressed
                || !(entity instanceof LivingEntity livingEntity))
            return false;
        boolean isOnTop = entity.getY() >= pos.getY() + CACTUS_HEIGHT - 1.0E-5d;
        return !livingEntity.getItemBySlot(isOnTop ? EquipmentSlot.FEET : EquipmentSlot.CHEST).isEmpty();
    }

    public static boolean isSneakBypassPrevented(BlockState state) {
        return Feature.isEnabled(Tweaks.class) && noSneakBypass && !state.is(NO_SNEAK_BYPASS_BLACKLIST);
    }

    public static boolean isNoteBlockTuningReversed(Player player) {
        return Feature.isEnabled(Tweaks.class) && reverseNoteBlockTuning && player.isSecondaryUseActive();
    }

    public static boolean doHoneycombsDropFromFace() {
        return Feature.isEnabled(Tweaks.class) && honeycombsDropFromFace;
    }

    private static final Direction[] HONEYCOMB_FACES = {Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN};

    /**
     * Drops the honeycombs of a sheared beehive out of its front face if its neighbour isn't a full block, otherwise out of the first free face. Falls back to vanilla's drop inside the block if all the faces are obstructed
     */
    public static void dropHoneycombFromFace(Level level, BlockPos pos) {
        ItemStack honeycombs = new ItemStack(Items.HONEYCOMB, 3);
        BlockState state = level.getBlockState(pos);
        if (state.hasProperty(BeehiveBlock.FACING)) {
            Direction front = state.getValue(BeehiveBlock.FACING);
            if (isFaceFree(level, pos, front)) {
                Block.popResourceFromFace(level, pos, front, honeycombs);
                return;
            }
        }
        for (Direction direction : HONEYCOMB_FACES) {
            if (isFaceFree(level, pos, direction)) {
                Block.popResourceFromFace(level, pos, direction, honeycombs);
                return;
            }
        }
        Block.popResource(level, pos, honeycombs);
    }

    private static boolean isFaceFree(Level level, BlockPos pos, Direction direction) {
        BlockPos neighbour = pos.relative(direction);
        return !level.getBlockState(neighbour).isCollisionShapeFullBlock(level, neighbour);
    }

    /**
     * Returns the first side of the note block that isn't covered by a full face, or null if all of them are covered or Less Restrictive Note Blocks is disabled
     */
    @Nullable
    public static Direction getNoteBlockFreeSide(Level level, BlockPos pos) {
        if (!Feature.isEnabled(Tweaks.class)
                || !lessRestrictiveNoteBlocks)
            return null;
        for (Direction direction : NOTE_BLOCK_SIDES) {
            BlockPos neighbour = pos.relative(direction);
            if (!level.getBlockState(neighbour).isFaceSturdy(level, neighbour, direction.getOpposite()))
                return direction;
        }
        return null;
    }

    /**
     * Encodes the free side of the note block in the block event parameter. 0 (vanilla) means up
     */
    public static int encodeNoteBlockFreeSide(Level level, BlockPos pos) {
        Direction side = getNoteBlockFreeSide(level, pos);
        return side == null || side == Direction.UP ? 0 : side.get3DDataValue() + 1;
    }

    /**
     * Decodes the free side of the note block from the block event parameter. Returns null for vanilla (up)
     */
    @Nullable
    public static Direction decodeNoteBlockFreeSide(int param) {
        int side = param & NOTE_BLOCK_SIDE_MASK;
        if (side == 0 || side > 6)
            return null;
        return Direction.from3DDataValue(side - 1);
    }

    /**
     * Returns the volume encoded in the block event parameter by landing on the note block, or the original one if it was played in any other way
     */
    public static float getNoteBlockVolume(float original, int param) {
        int volume = param >> NOTE_BLOCK_SIDE_BITS;
        return volume <= 0 ? original : original * Math.min(volume, NOTE_BLOCK_MAX_VOLUME) / NOTE_BLOCK_MAX_VOLUME;
    }

    /**
     * Plays the note block an entity landed on, with a volume based on the fall distance, and triggers the observers facing it
     */
    public static void onLandOnNoteBlock(Level level, BlockPos pos, BlockState state, Entity entity, float fallDistance) {
        if (level.isClientSide
                || fallDistance < NOTE_BLOCK_MIN_FALL_DISTANCE
                || !Feature.isEnabled(Tweaks.class)
                || !noteBlocksPlayOnLanding)
            return;

        //Same conditions as when played in any other way
        if (state.getValue(NoteBlock.INSTRUMENT).worksAboveNoteBlock()
                || level.getBlockState(pos.above()).isAir()
                || getNoteBlockFreeSide(level, pos) != null) {
            int volume = Mth.clamp(Math.round(fallDistance / NOTE_BLOCK_MAX_FALL_DISTANCE * NOTE_BLOCK_MAX_VOLUME), 1, NOTE_BLOCK_MAX_VOLUME);
            level.blockEvent(pos, state.getBlock(), 0, encodeNoteBlockFreeSide(level, pos) | volume << NOTE_BLOCK_SIDE_BITS);
            level.gameEvent(entity, GameEvent.NOTE_BLOCK_PLAY, pos);
            if (entity instanceof Player player)
                player.awardStat(Stats.PLAY_NOTEBLOCK);
        }

        //The state of the note block doesn't change, so observers must be notified manually
        for (Direction direction : Direction.values()) {
            BlockPos observerPos = pos.relative(direction);
            BlockState observerState = level.getBlockState(observerPos);
            if (observerState.getBlock() instanceof ObserverBlock)
                observerState.updateShape(direction.getOpposite(), state, level, observerPos, pos);
        }
    }

    public static boolean canTuneNoteBlockWith(ItemStack stack) {
        return Feature.isEnabled(Tweaks.class) && exactNoteBlockTuning && stack.is(Items.STICK);
    }

    /**
     * Returns the note matching the amount of sticks: 1 is the lowest one
     */
    public static int getExactNote(ItemStack sticks) {
        return Math.min(sticks.getCount(), NoteBlock.NOTE.getPossibleValues().size()) - 1;
    }

    /**
     * Tells the player which note and instrument the note block they've just tuned or punched is set to
     */
    public static void sendNote(@Nullable Entity entity, BlockState state) {
        if (Feature.isEnabled(Tweaks.class) && entity instanceof ServerPlayer player)
            PacketDistributor.sendToPlayer(player, new ClientboundNoteBlockPacket(state.getValue(NoteBlock.NOTE), state.getValue(NoteBlock.INSTRUMENT)));
    }

    /**
     * Returns true if the item entity is about to despawn and must not be rendered this frame to make it blink
     */
    public static boolean shouldHideDespawningItem(ItemEntity itemEntity) {
        if (!Feature.isEnabled(Tweaks.class)
                || !despawningItemsBlink)
            return false;
        int ticksLeft = ((IDespawningItem) itemEntity).insanesurvivaloverhaul$getTicksUntilDespawn();
        if (ticksLeft < 0)
            return false;
        //The closer to despawning, the faster the blinking
        if (ticksLeft < 20)
            return ticksLeft % 2 == 0;
        else if (ticksLeft < 40)
            return (ticksLeft / 5) % 2 == 0;
        else if (ticksLeft < 100)
            return ticksLeft % 10 < 5;
        else if (ticksLeft < DESPAWN_BLINK_TICKS)
            return ticksLeft % 20 < 5;
        return false;
    }

    /**
     * Sends the time left before despawning to the players tracking items about to despawn, as the age of item entities isn't synced
     */
    @SubscribeEvent
    public void onItemTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof ItemEntity itemEntity)
                || itemEntity.level().isClientSide
                || !this.isEnabled()
                || !despawningItemsBlink
                //Items that never despawn
                || itemEntity.getAge() == -32768)
            return;
        int ticksLeft = itemEntity.lifespan - itemEntity.getAge();
        //Synced every 10 ticks, the client counts down in between
        if (ticksLeft > 0 && ticksLeft <= DESPAWN_BLINK_TICKS && ticksLeft % 10 == 0)
            PacketDistributor.sendToPlayersTrackingEntity(itemEntity, new ClientboundItemDespawnPacket(itemEntity.getId(), ticksLeft));
    }

    /**
     * Sneaking and punching a note block in creative plays it instead of breaking it
     */
    @SubscribeEvent
    public void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (!this.isEnabled()
                || !playNoteBlocksInCreative
                || event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.START
                || !event.getEntity().isCreative()
                || !event.getEntity().isShiftKeyDown())
            return;
        BlockState state = event.getLevel().getBlockState(event.getPos());
        if (!state.is(Blocks.NOTE_BLOCK))
            return;
        //Cancelling it on the client prevents the break prediction, on the server the break
        event.setCanceled(true);
        //Only plays on the server
        state.attack(event.getLevel(), event.getPos(), event.getEntity());
    }

    /**
     * Levers have no collision, so tridents go through them and hit the block they're attached to
     */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTridentImpact(ProjectileImpactEvent event) {
        if (!this.isEnabled()
                || !tridentsToggleLevers
                || !(event.getProjectile() instanceof ThrownTrident trident)
                || trident.level().isClientSide
                || !(event.getRayTraceResult() instanceof BlockHitResult hitResult))
            return;

        Level level = trident.level();
        BlockPos pos = hitResult.getBlockPos().relative(hitResult.getDirection());
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof LeverBlock lever)
                || !trident.mayInteract(level, pos)
                || !state.getShape(level, pos).bounds().move(pos).inflate(1d / 16d).contains(hitResult.getLocation()))
            return;
        lever.pull(state, level, pos, null);
    }

    public static boolean discreteNameTags = true;

    public static boolean doesBlindnessPreventSprint() {
        return Feature.isEnabled(Tweaks.class) && Tweaks.blindnessNoLongerPreventsSprinting;
    }

    @Override
    public void readConfig(ModConfigEvent event) {
        super.readConfig(event);
        //Apply the new values to online players. Config events may be fired off the server thread
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null)
            server.execute(() -> server.getPlayerList().getPlayers().forEach(this::applyOffGroundMiningSpeed));
    }

    //Lowest priority so it runs only if no other mod cancelled the totem use
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTotemUse(LivingUseTotemEvent event) {
        if (event.isCanceled()
                || !this.isEnabled()
                || !totemResistance)
            return;

        //Right after this event vanilla removes the effects cured by the totem, so the Resistance is given without that cure.
        //Any existing Resistance is removed first, as it would be removed by the totem anyway and addEffect would keep its cures
        MobEffectInstance resistance = new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 110, 3);
        resistance.getCures().remove(EffectCures.PROTECTED_BY_TOTEM);
        event.getEntity().removeEffect(MobEffects.DAMAGE_RESISTANCE);
        event.getEntity().addEffect(resistance);
    }

    @SubscribeEvent
    public void onAnimalTame(AnimalTameEvent event) {
        if (!this.isEnabled()
                || !ocelotToCat
                || !(event.getAnimal() instanceof Ocelot ocelot)
                || ocelot.level().isClientSide)
            return;

        event.setCanceled(true);

        Cat cat = ocelot.convertTo(EntityType.CAT, true);
        if (cat == null)
            return;

        BuiltInRegistries.CAT_VARIANT.getRandomElementOf(CatVariantTags.DEFAULT_SPAWNS, cat.getRandom()).ifPresent(cat::setVariant);
        cat.tame(event.getTamer());

        ServerLevel level = (ServerLevel) cat.level();
        level.sendParticles(ParticleTypes.HEART, cat.getX(), cat.getY() + cat.getBbHeight() / 2d, cat.getZ(), 7, 0.3, 0.3, 0.3, 0.0);
        level.playSound(null, cat.blockPosition(), SoundEvents.CAT_PURR, SoundSource.NEUTRAL, 1f, 1f);
    }

    //Lowest priority so other mods can change/cancel fall damage
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onFalling(LivingFallEvent event) {
        if (!this.isEnabled()
                || !fallingBreakingGlass
                || event.getEntity().level().isClientSide)
            return;

        LivingEntity entity = event.getEntity();
        AABB bb = entity.getBoundingBox();
        int mX = Mth.floor(bb.minX);
        int mZ = Mth.floor(bb.minZ);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        float distance = event.getDistance() - 3f;
        if (distance <= 0)
            return;
        float chance = (float) (Math.pow(distance, 1.25f) * 0.05f);
        if (entity.getRandom().nextFloat() >= chance)
            return;
        for (int x2 = mX; x2 < bb.maxX; x2++) {
            for (int z2 = mZ; z2 < bb.maxZ; z2++) {
                pos.set(x2, entity.position().y - 1.0E-5F, z2);
                BlockState state = entity.level().getBlockState(pos);
                if (state.is(BREAK_ON_FALL)) {
                    BlockEntity blockEntity = state.hasBlockEntity() ? entity.level().getBlockEntity(pos) : null;
                    LootParams.Builder lootcontext$builder = (new LootParams.Builder((ServerLevel) entity.level())).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos)).withParameter(LootContextParams.TOOL, ItemStack.EMPTY).withOptionalParameter(LootContextParams.BLOCK_ENTITY, blockEntity).withOptionalParameter(LootContextParams.THIS_ENTITY, entity);
                    state.getDrops(lootcontext$builder).forEach(stack ->
                        entity.level().addFreshEntity(new ItemEntity(entity.level(), pos.getX() + 0.5d, pos.getY() + 0.5d, pos.getZ() + 0.5d, stack))
                    );
                    entity.level().destroyBlock(pos, false);
                }
            }
        }
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        ClientboundDiscreteNameTagsPacket.sync(event.getEntity().level().getGameRules().getBoolean(RULE_DISCRETE_NAME_TAGS), (ServerPlayer) event.getEntity());
        this.applyOffGroundMiningSpeed(event.getEntity());
    }

	@SubscribeEvent
	public void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
		this.applyOffGroundMiningSpeed(event.getEntity());
	}

	/**
	 * Sets the off ground mining speed base value from the config, or back to the attribute default if the feature is disabled
	 */
	private void applyOffGroundMiningSpeed(Player player) {
		AttributeInstance attribute = player.getAttribute(ILAttributes.OFF_GROUND_MINING_SPEED);
		if (attribute != null)
			attribute.setBaseValue(this.isEnabled() ? 1d / offGroundSpeedDivider : ILAttributes.OFF_GROUND_MINING_SPEED.value().getDefaultValue());
	}
}
