package net.spidx.advanced_copper_mod.block;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.custom.CopperBarsBlock;
import net.spidx.advanced_copper_mod.block.custom.CopperBatteryBlock;
import net.spidx.advanced_copper_mod.block.custom.ProductionFurnaceBlock;
import net.spidx.advanced_copper_mod.block.custom.WeatheredProductionFurnaceBlock;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.BLOCK);

    public static final RegistrySupplier<WeatheredProductionFurnaceBlock> PRODUCTION_FURNACE_BLOCK = furnace("production_furnace", WeatherState.UNAFFECTED);
    public static final RegistrySupplier<WeatheredProductionFurnaceBlock> EXPOSED_PRODUCTION_FURNACE_BLOCK = furnace("exposed_production_furnace", WeatherState.EXPOSED);
    public static final RegistrySupplier<WeatheredProductionFurnaceBlock> WEATHERED_PRODUCTION_FURNACE_BLOCK = furnace("weathered_production_furnace", WeatherState.WEATHERED);
    public static final RegistrySupplier<WeatheredProductionFurnaceBlock> OXIDIZED_PRODUCTION_FURNACE_BLOCK = furnace("oxidized_production_furnace", WeatherState.OXIDIZED);

    public static final RegistrySupplier<ProductionFurnaceBlock> WAXED_PRODUCTION_FURNACE_BLOCK = waxedFurnace("waxed_production_furnace");
    public static final RegistrySupplier<ProductionFurnaceBlock> WAXED_EXPOSED_PRODUCTION_FURNACE_BLOCK = waxedFurnace("waxed_exposed_production_furnace");
    public static final RegistrySupplier<ProductionFurnaceBlock> WAXED_WEATHERED_PRODUCTION_FURNACE_BLOCK = waxedFurnace("waxed_weathered_production_furnace");
    public static final RegistrySupplier<ProductionFurnaceBlock> WAXED_OXIDIZED_PRODUCTION_FURNACE_BLOCK = waxedFurnace("waxed_oxidized_production_furnace");

    public static final RegistrySupplier<CopperBatteryBlock> COPPER_BATTERY_BLOCK = BLOCKS.register("copper_battery",
            () -> new CopperBatteryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK)
                    .lightLevel(state -> state.getValue(CopperBatteryBlock.CHARGE_LEVEL) * 2)));

    public static final RegistrySupplier<CopperBarsBlock> COPPER_BARS_BLOCK = bars("copper_bars", WeatherState.UNAFFECTED);
    public static final RegistrySupplier<CopperBarsBlock> EXPOSED_COPPER_BARS_BLOCK = bars("exposed_copper_bars", WeatherState.EXPOSED);
    public static final RegistrySupplier<CopperBarsBlock> WEATHERED_COPPER_BARS_BLOCK = bars("weathered_copper_bars", WeatherState.WEATHERED);
    public static final RegistrySupplier<CopperBarsBlock> OXIDIZED_COPPER_BARS_BLOCK = bars("oxidized_copper_bars", WeatherState.OXIDIZED);

    public static final RegistrySupplier<IronBarsBlock> WAXED_COPPER_BARS_BLOCK = waxedBars("waxed_copper_bars");
    public static final RegistrySupplier<IronBarsBlock> WAXED_EXPOSED_COPPER_BARS_BLOCK = waxedBars("waxed_exposed_copper_bars");
    public static final RegistrySupplier<IronBarsBlock> WAXED_WEATHERED_COPPER_BARS_BLOCK = waxedBars("waxed_weathered_copper_bars");
    public static final RegistrySupplier<IronBarsBlock> WAXED_OXIDIZED_COPPER_BARS_BLOCK = waxedBars("waxed_oxidized_copper_bars");

    private static RegistrySupplier<WeatheredProductionFurnaceBlock> furnace(String name, WeatherState state) {
        return BLOCKS.register(name, () -> new WeatheredProductionFurnaceBlock(state, BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)));
    }

    private static RegistrySupplier<ProductionFurnaceBlock> waxedFurnace(String name) {
        return BLOCKS.register(name, () -> new ProductionFurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BLAST_FURNACE)));
    }

    private static RegistrySupplier<CopperBarsBlock> bars(String name, WeatherState state) {
        return BLOCKS.register(name, () -> new CopperBarsBlock(state, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS)));
    }

    private static RegistrySupplier<IronBarsBlock> waxedBars(String name) {
        return BLOCKS.register(name, () -> new WaxedCopperBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS)));
    }

    /** Only exists because the constructor of {@link IronBarsBlock} is protected. */
    private static class WaxedCopperBarsBlock extends IronBarsBlock {
        private WaxedCopperBarsBlock(Properties properties) {
            super(properties);
        }
    }
}
