package net.spidx.advanced_copper_mod.client;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.gui.screens.recipebook.SmeltingRecipeBookComponent;
import net.spidx.advanced_copper_mod.util.FusionRecipe;

import java.util.List;

/**
 * Recipe book of the production furnace. RecipeBookComponentMixin makes it show {@link #getFusionRecipes}
 * in a single tab instead of the vanilla furnace recipes.
 */
public class FusionRecipeBookComponent extends SmeltingRecipeBookComponent {
    public static List<RecipeCollection> getFusionRecipes(ClientRecipeBook book) {
        return book.getCollections().stream()
                .filter(collection -> collection.getRecipes().getFirst().value() instanceof FusionRecipe)
                .toList();
    }
}
