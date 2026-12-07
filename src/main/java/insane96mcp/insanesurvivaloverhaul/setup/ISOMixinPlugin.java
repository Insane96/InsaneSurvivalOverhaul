package insane96mcp.insanesurvivaloverhaul.setup;

import net.neoforged.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Skips the mixins that can't be applied when other mods replace the same code.
 */
public class ISOMixinPlugin implements IMixinConfigPlugin {
    private static final String MIXIN_PACKAGE = "insane96mcp.insanesurvivaloverhaul.mixin.";

    /**
     * Mixins skipped when the mod with the given id is loaded.
     */
    private static final Map<String, String> INCOMPATIBLE_MIXINS = Map.of(
            // Railcraft Reborn overwrites MinecartFurnace#interact, already accepting any fuel and giving back the container
            MIXIN_PACKAGE + "module.movement.minecarts.MinecartFurnaceMixin_Minecarts", ModIds.RAILCRAFT
    );

    @Override
    public void onLoad(String mixinPackage) {

    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String modId = INCOMPATIBLE_MIXINS.get(mixinClassName);
        return modId == null || LoadingModList.get().getModFileById(modId) == null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {

    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }
}
