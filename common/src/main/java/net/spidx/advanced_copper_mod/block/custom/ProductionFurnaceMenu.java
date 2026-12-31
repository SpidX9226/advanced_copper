package net.spidx.advanced_copper_mod.block.custom;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.spidx.advanced_copper_mod.util.ModMenuType;
import net.spidx.advanced_copper_mod.util.ModRecipeType;

public class ProductionFurnaceMenu extends AbstractFurnaceMenu {
    /** Client side constructor, the contents are synced from the server. */
    public ProductionFurnaceMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(SLOT_COUNT), new SimpleContainerData(DATA_COUNT));
    }

    public ProductionFurnaceMenu(int containerId, Inventory inventory, Container furnace, ContainerData data) {
        super(
                ModMenuType.PRODUCTION_FURNACE.get(),
                ModRecipeType.FUSION_RECIPE.get(),
                RecipeBookType.FURNACE,
                containerId,
                inventory,
                furnace,
                data
        );
    }
}
