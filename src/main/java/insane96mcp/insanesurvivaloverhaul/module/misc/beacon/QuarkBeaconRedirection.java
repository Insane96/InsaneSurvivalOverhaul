package insane96mcp.insanesurvivaloverhaul.module.misc.beacon;

import org.violetmoon.quark.content.tools.module.BeaconRedirectionModule;
import org.violetmoon.quark.content.world.module.CorundumModule;

/**
 * Quark integration: Quark's Beacon Redirection already works on ISO's Beacon, as its beam is handled by a vanilla
 * Beacon. This only reads Quark's config for the EMI info. Only loaded if Quark is installed.
 */
public class QuarkBeaconRedirection {
    public static boolean isEnabled() {
        return BeaconRedirectionModule.staticEnabled;
    }

    public static boolean usesCorundum() {
        return CorundumModule.staticEnabled;
    }
}
