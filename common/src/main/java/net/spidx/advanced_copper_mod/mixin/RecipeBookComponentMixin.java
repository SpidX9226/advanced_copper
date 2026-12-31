package net.spidx.advanced_copper_mod.mixin;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.RecipeBookCategories;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeBookTabButton;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.spidx.advanced_copper_mod.client.FusionRecipeBookComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/** The tabs of the recipe book are a fixed enum, so the production furnace needs this to show its own recipes. */
@Mixin(RecipeBookComponent.class)
public class RecipeBookComponentMixin {
    @Shadow
    @Final
    private List<RecipeBookTabButton> tabButtons;

    @Redirect(method = "updateCollections", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/ClientRecipeBook;getCollection(Lnet/minecraft/client/RecipeBookCategories;)Ljava/util/List;"))
    private List<RecipeCollection> advanced_copper$showFusionRecipes(ClientRecipeBook book, RecipeBookCategories category) {
        return (Object) this instanceof FusionRecipeBookComponent
                ? FusionRecipeBookComponent.getFusionRecipes(book)
                : book.getCollection(category);
    }

    /** Leaves only the first tab, which is always the one with all recipes. */
    @Inject(method = "initVisuals", at = @At("TAIL"))
    private void advanced_copper$singleTab(CallbackInfo ci) {
        if ((Object) this instanceof FusionRecipeBookComponent && this.tabButtons.size() > 1) {
            this.tabButtons.subList(1, this.tabButtons.size()).clear();
        }
    }
}
