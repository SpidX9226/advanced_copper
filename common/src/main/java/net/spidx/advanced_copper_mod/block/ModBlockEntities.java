package net.spidx.advanced_copper_mod.block;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.custom.CopperBatteryBlockEntity;
import net.spidx.advanced_copper_mod.block.custom.ProductionFurnaceBlockEntity;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.BLOCK_ENTITY_TYPE);

    public static final RegistrySupplier<BlockEntityType<ProductionFurnaceBlockEntity>> PRODUCTION_FURNACE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
            "production_furnace_block_entity",
            () -> BlockEntityType.Builder.of(
                    ProductionFurnaceBlockEntity::new,
                    ModBlocks.PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.EXPOSED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.WEATHERED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.OXIDIZED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.WAXED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.WAXED_EXPOSED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.WAXED_WEATHERED_PRODUCTION_FURNACE_BLOCK.get(),
                    ModBlocks.WAXED_OXIDIZED_PRODUCTION_FURNACE_BLOCK.get()
            ).build(null)
    );

    public static final RegistrySupplier<BlockEntityType<CopperBatteryBlockEntity>> COPPER_BATTERY_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register(
            "copper_battery",
            () -> BlockEntityType.Builder.of(CopperBatteryBlockEntity::new, ModBlocks.COPPER_BATTERY_BLOCK.get()).build(null)
    );
}
