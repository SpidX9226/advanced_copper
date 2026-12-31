package net.spidx.advanced_copper_mod.util;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.spidx.advanced_copper_mod.AdvancedCopperMod;

public class ModRecipeSerializer {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER =
            DeferredRegister.create(AdvancedCopperMod.MOD_ID, Registries.RECIPE_SERIALIZER);

    /** The {@code "type"} of production furnace recipes. */
    public static final RegistrySupplier<RecipeSerializer<FusionRecipe>> FUSION_RECIPE =
            RECIPE_SERIALIZER.register("fusion", FusionRecipe.Serializer::new);
}
