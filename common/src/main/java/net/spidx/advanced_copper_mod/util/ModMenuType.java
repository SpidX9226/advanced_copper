package net.spidx.advanced_copper_mod.util;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.custom.ProductionFurnaceMenu;

public class ModMenuType {
    public static final DeferredRegister<MenuType<?>> MENU_TYPE = DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.MENU);

    public static final RegistrySupplier<MenuType<ProductionFurnaceMenu>> PRODUCTION_FURNACE = MENU_TYPE.register(
            "production_furnace", () -> new MenuType<>(ProductionFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );
}
