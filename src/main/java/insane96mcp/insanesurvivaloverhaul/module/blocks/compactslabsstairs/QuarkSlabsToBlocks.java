package insane96mcp.insanesurvivaloverhaul.module.blocks.compactslabsstairs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import org.violetmoon.quark.content.tweaks.module.SlabsToBlocksModule;

/**
 * Quark integration: Quark's Slabs to Blocks finds which block a slab is made of by looking for recipes with 3 equal
 * blocks in a row, so it doesn't see the compact ones. This tells Quark directly. Quark empties its list only when a
 * reload starts, so what's added after the recipes are loaded stays. Only loaded if Quark is installed.
 */
public class QuarkSlabsToBlocks {
	public static void add(Item slab, Item block) {
		if (!SlabsToBlocksModule.bannedSlabs.contains(BuiltInRegistries.ITEM.getKey(slab).toString()))
			SlabsToBlocksModule.recipes.put(slab, block);
	}
}
