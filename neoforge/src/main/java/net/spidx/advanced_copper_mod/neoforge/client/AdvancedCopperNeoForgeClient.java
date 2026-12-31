package net.spidx.advanced_copper_mod.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.client.AdvancedCopperModClient;
import net.spidx.advanced_copper_mod.client.ProductionFurnaceScreen;
import net.spidx.advanced_copper_mod.util.ModMenuType;

@Mod(value = AdvancedCopperMod.MOD_ID, dist = Dist.CLIENT)
public final class AdvancedCopperNeoForgeClient {
    public AdvancedCopperNeoForgeClient(IEventBus modEventBus) {
        modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(AdvancedCopperModClient::init));
        modEventBus.addListener((RegisterMenuScreensEvent event) ->
                event.register(ModMenuType.PRODUCTION_FURNACE.get(), ProductionFurnaceScreen::new));
    }
}
