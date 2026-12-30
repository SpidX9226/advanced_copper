package net.spidx.advanced_copper_mod.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

import java.util.function.Supplier;

public class ModRecipeBookCategories {
    public static final DeferredRegister<RecipeBookCategory> RECIPE_BOOK_CATEGORY =
            DeferredRegister.create(Registries.RECIPE_BOOK_CATEGORY, AdvancedCopperMod.MOD_ID);

    public static final Supplier<RecipeBookCategory> FUSION = RECIPE_BOOK_CATEGORY.register("fusion", RecipeBookCategory::new);
}
