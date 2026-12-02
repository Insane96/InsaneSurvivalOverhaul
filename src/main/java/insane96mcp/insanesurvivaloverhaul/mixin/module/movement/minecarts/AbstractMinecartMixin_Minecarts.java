package insane96mcp.insanesurvivaloverhaul.mixin.module.movement.minecarts;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.ISOPoweredRail;
import insane96mcp.insanesurvivaloverhaul.module.movement.minecarts.Minecarts;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.extensions.IAbstractMinecartExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractMinecart.class)
public abstract class AbstractMinecartMixin_Minecarts extends Entity implements IAbstractMinecartExtension {

    @Unique
    private int insanesurvivaloverhaul$movementSteps = 1;
    @Unique
    private int insanesurvivaloverhaul$movementStep = 1;

    public AbstractMinecartMixin_Minecarts(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    /**
     * Splits the movement on rails of fast minecarts in multiple steps, re-checking the rail at each one, to not get
     * stuck on slopes and curves. Gravity and movement are split between the steps, while braking (first step),
     * friction and acceleration (last step) are applied only in one, as they're meant to be applied once per tick.
     */
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;moveAlongTrack(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V"))
    private void insanesurvivaloverhaul$splitMovement(AbstractMinecart instance, BlockPos pos, BlockState state, Operation<Void> original) {
        int steps = Minecarts.getMovementSteps(instance);
        this.insanesurvivaloverhaul$movementSteps = steps;
        for (int step = 1; step <= steps; step++) {
            this.insanesurvivaloverhaul$movementStep = step;
            original.call(instance, pos, state);
            if (step == steps || this.isRemoved())
                break;
            pos = this.getCurrentRailPosition();
            state = this.level().getBlockState(pos);
            if (!BaseRailBlock.isRail(state))
                break;
        }
        this.insanesurvivaloverhaul$movementSteps = 1;
        this.insanesurvivaloverhaul$movementStep = 1;
    }

    /**
     * Splits the movement between the steps.
     */
    @WrapOperation(method = "moveMinecartOnRail", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"), remap = false)
    private void insanesurvivaloverhaul$stepMovement(AbstractMinecart instance, MoverType moverType, Vec3 movement, Operation<Void> original) {
        original.call(instance, moverType, this.insanesurvivaloverhaul$movementSteps == 1 ? movement : movement.scale(1d / this.insanesurvivaloverhaul$movementSteps));
    }

    /**
     * Splits the gravity on slopes between the steps.
     */
    @ModifyExpressionValue(method = "moveAlongTrack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;getSlopeAdjustment()D"))
    private double insanesurvivaloverhaul$stepSlopeAdjustment(double slopeAdjustment) {
        return slopeAdjustment / this.insanesurvivaloverhaul$movementSteps;
    }

    /**
     * Applies friction only once per tick.
     */
    @WrapWithCondition(method = "moveAlongTrack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;applyNaturalSlowdown()V"))
    private boolean insanesurvivaloverhaul$frictionOnLastStep(AbstractMinecart instance) {
        return this.insanesurvivaloverhaul$movementStep == this.insanesurvivaloverhaul$movementSteps;
    }

    /**
     * Applies braking of unpowered powered rails only once per tick.
     */
    @ModifyExpressionValue(method = "moveAlongTrack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;shouldDoRailFunctions()Z", ordinal = 0))
    private boolean insanesurvivaloverhaul$brakeOnFirstStep(boolean shouldDoRailFunctions) {
        return shouldDoRailFunctions && this.insanesurvivaloverhaul$movementStep == 1;
    }

    /**
     * Calls onMinecartPass and applies acceleration of powered rails only once per tick.
     */
    @ModifyExpressionValue(method = "moveAlongTrack", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;shouldDoRailFunctions()Z", ordinal = 1),
            @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart;shouldDoRailFunctions()Z", ordinal = 2)
    })
    private boolean insanesurvivaloverhaul$railFunctionsOnLastStep(boolean shouldDoRailFunctions) {
        return shouldDoRailFunctions && this.insanesurvivaloverhaul$movementStep == this.insanesurvivaloverhaul$movementSteps;
    }

    @ModifyExpressionValue(method = "moveAlongTrack", at = @At(value = "CONSTANT", args = "doubleValue=0.06"))
    private double insanesurvivaloverhaul$preventAcceleration(double acceleration, BlockPos pos, BlockState state) {
        if (!Feature.isEnabled(Minecarts.class))
            return acceleration;
        BaseRailBlock baserailblock = (BaseRailBlock) state.getBlock();
        float railMaxSpeed = baserailblock.getRailMaxSpeed(state, this.level(), pos, (AbstractMinecart) (Object) this);
        if (this.getDeltaMovement().horizontalDistance() >= railMaxSpeed)
            return 0f;
        else if (baserailblock instanceof ISOPoweredRail ISOPoweredRail)
            return ISOPoweredRail.getRailAcceleration(state, this.level(), pos, (AbstractMinecart) (Object) this);
        return acceleration;
    }

    /**
     * Uses the same friction for minecarts with (0.997) and without (0.96) passengers.
     */
    @ModifyExpressionValue(method = "applyNaturalSlowdown", at = {@At(value = "CONSTANT", args = "doubleValue=0.997"), @At(value = "CONSTANT", args = "doubleValue=0.96")})
    private double insanesurvivaloverhaul$uniformFriction(double friction) {
        return Minecarts.hasUniformSpeed((AbstractMinecart) (Object) this) ? Minecarts.uniformSpeedRetention : friction;
    }

    /**
     * Removes the 25% movement reduction of minecarts with passengers.
     */
    @ModifyExpressionValue(method = "moveMinecartOnRail", at = @At(value = "CONSTANT", args = "doubleValue=0.75"), remap = false)
    private double insanesurvivaloverhaul$noPassengerSlowdown(double multiplier) {
        return Minecarts.hasUniformSpeed((AbstractMinecart) (Object) this) ? 1d : multiplier;
    }

    /**
     * Increases the max speed on normal rails.
     */
    @WrapOperation(method = "getMaxSpeedWithRail", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BaseRailBlock;getRailMaxSpeed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/vehicle/AbstractMinecart;)F"), remap = false)
    public float insanesurvivaloverhaul$railMaxSpeed(BaseRailBlock instance, BlockState blockState, Level level, BlockPos blockPos, AbstractMinecart abstractMinecart, Operation<Float> original) {
        if (!Feature.isEnabled(Minecarts.class))
            return original.call(instance, blockState, level, blockPos, abstractMinecart);
        BlockPos pos = this.getCurrentRailPosition();
        BlockState state = this.level().getBlockState(pos);
        if (!state.is(Blocks.RAIL))
            return original.call(instance, blockState, level, blockPos, abstractMinecart);
        return 0.7f;
    }
}
