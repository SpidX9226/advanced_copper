package net.spidx.advanced_copper_mod.fabric;

import dev.architectury.registry.registries.RegistrySupplier;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.world.level.block.Block;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.ModBlocks;

public final class AdvancedCopperFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        AdvancedCopperMod.init();

        // The NeoForge equivalents are the files in neoforge/src/main/resources/data/neoforge/data_maps/block.
        oxidizes(ModBlocks.PRODUCTION_FURNACE_BLOCK, ModBlocks.EXPOSED_PRODUCTION_FURNACE_BLOCK);
        oxidizes(ModBlocks.EXPOSED_PRODUCTION_FURNACE_BLOCK, ModBlocks.WEATHERED_PRODUCTION_FURNACE_BLOCK);
        oxidizes(ModBlocks.WEATHERED_PRODUCTION_FURNACE_BLOCK, ModBlocks.OXIDIZED_PRODUCTION_FURNACE_BLOCK);
        oxidizes(ModBlocks.COPPER_BARS_BLOCK, ModBlocks.EXPOSED_COPPER_BARS_BLOCK);
        oxidizes(ModBlocks.EXPOSED_COPPER_BARS_BLOCK, ModBlocks.WEATHERED_COPPER_BARS_BLOCK);
        oxidizes(ModBlocks.WEATHERED_COPPER_BARS_BLOCK, ModBlocks.OXIDIZED_COPPER_BARS_BLOCK);

        waxes(ModBlocks.PRODUCTION_FURNACE_BLOCK, ModBlocks.WAXED_PRODUCTION_FURNACE_BLOCK);
        waxes(ModBlocks.EXPOSED_PRODUCTION_FURNACE_BLOCK, ModBlocks.WAXED_EXPOSED_PRODUCTION_FURNACE_BLOCK);
        waxes(ModBlocks.WEATHERED_PRODUCTION_FURNACE_BLOCK, ModBlocks.WAXED_WEATHERED_PRODUCTION_FURNACE_BLOCK);
        waxes(ModBlocks.OXIDIZED_PRODUCTION_FURNACE_BLOCK, ModBlocks.WAXED_OXIDIZED_PRODUCTION_FURNACE_BLOCK);
        waxes(ModBlocks.COPPER_BARS_BLOCK, ModBlocks.WAXED_COPPER_BARS_BLOCK);
        waxes(ModBlocks.EXPOSED_COPPER_BARS_BLOCK, ModBlocks.WAXED_EXPOSED_COPPER_BARS_BLOCK);
        waxes(ModBlocks.WEATHERED_COPPER_BARS_BLOCK, ModBlocks.WAXED_WEATHERED_COPPER_BARS_BLOCK);
        waxes(ModBlocks.OXIDIZED_COPPER_BARS_BLOCK, ModBlocks.WAXED_OXIDIZED_COPPER_BARS_BLOCK);
    }

    private static void oxidizes(RegistrySupplier<? extends Block> from, RegistrySupplier<? extends Block> to) {
        OxidizableBlocksRegistry.registerOxidizableBlockPair(from.get(), to.get());
    }

    private static void waxes(RegistrySupplier<? extends Block> from, RegistrySupplier<? extends Block> to) {
        OxidizableBlocksRegistry.registerWaxableBlockPair(from.get(), to.get());
    }
}
