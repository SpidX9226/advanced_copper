package net.spidx.advanced_copper_mod.util;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModRecipeType {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPE = DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.RECIPE_TYPE);

    public static final RegistrySupplier<RecipeType<FusionRecipe>> FUSION_RECIPE = RECIPE_TYPE.register(
            "fusion_recipe",
            () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return AdvancedCopperMod.MOD_ID + ":fusion_recipe";
                }
            }
    );
}
