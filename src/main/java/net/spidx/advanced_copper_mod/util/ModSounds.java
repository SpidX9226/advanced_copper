package net.spidx.advanced_copper_mod.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, AdvancedCopperMod.MOD_ID);

    public static final Supplier<SoundEvent> BATTERY_CHARGE = register("block.copper_battery.charge");
    public static final Supplier<SoundEvent> BATTERY_DISCHARGE = register("block.copper_battery.discharge");
    public static final Supplier<SoundEvent> BATTERY_STRIKE = register("block.copper_battery.strike");
    public static final Supplier<SoundEvent> BATTERY_SHOCK = register("block.copper_battery.shock");
    public static final Supplier<SoundEvent> BATTERY_HUM = register("block.copper_battery.hum");

    private static Supplier<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(AdvancedCopperMod.MOD_ID, name)));
    }
}
