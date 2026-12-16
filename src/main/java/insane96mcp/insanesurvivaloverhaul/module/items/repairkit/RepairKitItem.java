package insane96mcp.insanesurvivaloverhaul.module.items.repairkit;

import insane96mcp.insanesurvivaloverhaul.setup.ISORegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;

import java.util.Arrays;
import java.util.stream.Collectors;

public class RepairKitItem extends Item {
    public RepairKitItem(Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        String material = stack.get(ISORegistries.REPAIR_KIT_MATERIAL.get());
        if (material == null)
            return super.getName(stack);

        Component materialName;
        if (material.startsWith("#")) {
            // Tag material (e.g. "#minecraft:planks"): use a name for the tag rather than one of the items it
            // covers, since a single kit can be valid for repairing with any of them. In order: the kit's own
            // name for the tag (e.g. "Iron Ingot" for "#c:ingots/iron"), the tag's translation, the tag's path.
            ResourceLocation tagId = ResourceLocation.parse(material.substring(1));
            String kitTagKey = this.getDescriptionId() + ".tag." + tagId.getNamespace() + "." + tagId.getPath().replace('/', '.');
            if (Language.getInstance().has(kitTagKey))
                materialName = Component.translatable(kitTagKey);
            else
                materialName = Component.translatableWithFallback(Tags.getTagTranslationKey(TagKey.create(Registries.ITEM, tagId)), titleCase(tagId.getPath()));
        } else {
            Item materialItem = BuiltInRegistries.ITEM.get(ResourceLocation.parse(material));
            materialName = Component.translatable(materialItem.getDescriptionId());
        }
        return Component.translatable(this.getDescriptionId(stack) + ".material", materialName);
    }

    /**
     * {@code "planks"} -> {@code "Planks"}, {@code "test_tag"} -> {@code "Test Tag"}.
     */
    private static String titleCase(String path) {
        String[] words = path.replace('/', ' ').replace('_', ' ').trim().split("\\s+");
        return Arrays.stream(words)
                .filter(word -> !word.isEmpty())
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }
}
