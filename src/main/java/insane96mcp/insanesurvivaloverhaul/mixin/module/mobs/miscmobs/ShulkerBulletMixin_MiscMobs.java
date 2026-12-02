package insane96mcp.insanesurvivaloverhaul.mixin.module.mobs.miscmobs;

import insane96mcp.insanesurvivaloverhaul.module.mobs.MiscMobs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(ShulkerBullet.class)
public abstract class ShulkerBulletMixin_MiscMobs extends Projectile {
    @Shadow
    @Nullable
    private Entity finalTarget;

    @Shadow
    @Nullable
    private UUID targetId;

    protected ShulkerBulletMixin_MiscMobs(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    /**
     * Makes the bullet lose its target when its shulker dies. Vanilla already makes bullets without a target fall.
     */
    @Inject(method = "tick", at = @At("HEAD"))
    private void insanesurvivaloverhaul$loseTargetOnOwnerDeath(CallbackInfo ci) {
        if (this.level().isClientSide
                || (this.finalTarget == null && this.targetId == null)
                || !MiscMobs.shouldShulkerBulletFall(this.getOwner()))
            return;
        this.finalTarget = null;
        this.targetId = null;
    }
}
