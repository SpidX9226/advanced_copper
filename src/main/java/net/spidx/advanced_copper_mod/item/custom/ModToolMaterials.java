package net.spidx.advanced_copper_mod.item.custom;

import net.minecraft.world.item.ToolMaterial;
import net.neoforged.neoforge.common.Tags;
import net.spidx.advanced_copper_mod.util.ModTags;

public class ModToolMaterials {
    public static final ToolMaterial COPPER_MATERIAL = new ToolMaterial(
            ModTags.INCORRECT_FOR_COPPER_TOOL,
            200,
            5f,
            1.5f,
            16,
            Tags.Items.INGOTS_COPPER
    );
    public static final ToolMaterial EXPOSED_COPPER_MATERIAL = new ToolMaterial(
            ModTags.INCORRECT_FOR_COPPER_TOOL,
            185,
            5.2f,
            1.55f,
            16,
            Tags.Items.INGOTS_COPPER
    );
    public static final ToolMaterial WEATHERED_COPPER_MATERIAL = new ToolMaterial(
            ModTags.INCORRECT_FOR_COPPER_TOOL,
            175,
            5.4f,
            1.6f,
            16,
            Tags.Items.INGOTS_COPPER
    );
    public static final ToolMaterial OXIDIZED_COPPER_MATERIAL = new ToolMaterial(
            ModTags.INCORRECT_FOR_COPPER_TOOL,
            165,
            5.6f,
            1.7f,
            24,
            Tags.Items.INGOTS_COPPER
    );
}
