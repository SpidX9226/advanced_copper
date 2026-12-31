package net.spidx.advanced_copper_mod.util;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.DATA_COMPONENT_TYPE);

    /** Charge stored in a copper battery item. */
    public static final RegistrySupplier<DataComponentType<Integer>> CHARGE = DATA_COMPONENTS.register("charge",
            () -> DataComponentType.<Integer>builder().persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT).build());
}
