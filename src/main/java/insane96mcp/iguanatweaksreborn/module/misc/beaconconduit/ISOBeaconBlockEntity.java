package insane96mcp.iguanatweaksreborn.module.misc.beaconconduit;

import insane96mcp.iguanatweaksreborn.InsaneSO;
import insane96mcp.iguanatweaksreborn.mixin.BeaconBlockEntityAccessor;
import insane96mcp.insanelib.data.IdTagValue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.*;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.StackedContentsCompatible;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import javax.annotation.Nullable;
import java.util.*;

public class ISOBeaconBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer, MenuProvider, Nameable, StackedContentsCompatible {
    private static final int MAX_LEVELS = 8;
    public static final int DATA_EFFECT = 0;
    public static final int DATA_AMPLIFIER = 1;
    public static final int DATA_TIME_LEFT = 2;
    public static final int DATA_LAYERS = 3;
    public static final int DATA_RANGE = 4;
    public static final int DATA_COUNT = 5;
    public static final int SLOT_COUNT = 1;
    private static final Component DEFAULT_NAME = Component.translatable("container.beacon");
    /**
     * The vanilla Beacon, never placed in the world, that handles this Beacon's beam.
     */
    private final BeaconBlockEntity vanillaBeacon;
    /**
     * The number of levels of this beacon's pyramid.
     */
    int layers;
    /**
     * The effect given by this beacon.
     */
    @Nullable
    MobEffect effect;
    /**
     * The amplifier of the effect given by this beacon.
     */
    int amplifier;
    /**
     * The time left for this beacon to apply the effect
     */
    int timeLeft;
    //Increase based off layers (1, 2, 4, 8 hours)
    static final int MAX_TIME_LEFT = 576000; //8 hours
    int range;
    /**
     * The custom name for this beacon.
     */
    @Nullable
    private Component name;
    protected NonNullList<ItemStack> items = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
    private final ContainerData dataAccess = new ContainerData() {
        public int get(int id) {
            switch (id) {
                case DATA_EFFECT -> {
                    return MobEffect.getIdFromNullable(ISOBeaconBlockEntity.this.effect);
                }
                case DATA_AMPLIFIER -> {
                    return ISOBeaconBlockEntity.this.amplifier;
                }
                case DATA_TIME_LEFT -> {
                    return ISOBeaconBlockEntity.this.timeLeft;
                }
                case DATA_LAYERS -> {
                    return ISOBeaconBlockEntity.this.layers;
                }
                case DATA_RANGE -> {
                    return ISOBeaconBlockEntity.this.range;
                }
            }

            return 0;
        }

        public void set(int id, int value) {
            switch (id) {
                case DATA_EFFECT:
                    if (!ISOBeaconBlockEntity.this.level.isClientSide && !((BeaconBlockEntityAccessor) ISOBeaconBlockEntity.this.vanillaBeacon).getAllBeamSections().isEmpty()) {
                        ISOBeaconBlockEntity.playSound(ISOBeaconBlockEntity.this.level, ISOBeaconBlockEntity.this.worldPosition, SoundEvents.BEACON_POWER_SELECT);
                    }

                    ISOBeaconBlockEntity.this.effect = MobEffect.byId(value);
                    break;
                case DATA_AMPLIFIER:
                    ISOBeaconBlockEntity.this.amplifier = value;
                    break;
                case DATA_TIME_LEFT:
                    ISOBeaconBlockEntity.this.timeLeft = value;
                    break;
                case DATA_LAYERS:
                    ISOBeaconBlockEntity.this.layers = value;
                    break;
                case DATA_RANGE:
                    ISOBeaconBlockEntity.this.range = value;
                    break;
            }

        }

        public int getCount() {
            return DATA_COUNT;
        }
    };

