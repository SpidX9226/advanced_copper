package net.spidx.advanced_copper_mod.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.spidx.advanced_copper_mod.client.AdvancedCopperModClient;
import net.spidx.advanced_copper_mod.client.ProductionFurnaceScreen;
import net.spidx.advanced_copper_mod.util.ModMenuType;

public final class AdvancedCopperFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AdvancedCopperModClient.init();
        MenuScreens.register(ModMenuType.PRODUCTION_FURNACE.get(), ProductionFurnaceScreen::new);
    }
}
