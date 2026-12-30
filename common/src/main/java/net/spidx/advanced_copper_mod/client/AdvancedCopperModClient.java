package net.spidx.advanced_copper_mod.client;

import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.renderer.RenderType;
import net.spidx.advanced_copper_mod.block.ModBlocks;

/** Client code shared by both loaders. Runs after all blocks are registered. */
public final class AdvancedCopperModClient {
    private AdvancedCopperModClient() {
    }

    public static void init() {
        // Transparent parts of the bars would be black without this.
        RenderTypeRegistry.register(RenderType.cutoutMipped(),
                ModBlocks.COPPER_BARS_BLOCK.get(),
                ModBlocks.EXPOSED_COPPER_BARS_BLOCK.get(),
                ModBlocks.WEATHERED_COPPER_BARS_BLOCK.get(),
                ModBlocks.OXIDIZED_COPPER_BARS_BLOCK.get(),
                ModBlocks.WAXED_COPPER_BARS_BLOCK.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_BARS_BLOCK.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_BARS_BLOCK.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_BARS_BLOCK.get()
        );
    }
}
