package net.spidx.advanced_copper_mod.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;

@Mod(AdvancedCopperMod.MOD_ID)
public final class AdvancedCopperNeoForge {
    public AdvancedCopperNeoForge(IEventBus modEventBus) {
        AdvancedCopperMod.init();
        modEventBus.addListener(AdvancedCopperNeoForge::registerCapabilities);
    }

    /** Lets pipes and other modded item transport access the furnace. Fabric API does this for all containers by itself. */
    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.PRODUCTION_FURNACE_BLOCK_ENTITY.get(),
                (furnace, side) -> side == null ? new InvWrapper(furnace) : new SidedInvWrapper(furnace, side)
        );
    }
}
