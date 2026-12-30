package net.spidx.advanced_copper_mod.client;

import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.spidx.advanced_copper_mod.block.custom.ProductionFurnaceMenu;
import net.spidx.advanced_copper_mod.item.ModItems;
import net.spidx.advanced_copper_mod.util.ModRecipeBookCategories;

import java.util.List;

public class ProductionFurnaceScreen extends AbstractFurnaceScreen<ProductionFurnaceMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.withDefaultNamespace("textures/gui/container/blast_furnace.png");
    private static final ResourceLocation LIT_PROGRESS_SPRITE = ResourceLocation.withDefaultNamespace("container/blast_furnace/lit_progress");
    private static final ResourceLocation BURN_PROGRESS_SPRITE = ResourceLocation.withDefaultNamespace("container/blast_furnace/burn_progress");
    private static final Component FILTER_NAME = Component.translatable("gui.recipebook.toggleRecipes.smeltable");

    public ProductionFurnaceScreen(ProductionFurnaceMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, FILTER_NAME, TEXTURE, LIT_PROGRESS_SPRITE, BURN_PROGRESS_SPRITE, List.of(
                new RecipeBookComponent.TabInfo(ModItems.PRODUCTION_FURNACE.get(), ModRecipeBookCategories.FUSION.get())
        ));
    }
}
