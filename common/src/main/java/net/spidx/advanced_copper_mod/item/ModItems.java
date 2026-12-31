package net.spidx.advanced_copper_mod.item;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;
import net.spidx.advanced_copper_mod.block.ModBlocks;
import net.spidx.advanced_copper_mod.item.custom.CopperBatteryItem;
import net.spidx.advanced_copper_mod.item.custom.ModFoods;
import net.spidx.advanced_copper_mod.item.custom.ModToolMaterials;
import net.spidx.advanced_copper_mod.item.custom.WaxedatorItem;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.ITEM);

    // INGOTS
    public static final RegistrySupplier<Item> EXPOSED_COPPER_INGOT = ITEMS.register("exposed_copper_ingot", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> WEATHERED_COPPER_INGOT = ITEMS.register("weathered_copper_ingot", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_INGOT = ITEMS.register("oxidized_copper_ingot", () -> new Item(new Item.Properties()));

    // NUGGETS
    public static final RegistrySupplier<Item> COPPER_NUGGET = ITEMS.register("copper_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> EXPOSED_COPPER_NUGGET = ITEMS.register("exposed_copper_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> WEATHERED_COPPER_NUGGET = ITEMS.register("weathered_copper_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_NUGGET = ITEMS.register("oxidized_copper_nugget", () -> new Item(new Item.Properties()));

    public static final RegistrySupplier<Item> WAXEDATOR = ITEMS.register("waxedator", () -> new WaxedatorItem(new Item.Properties()));
    public static final RegistrySupplier<Item> RABBIT_STEW_IN_COPPER = ITEMS.register("rabbit_stew_in_copper", () -> new Item(new Item.Properties().food(ModFoods.RABBIT_STEW_IN_COPPER)));

    // TOOLS
    public static final RegistrySupplier<Item> COPPER_SWORD = sword("copper_sword", ModToolMaterials.COPPER_MATERIAL);
    public static final RegistrySupplier<Item> COPPER_PICKAXE = pickaxe("copper_pickaxe", ModToolMaterials.COPPER_MATERIAL);
    public static final RegistrySupplier<Item> COPPER_AXE = axe("copper_axe", ModToolMaterials.COPPER_MATERIAL);
    public static final RegistrySupplier<Item> COPPER_SHOVEL = shovel("copper_shovel", ModToolMaterials.COPPER_MATERIAL);
    public static final RegistrySupplier<Item> COPPER_HOE = hoe("copper_hoe", ModToolMaterials.COPPER_MATERIAL);

    public static final RegistrySupplier<Item> EXPOSED_COPPER_SWORD = sword("exposed_copper_sword", ModToolMaterials.EXPOSED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> EXPOSED_COPPER_PICKAXE = pickaxe("exposed_copper_pickaxe", ModToolMaterials.EXPOSED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> EXPOSED_COPPER_AXE = axe("exposed_copper_axe", ModToolMaterials.EXPOSED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> EXPOSED_COPPER_SHOVEL = shovel("exposed_copper_shovel", ModToolMaterials.EXPOSED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> EXPOSED_COPPER_HOE = hoe("exposed_copper_hoe", ModToolMaterials.EXPOSED_COPPER_MATERIAL);

    public static final RegistrySupplier<Item> WEATHERED_COPPER_SWORD = sword("weathered_copper_sword", ModToolMaterials.WEATHERED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> WEATHERED_COPPER_PICKAXE = pickaxe("weathered_copper_pickaxe", ModToolMaterials.WEATHERED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> WEATHERED_COPPER_AXE = axe("weathered_copper_axe", ModToolMaterials.WEATHERED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> WEATHERED_COPPER_SHOVEL = shovel("weathered_copper_shovel", ModToolMaterials.WEATHERED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> WEATHERED_COPPER_HOE = hoe("weathered_copper_hoe", ModToolMaterials.WEATHERED_COPPER_MATERIAL);

    public static final RegistrySupplier<Item> OXIDIZED_COPPER_SWORD = sword("oxidized_copper_sword", ModToolMaterials.OXIDIZED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_PICKAXE = pickaxe("oxidized_copper_pickaxe", ModToolMaterials.OXIDIZED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_AXE = axe("oxidized_copper_axe", ModToolMaterials.OXIDIZED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_SHOVEL = shovel("oxidized_copper_shovel", ModToolMaterials.OXIDIZED_COPPER_MATERIAL);
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_HOE = hoe("oxidized_copper_hoe", ModToolMaterials.OXIDIZED_COPPER_MATERIAL);

    // BLOCK ITEMS
    public static final RegistrySupplier<Item> PRODUCTION_FURNACE = block("production_furnace", ModBlocks.PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> EXPOSED_PRODUCTION_FURNACE = block("exposed_production_furnace", ModBlocks.EXPOSED_PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> WEATHERED_PRODUCTION_FURNACE = block("weathered_production_furnace", ModBlocks.WEATHERED_PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> OXIDIZED_PRODUCTION_FURNACE = block("oxidized_production_furnace", ModBlocks.OXIDIZED_PRODUCTION_FURNACE_BLOCK);

    public static final RegistrySupplier<Item> WAXED_PRODUCTION_FURNACE = block("waxed_production_furnace", ModBlocks.WAXED_PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> WAXED_EXPOSED_PRODUCTION_FURNACE = block("waxed_exposed_production_furnace", ModBlocks.WAXED_EXPOSED_PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> WAXED_WEATHERED_PRODUCTION_FURNACE = block("waxed_weathered_production_furnace", ModBlocks.WAXED_WEATHERED_PRODUCTION_FURNACE_BLOCK);
    public static final RegistrySupplier<Item> WAXED_OXIDIZED_PRODUCTION_FURNACE = block("waxed_oxidized_production_furnace", ModBlocks.WAXED_OXIDIZED_PRODUCTION_FURNACE_BLOCK);

    public static final RegistrySupplier<Item> COPPER_BATTERY = ITEMS.register("copper_battery",
            () -> new CopperBatteryItem(ModBlocks.COPPER_BATTERY_BLOCK.get(), new Item.Properties()));

    public static final RegistrySupplier<Item> COPPER_BARS = block("copper_bars", ModBlocks.COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> EXPOSED_COPPER_BARS = block("exposed_copper_bars", ModBlocks.EXPOSED_COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> WEATHERED_COPPER_BARS = block("weathered_copper_bars", ModBlocks.WEATHERED_COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> OXIDIZED_COPPER_BARS = block("oxidized_copper_bars", ModBlocks.OXIDIZED_COPPER_BARS_BLOCK);

    public static final RegistrySupplier<Item> WAXED_COPPER_BARS = block("waxed_copper_bars", ModBlocks.WAXED_COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> WAXED_EXPOSED_COPPER_BARS = block("waxed_exposed_copper_bars", ModBlocks.WAXED_EXPOSED_COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> WAXED_WEATHERED_COPPER_BARS = block("waxed_weathered_copper_bars", ModBlocks.WAXED_WEATHERED_COPPER_BARS_BLOCK);
    public static final RegistrySupplier<Item> WAXED_OXIDIZED_COPPER_BARS = block("waxed_oxidized_copper_bars", ModBlocks.WAXED_OXIDIZED_COPPER_BARS_BLOCK);

    private static RegistrySupplier<Item> sword(String name, Tier tier) {
        return ITEMS.register(name, () -> new SwordItem(tier, new Item.Properties().attributes(SwordItem.createAttributes(tier, 3, -2.4f))));
    }

    private static RegistrySupplier<Item> pickaxe(String name, Tier tier) {
        return ITEMS.register(name, () -> new PickaxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 1.0f, -2.8f))));
    }

    private static RegistrySupplier<Item> axe(String name, Tier tier) {
        return ITEMS.register(name, () -> new AxeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 6.5f, -3.2f))));
    }

    private static RegistrySupplier<Item> shovel(String name, Tier tier) {
        return ITEMS.register(name, () -> new ShovelItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 1.5f, -3.2f))));
    }

    private static RegistrySupplier<Item> hoe(String name, Tier tier) {
        return ITEMS.register(name, () -> new HoeItem(tier, new Item.Properties().attributes(DiggerItem.createAttributes(tier, 0.0f, -3.0f))));
    }

    private static RegistrySupplier<Item> block(String name, RegistrySupplier<? extends Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}
