package net.spidx.advanced_copper_mod;

import net.minecraft.resources.ResourceLocation;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.block.ModBlocks;
import net.spidx.advanced_copper_mod.event.ModEvents;
import net.spidx.advanced_copper_mod.item.ModCreativeModTabs;
import net.spidx.advanced_copper_mod.item.ModItems;
import net.spidx.advanced_copper_mod.util.ModDataComponents;
import net.spidx.advanced_copper_mod.util.ModMenuType;
import net.spidx.advanced_copper_mod.util.ModRecipeSerializer;
import net.spidx.advanced_copper_mod.util.ModRecipeType;
import net.spidx.advanced_copper_mod.util.ModSounds;

/** Code shared by both loaders. Called from AdvancedCopperFabric and AdvancedCopperNeoForge. */
public final class AdvancedCopperMod {
    public static final String MOD_ID = "advanced_copper";

    private AdvancedCopperMod() {
    }

    public static void init() {
        // Fabric creates the objects right here, so blocks must come before everything that uses them.
        ModBlocks.BLOCKS.register();
        ModBlockEntities.BLOCK_ENTITY_TYPES.register();
        ModSounds.SOUND_EVENTS.register();
        ModDataComponents.DATA_COMPONENTS.register();
        ModItems.ITEMS.register();
        ModCreativeModTabs.CREATIVE_MODE_TAB.register();
        ModRecipeType.RECIPE_TYPE.register();
        ModRecipeSerializer.RECIPE_SERIALIZER.register();
        ModMenuType.MENU_TYPE.register();

        ModEvents.register();
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
