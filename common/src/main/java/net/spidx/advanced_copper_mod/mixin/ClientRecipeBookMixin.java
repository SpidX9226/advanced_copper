package net.spidx.advanced_copper_mod.mixin;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.spidx.advanced_copper_mod.util.FusionRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientRecipeBook.class)
public class ClientRecipeBookMixin {
    /** Keeps fusion recipes out of the vanilla recipe books, and avoids a log warning for each of them. */
    @Inject(method = "getCategory", at = @At("HEAD"), cancellable = true)
    private static void advanced_copper$fusionCategory(RecipeHolder<?> recipe, CallbackInfoReturnable<RecipeBookCategories> cir) {
        if (recipe.value() instanceof FusionRecipe) {
            cir.setReturnValue(RecipeBookCategories.UNKNOWN);
        }
    }
}
