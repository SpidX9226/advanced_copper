package net.spidx.advanced_copper_mod.util;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.SOUND_EVENT);

    public static final RegistrySupplier<SoundEvent> BATTERY_CHARGE = register("block.copper_battery.charge");
    public static final RegistrySupplier<SoundEvent> BATTERY_DISCHARGE = register("block.copper_battery.discharge");
    public static final RegistrySupplier<SoundEvent> BATTERY_STRIKE = register("block.copper_battery.strike");
    public static final RegistrySupplier<SoundEvent> BATTERY_SHOCK = register("block.copper_battery.shock");
    public static final RegistrySupplier<SoundEvent> BATTERY_HUM = register("block.copper_battery.hum");

    private static RegistrySupplier<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(AdvancedCopperMod.MOD_ID, name)));
    }
}
