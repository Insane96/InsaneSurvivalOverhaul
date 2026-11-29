package insane96mcp.insanesurvivaloverhaul.mixin.module.sleep.tiredness;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import insane96mcp.insanesurvivaloverhaul.module.sleep.tiredness.Tiredness;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Comparator;
import java.util.List;

@Mixin(targets = "net.minecraft.world.entity.monster.Phantom$PhantomAttackPlayerTargetGoal")
public class PhantomAttackPlayerTargetGoalMixin_Tiredness {
    @Shadow @Final
    Phantom this$0;

    /**
     * Phantoms spawned by tiredness ignore non-tired players and pick the others randomly, weighted by their Tired level, instead of picking the highest one
     */
    @WrapOperation(method = "canUse", at = @At(value = "INVOKE", target = "Ljava/util/List;sort(Ljava/util/Comparator;)V"))
    private void insanesurvivaloverhaul$sortTiredTargets(List<Player> players, Comparator<? super Player> comparator, Operation<Void> original) {
        if (!Tiredness.shouldTargetOnlyTired(this.this$0)) {
            original.call(players, comparator);
            return;
        }
        Tiredness.sortPhantomTargets(players, this.this$0.getRandom());
    }

    /**
     * Phantoms spawned by tiredness drop the target when it's no longer tired
     */
    @ModifyReturnValue(method = "canContinueToUse", at = @At("RETURN"))
    private boolean insanesurvivaloverhaul$dropNonTiredTarget(boolean original) {
        if (original
                && Tiredness.shouldTargetOnlyTired(this.this$0)
                && this.this$0.getTarget() instanceof Player player
                && !player.hasEffect(Tiredness.TIRED)) {
            //Other phantom goals keep attacking as long as there's a target
            this.this$0.setTarget(null);
            return false;
        }
        return original;
    }
}