    public ISOBeaconBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(BeaconConduit.BEACON_BLOCK_ENTITY_TYPE.get(), pPos, pBlockState);
        this.vanillaBeacon = new BeaconBlockEntity(pPos, Blocks.BEACON.defaultBlockState());
    }

    public static void tick(Level pLevel, BlockPos pPos, BlockState pState, ISOBeaconBlockEntity beacon) {
        int x = pPos.getX();
        int y = pPos.getY();
        int z = pPos.getZ();
        boolean hadBeam = !((BeaconBlockEntityAccessor) beacon.vanillaBeacon).getAllBeamSections().isEmpty();
        // The beam, the activation sounds and the advancement are handled by the vanilla Beacon's code, so mods changing it (e.g. Quark's Beacon Redirection) work on this Beacon too.
        // Its pyramid is active when this one is, as it checks the same base blocks, up to 4 layers
        BeaconBlockEntity.tick(pLevel, pPos, beacon.vanillaBeacon.getBlockState(), beacon.vanillaBeacon);
        if (!BeaconConduit.isValidEffect(beacon.effect))
            beacon.effect = null;
        if (beacon.layers > 0 && beacon.effect != null && beacon.timeLeft > 0 && BeaconConduit.beacon$requiresPayment) {
            beacon.timeLeft -= BeaconConduit.getEffectTimeScale(beacon.effect, beacon.amplifier);
        }
        if (pLevel.getGameTime() % 80 == 0) {
            if (hadBeam) {
                beacon.layers = updateBase(pLevel, x, y, z);
            }

            if (beacon.timeLeft > 0 || !BeaconConduit.beacon$requiresPayment && beacon.layers > 0 && hadBeam) {
                beacon.range = (int) (BeaconConduit.beacon$baseRange + getBeaconRange(pLevel, x, y, z, beacon.layers, beacon.amplifier));
                applyEffects(pLevel, pPos, beacon.layers, beacon.effect, beacon.amplifier, beacon.range);
                // The vanilla Beacon already plays it when it has a pyramid and a beam
                if (beacon.layers == 0 || !hadBeam)
                    playSound(pLevel, pPos, SoundEvents.BEACON_AMBIENT);
            }
        }
        if (beacon.effect != null && pLevel.getGameTime() % 10 == 0 && !beacon.items.get(0).isEmpty() && BeaconConduit.beacon$requiresPayment) {
            int timeLeftAmount = BeaconConduit.getPaymentTime(beacon.items.get(0));
            if (beacon.timeLeft <= MAX_TIME_LEFT) {
                beacon.timeLeft += timeLeftAmount;
                beacon.removeItem(0, 1);
            }
        }
    }

    /**
     * The vanilla Beacon, never placed in the world, that handles this Beacon's beam.
     */
    public BeaconBlockEntity getVanillaBeacon() {
        return this.vanillaBeacon;
    }

    private static int updateBase(Level level, int beaconX, int beaconY, int beaconZ) {
        int i = 0;

        for (int yRel = 1; yRel <= MAX_LEVELS; i = yRel++) {
            int y = beaconY - yRel;
            if (y < level.getMinBuildHeight())
                break;

            boolean isBeaconBaseBlock = true;

            for (int x = beaconX - yRel; x <= beaconX + yRel && isBeaconBaseBlock; ++x) {
                for (int z = beaconZ - yRel; z <= beaconZ + yRel; ++z) {
                    if (!level.getBlockState(new BlockPos(x, y, z)).is(BlockTags.BEACON_BASE_BLOCKS)) {
                        isBeaconBaseBlock = false;
                        break;
                    }
                }
            }

            if (!isBeaconBaseBlock)
                break;
        }

        return i;
    }

    /**
     * Marks this {@code BlockEntity} as no longer valid (removed from the level).
     */
    public void setRemoved() {
        playSound(this.level, this.worldPosition, SoundEvents.BEACON_DEACTIVATE);
        super.setRemoved();
    }

    private static void applyEffects(Level pLevel, BlockPos pPos, int layers, @Nullable MobEffect effect, int amplifier, int range) {
        if (pLevel.isClientSide
                || effect == null)
            return;

        AABB aabb = (new AABB(pPos)).inflate(range).expandTowards(0.0D, pLevel.getHeight(), 0.0D);
        List<LivingEntity> list = pLevel.getEntitiesOfClass(LivingEntity.class, aabb,
                livingEntity -> livingEntity instanceof Player || (livingEntity instanceof OwnableEntity ownableEntity && ownableEntity.getOwner() != null));
        for (LivingEntity livingEntity : list) {
            livingEntity.addEffect(new MobEffectInstance(effect, 240, amplifier, true, true));
        }

    }

    private static double getBeaconRange(Level level, int x, int y, int z, int layers, int amplifier) {
        Map<Block, Integer> blocksCount = new HashMap<>();

        for (int layer = 1; layer <= layers; layer++) {
            int relativeY = y - layer;

            for (int relativeX = x - layer; relativeX <= x + layer; ++relativeX) {
                for (int relativeZ = z - layer; relativeZ <= z + layer; ++relativeZ) {
                    if (level.getBlockState(new BlockPos(relativeX, relativeY, relativeZ)).is(BlockTags.BEACON_BASE_BLOCKS)) {
                        Block block = level.getBlockState(new BlockPos(relativeX, relativeY, relativeZ)).getBlock();
                        blocksCount.merge(block, 1, Integer::sum);
                    }
                }
            }
        }

        double range = 1d;
        for (Map.Entry<Block, Integer> entry : blocksCount.entrySet()) {
            Optional<IdTagValue> optional = BeaconConduit.blocksList
                    .stream()
                    .filter(idTagValue -> idTagValue.id.matchesBlock(entry.getKey()))
                    .findFirst();
            if (optional.isPresent())
                range += optional.get().value * entry.getValue() / layers;
        }

        return range / (amplifier * 0.25f + 1);
    }

    public static void playSound(Level pLevel, BlockPos pPos, SoundEvent pSound) {
        pLevel.playSound(null, pPos, pSound, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }

    public void load(CompoundTag pTag) {
        super.load(pTag);
        this.effect = MobEffect.byId(pTag.getInt("Effect"));
        this.amplifier = pTag.getInt("Amplifier");
        this.timeLeft = pTag.getInt("TimeLeft");
        if (pTag.contains("CustomName", 8)) {
            this.name = Component.Serializer.fromJson(pTag.getString("CustomName"));
        }
    }

    protected void saveAdditional(CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.putInt("Effect", MobEffect.getIdFromNullable(this.effect));
        pTag.putInt("Amplifier", this.amplifier);
        pTag.putInt("TimeLeft", this.timeLeft);
        pTag.putInt("Levels", this.layers);
        if (this.name != null) {
            pTag.putString("CustomName", Component.Serializer.toJson(this.name));
        }
    }

    /**
     * Sets the custom name for this beacon.
     */
    public void setCustomName(@Nullable Component pName) {
        this.name = pName;
    }

    @Nullable
    public Component getCustomName() {
        return this.name;
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable(InsaneSO.MOD_ID + ".container.beacon");
    }

    @Override
    protected AbstractContainerMenu createMenu(int pContainerId, Inventory pInventory) {
        return new ISOBeaconMenu(pContainerId, pInventory, this, this.dataAccess, ContainerLevelAccess.create(this.level, this.getBlockPos()));
    }

    public Component getDisplayName() {
        return this.getName();
    }

    public Component getName() {
        return this.name != null ? this.name : DEFAULT_NAME;
    }

    public void setLevel(Level pLevel) {
        super.setLevel(pLevel);
        this.vanillaBeacon.setLevel(pLevel);
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        //return new int[] {0};
        return new int[] {};
    }

    @Override
    public boolean canPlaceItemThroughFace(int pIndex, ItemStack pItemStack, @Nullable Direction side) {
        return false;
        /*if (!pItemStack.is(ItemTags.BEACON_PAYMENT_ITEMS))
            return false;

        return side != Direction.DOWN;*/
    }

    @Override
    public boolean canTakeItemThroughFace(int pIndex, ItemStack pStack, Direction side) {
        return false;
        //return side == Direction.DOWN;
    }

    @Override
    public int getContainerSize() {
        return SLOT_COUNT;
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack itemstack : this.items) {
            if (!itemstack.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack getItem(int pSlot) {
        return this.items.get(pSlot);
    }

    @Override
    public ItemStack removeItem(int pSlot, int pAmount) {
        return ContainerHelper.removeItem(this.items, pSlot, pAmount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int pSlot) {
        return ContainerHelper.takeItem(this.items, pSlot);
    }

    @Override
    public void setItem(int pSlot, ItemStack pStack) {
        this.items.set(pSlot, pStack);
        if (pStack.getCount() > this.getMaxStackSize()) {
            pStack.setCount(this.getMaxStackSize());
        }
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return Container.stillValidBlockEntity(this, pPlayer);
    }

    @Override
    public void clearContent() {
        this.items.clear();
    }

    @Override
    public void fillStackedContents(StackedContents pContents) {
        for(ItemStack itemstack : this.items) {
            pContents.accountStack(itemstack);
        }
    }
}
