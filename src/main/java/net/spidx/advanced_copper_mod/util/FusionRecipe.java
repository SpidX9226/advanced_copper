package net.spidx.advanced_copper_mod.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.spidx.advanced_copper_mod.item.ModItems;

/**
 * A production furnace recipe. To add one, put a JSON file in {@code data/<namespace>/recipe/}, see the README.
 */
public class FusionRecipe extends AbstractCookingRecipe {
    /** Used when a recipe doesn't specify {@code cookingtime}. */
    public static final int DEFAULT_COOKING_TIME = 100;

    public FusionRecipe(String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) {
        super(group, category, ingredient, result, experience, cookingTime);
    }

    @Override
    protected Item furnaceIcon() {
        return ModItems.PRODUCTION_FURNACE.get();
    }

    @Override
    public RecipeSerializer<FusionRecipe> getSerializer() {
        return ModRecipeSerializer.FUSION_RECIPE.get();
    }

    @Override
    public RecipeType<FusionRecipe> getType() {
        return ModRecipeType.FUSION_RECIPE.get();
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return ModRecipeBookCategories.FUSION.get();
    }

    /** All recipes unlock at once when a production furnace is first opened, which would be a flood of toasts. */
    @Override
    public boolean showNotification() {
        return false;
    }
}
