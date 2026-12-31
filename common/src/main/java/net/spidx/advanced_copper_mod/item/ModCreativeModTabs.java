package net.spidx.advanced_copper_mod.item;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> ADVANCED_COPPER_TAB = CREATIVE_MODE_TAB.register("advanced_copper_tab",
            () -> CreativeTabRegistry.create(tab -> tab
                    .icon(() -> new ItemStack(ModItems.OXIDIZED_COPPER_INGOT.get()))
                    .title(Component.translatable("creative_tab.advanced_copper.advanced_copper_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(Items.COPPER_INGOT);
                        output.accept(ModItems.EXPOSED_COPPER_INGOT.get());
                        output.accept(ModItems.WEATHERED_COPPER_INGOT.get());
                        output.accept(ModItems.OXIDIZED_COPPER_INGOT.get());

                        output.accept(ModItems.COPPER_NUGGET.get());
                        output.accept(ModItems.EXPOSED_COPPER_NUGGET.get());
                        output.accept(ModItems.WEATHERED_COPPER_NUGGET.get());
                        output.accept(ModItems.OXIDIZED_COPPER_NUGGET.get());

                        output.accept(ModItems.WAXEDATOR.get());
                        output.accept(ModItems.RABBIT_STEW_IN_COPPER.get());

                        output.accept(ModItems.COPPER_SWORD.get());
                        output.accept(ModItems.COPPER_PICKAXE.get());
                        output.accept(ModItems.COPPER_AXE.get());
                        output.accept(ModItems.COPPER_SHOVEL.get());
                        output.accept(ModItems.COPPER_HOE.get());

                        output.accept(ModItems.EXPOSED_COPPER_SWORD.get());
                        output.accept(ModItems.EXPOSED_COPPER_PICKAXE.get());
                        output.accept(ModItems.EXPOSED_COPPER_AXE.get());
                        output.accept(ModItems.EXPOSED_COPPER_SHOVEL.get());
                        output.accept(ModItems.EXPOSED_COPPER_HOE.get());

                        output.accept(ModItems.WEATHERED_COPPER_SWORD.get());
                        output.accept(ModItems.WEATHERED_COPPER_PICKAXE.get());
                        output.accept(ModItems.WEATHERED_COPPER_AXE.get());
                        output.accept(ModItems.WEATHERED_COPPER_SHOVEL.get());
                        output.accept(ModItems.WEATHERED_COPPER_HOE.get());

                        output.accept(ModItems.OXIDIZED_COPPER_SWORD.get());
                        output.accept(ModItems.OXIDIZED_COPPER_PICKAXE.get());
                        output.accept(ModItems.OXIDIZED_COPPER_AXE.get());
                        output.accept(ModItems.OXIDIZED_COPPER_SHOVEL.get());
                        output.accept(ModItems.OXIDIZED_COPPER_HOE.get());

                        output.accept(ModItems.PRODUCTION_FURNACE.get());
                        output.accept(ModItems.EXPOSED_PRODUCTION_FURNACE.get());
                        output.accept(ModItems.WEATHERED_PRODUCTION_FURNACE.get());
                        output.accept(ModItems.OXIDIZED_PRODUCTION_FURNACE.get());

                        output.accept(ModItems.WAXED_PRODUCTION_FURNACE.get());
                        output.accept(ModItems.WAXED_EXPOSED_PRODUCTION_FURNACE.get());
                        output.accept(ModItems.WAXED_WEATHERED_PRODUCTION_FURNACE.get());
                        output.accept(ModItems.WAXED_OXIDIZED_PRODUCTION_FURNACE.get());

                        output.accept(ModItems.COPPER_BATTERY.get());

                        output.accept(ModItems.COPPER_BARS.get());
                        output.accept(ModItems.EXPOSED_COPPER_BARS.get());
                        output.accept(ModItems.WEATHERED_COPPER_BARS.get());
                        output.accept(ModItems.OXIDIZED_COPPER_BARS.get());

                        output.accept(ModItems.WAXED_COPPER_BARS.get());
                        output.accept(ModItems.WAXED_EXPOSED_COPPER_BARS.get());
                        output.accept(ModItems.WAXED_WEATHERED_COPPER_BARS.get());
                        output.accept(ModItems.WAXED_OXIDIZED_COPPER_BARS.get());
                    })));
}
