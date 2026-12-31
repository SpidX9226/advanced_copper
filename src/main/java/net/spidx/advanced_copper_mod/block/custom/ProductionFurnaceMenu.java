package net.spidx.advanced_copper_mod.block.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipePropertySet;
import net.minecraft.world.item.crafting.SingleRecipeInput;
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
                RecipePropertySet.FURNACE_INPUT,
                RecipeBookType.FURNACE,
                containerId,
                inventory,
                furnace,
                data
        );
    }

    /** Decides whether shift-clicking moves an item to the input slot. */
    @Override
    protected boolean canSmelt(ItemStack stack) {
        if (this.level instanceof ServerLevel serverLevel) {
            return serverLevel.recipeAccess()
                    .getRecipeFor(ModRecipeType.FUSION_RECIPE.get(), new SingleRecipeInput(stack), serverLevel)
                    .isPresent();
        }
        // Clients don't know the recipes. Guess using furnace inputs, the server corrects wrong guesses.
        return super.canSmelt(stack);
    }
}
