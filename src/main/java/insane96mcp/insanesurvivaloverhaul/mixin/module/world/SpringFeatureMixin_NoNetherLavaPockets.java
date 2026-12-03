package insane96mcp.insanesurvivaloverhaul.mixin.module.world;

import insane96mcp.insanelib.core.feature.Feature;
import insane96mcp.insanesurvivaloverhaul.module.world.NoNetherLavaPockets;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.SpringFeature;
import net.minecraft.world.level.levelgen.feature.configurations.SpringConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpringFeature.class)
public abstract class SpringFeatureMixin_NoNetherLavaPockets {
    /**
     * Prevents the generation of the lava springs hidden in the Nether's netherrack.
     */
    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void insanesurvivaloverhaul$place(FeaturePlaceContext<SpringConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
        if (Feature.isEnabled(NoNetherLavaPockets.class) && NoNetherLavaPockets.isLavaPocket(context.config()))
            cir.setReturnValue(false);
    }

}
