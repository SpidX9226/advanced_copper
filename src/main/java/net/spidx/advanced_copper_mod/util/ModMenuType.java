package net.spidx.advanced_copper_mod.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.custom.ProductionFurnaceMenu;

import java.util.function.Supplier;

public class ModMenuType {
    public static final DeferredRegister<MenuType<?>> MENU_TYPE = DeferredRegister.create(Registries.MENU, AdvancedCopperMod.MOD_ID);

    public static final Supplier<MenuType<ProductionFurnaceMenu>> PRODUCTION_FURNACE = MENU_TYPE.register(
            "production_furnace", () -> new MenuType<>(ProductionFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );
}
