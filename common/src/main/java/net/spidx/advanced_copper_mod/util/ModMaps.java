package net.spidx.advanced_copper_mod.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.spidx.advanced_copper_mod.item.ModItems;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class ModMaps {
    /** Items that oxidize in the inventory and when used on a water cauldron. */
    public static final Map<Item, Item> OXIDATION_MAP = Collections.unmodifiableMap(createOxidationMap());
    /** Items that oxidize when thrown into a water cauldron: everything above and copper blocks. */
    public static final Map<Item, Item> OXIDATION_MAP_FOR_CAULDRON = Collections.unmodifiableMap(createOxidationMapForCauldron());

    /** The reverse of {@link #OXIDATION_MAP}, used by the copper battery. */
    public static final Map<Item, Item> RESTORATION_MAP = OXIDATION_MAP.entrySet().stream()
            .collect(Collectors.toUnmodifiableMap(Map.Entry::getValue, Map.Entry::getKey));
    /** Items that charge the copper battery by oxidizing. Only ingots: nuggets would give 9 times as much charge for the same copper. */
    public static final Map<Item, Item> BATTERY_FUEL_MAP = Map.of(
            Items.COPPER_INGOT, ModItems.EXPOSED_COPPER_INGOT.get(),
            ModItems.EXPOSED_COPPER_INGOT.get(), ModItems.WEATHERED_COPPER_INGOT.get(),
            ModItems.WEATHERED_COPPER_INGOT.get(), ModItems.OXIDIZED_COPPER_INGOT.get());

    private static Map<Item, Item> createOxidationMap() {
        Map<Item, Item> map = new HashMap<>();

        // Ingots
        addOxidationChain(map,
                Items.COPPER_INGOT,
                ModItems.EXPOSED_COPPER_INGOT.get(),
                ModItems.WEATHERED_COPPER_INGOT.get(),
                ModItems.OXIDIZED_COPPER_INGOT.get());

        // Nuggets
        addOxidationChain(map,
                ModItems.COPPER_NUGGET.get(),
                ModItems.EXPOSED_COPPER_NUGGET.get(),
                ModItems.WEATHERED_COPPER_NUGGET.get(),
                ModItems.OXIDIZED_COPPER_NUGGET.get());
        // Tools
        addOxidationChain(map,
                ModItems.COPPER_SWORD.get(),
                ModItems.EXPOSED_COPPER_SWORD.get(),
                ModItems.WEATHERED_COPPER_SWORD.get(),
                ModItems.OXIDIZED_COPPER_SWORD.get());

        addOxidationChain(map,
                ModItems.COPPER_PICKAXE.get(),
                ModItems.EXPOSED_COPPER_PICKAXE.get(),
                ModItems.WEATHERED_COPPER_PICKAXE.get(),
                ModItems.OXIDIZED_COPPER_PICKAXE.get());

        addOxidationChain(map,
                ModItems.COPPER_AXE.get(),
                ModItems.EXPOSED_COPPER_AXE.get(),
                ModItems.WEATHERED_COPPER_AXE.get(),
                ModItems.OXIDIZED_COPPER_AXE.get());

        addOxidationChain(map,
                ModItems.COPPER_SHOVEL.get(),
                ModItems.EXPOSED_COPPER_SHOVEL.get(),
                ModItems.WEATHERED_COPPER_SHOVEL.get(),
                ModItems.OXIDIZED_COPPER_SHOVEL.get());

        addOxidationChain(map,
                ModItems.COPPER_HOE.get(),
                ModItems.EXPOSED_COPPER_HOE.get(),
                ModItems.WEATHERED_COPPER_HOE.get(),
                ModItems.OXIDIZED_COPPER_HOE.get());

        return map;
    }

    private static Map<Item, Item> createOxidationMapForCauldron() {
        Map<Item, Item> map = createOxidationMap();

        // Vanilla blocks
        addOxidationChain(map,
                Items.COPPER_BLOCK,
                Items.EXPOSED_COPPER,
                Items.WEATHERED_COPPER,
                Items.OXIDIZED_COPPER);
        addOxidationChain(map,
                Items.COPPER_GRATE,
                Items.EXPOSED_COPPER_GRATE,
                Items.WEATHERED_COPPER_GRATE,
                Items.OXIDIZED_COPPER_GRATE);
        addOxidationChain(map,
                Items.CHISELED_COPPER,
                Items.EXPOSED_CHISELED_COPPER,
                Items.WEATHERED_CHISELED_COPPER,
                Items.OXIDIZED_CHISELED_COPPER);
        addOxidationChain(map,
                Items.CUT_COPPER,
                Items.EXPOSED_CUT_COPPER,
                Items.WEATHERED_CUT_COPPER,
                Items.OXIDIZED_CUT_COPPER);
        addOxidationChain(map,
                Items.CUT_COPPER_STAIRS,
                Items.EXPOSED_CUT_COPPER_STAIRS,
                Items.WEATHERED_CUT_COPPER_STAIRS,
                Items.OXIDIZED_CUT_COPPER_STAIRS);
        addOxidationChain(map,
                Items.CUT_COPPER_SLAB,
                Items.EXPOSED_CUT_COPPER_SLAB,
                Items.WEATHERED_CUT_COPPER_SLAB,
                Items.OXIDIZED_CUT_COPPER_SLAB);
        addOxidationChain(map,
                Items.COPPER_DOOR,
                Items.EXPOSED_COPPER_DOOR,
                Items.WEATHERED_COPPER_DOOR,
                Items.OXIDIZED_COPPER_DOOR);
        addOxidationChain(map,
                Items.COPPER_TRAPDOOR,
                Items.EXPOSED_COPPER_TRAPDOOR,
                Items.WEATHERED_COPPER_TRAPDOOR,
                Items.OXIDIZED_COPPER_TRAPDOOR);
        // Mod blocks
        addOxidationChain(map,
                ModItems.PRODUCTION_FURNACE.get(),
                ModItems.EXPOSED_PRODUCTION_FURNACE.get(),
                ModItems.WEATHERED_PRODUCTION_FURNACE.get(),
                ModItems.OXIDIZED_PRODUCTION_FURNACE.get());
        addOxidationChain(map,
                ModItems.COPPER_BARS.get(),
                ModItems.EXPOSED_COPPER_BARS.get(),
                ModItems.WEATHERED_COPPER_BARS.get(),
                ModItems.OXIDIZED_COPPER_BARS.get());

        return map;
    }

    private static void addOxidationChain(Map<Item, Item> map, Item... items) {
        if (items.length < 2) return;

        for (int i = 0; i < items.length - 1; i++) {
            map.put(items[i], items[i + 1]);
        }
    }

    public static Item getOxidized(Item item) {
        return OXIDATION_MAP.get(item);
    }
}
