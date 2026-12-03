package insane96mcp.insanesurvivaloverhaul.mixin.module.movement;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.movement.ILedgeClimber;
import insane96mcp.insanesurvivaloverhaul.module.movement.LedgeClimbing;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin_LedgeClimbing extends Entity {
    public LivingEntityMixin_LedgeClimbing(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    /**
     * While pushing against a ledge that was too high to step up instantly, moves the entity upwards like on a ladder,
     * until its feet reach the top of the ledge. The climb speed scales with the entity's movement speed and input.
     * When the climb (or a jump) goes past the top, the entity is moved back to it and the upward speed left is removed,
     * so it ends on the ledge like when stepping up. Only the position at the end of the tick is rendered, so going past the top is not visible.
     */
    @ModifyReturnValue(method = "handleRelativeFrictionAndCalculateMovement", at = @At("RETURN"))
    private Vec3 insanesurvivaloverhaul$climbLedge(Vec3 original, @Local(argsOnly = true) Vec3 input) {
        ILedgeClimber climber = (ILedgeClimber) this;
        double topY = climber.insanesurvivaloverhaul$getLedgeTopY();
        if (Double.isNaN(topY))
            return original;
        if (!Feature.isEnabled(LedgeClimbing.class)
                || !LedgeClimbing.canClimb(this)) {
            climber.insanesurvivaloverhaul$setLedgeTopY(Double.NaN);
            return original;
        }
        if (this.getY() >= topY - 1.0E-5d) {
            climber.insanesurvivaloverhaul$setLedgeTopY(Double.NaN);
            //Going past the top could have moved the entity over something higher than the ledge, in that case it just lands on it
            if (this.level().noCollision(this, this.getBoundingBox().move(0d, topY - this.getY(), 0d).deflate(1.0E-5d)))
                this.setPos(this.getX(), topY, this.getZ());
            //If not on the ledge yet, travel()'s gravity is negated so the next tick only moves horizontally. Vertical movement is applied
            //first, so the entity would otherwise go below the top and be blocked by the ledge again
            return new Vec3(original.x, this.horizontalCollision ? this.getGravity() : Math.min(original.y, 0d), original.z);
        }
        if (!this.horizontalCollision) {
            climber.insanesurvivaloverhaul$setLedgeTopY(Double.NaN);
            return original;
        }
        this.resetFallDistance();
        return new Vec3(original.x, Math.max(original.y, LedgeClimbing.getClimbSpeed((LivingEntity) (Object) this, input)), original.z);
    }
}
