package net.spidx.advanced_copper_mod.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModTags {
    /** Blocks that stone tools can't harvest, but copper tools can. */
    public static final TagKey<Block> NEEDS_COPPER_TOOL = block("needs_copper_tool");
    public static final TagKey<Block> INCORRECT_FOR_COPPER_TOOL = block("incorrect_for_copper_tool");

    private static TagKey<Block> block(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(AdvancedCopperMod.MOD_ID, name));
    }
}
