package net.spidx.advanced_copper_mod.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.spidx.advanced_copper_mod.item.ModItems;

/**
 * A production furnace recipe. To add one, put a JSON file in {@code data/<namespace>/recipe/}, see the README.
 */
public class FusionRecipe extends AbstractCookingRecipe {
    /** Used when a recipe doesn't specify {@code cookingtime}. */
    public static final int DEFAULT_COOKING_TIME = 100;

    public FusionRecipe(String group, CookingBookCategory category, Ingredient ingredient, ItemStack result, float experience, int cookingTime) {
        super(ModRecipeType.FUSION_RECIPE.get(), group, category, ingredient, result, experience, cookingTime);
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(ModItems.PRODUCTION_FURNACE.get());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializer.FUSION_RECIPE.get();
    }

    /** All recipes unlock at once when a production furnace is first opened, which would be a flood of toasts. */
    @Override
    public boolean showNotification() {
        return false;
    }

    /** Unlike the vanilla cooking recipe serializer, this one supports a result {@code count}. */
    public static class Serializer implements RecipeSerializer<FusionRecipe> {
        private static final MapCodec<FusionRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(recipe -> recipe.group),
                CookingBookCategory.CODEC.optionalFieldOf("category", CookingBookCategory.MISC).forGetter(recipe -> recipe.category()),
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(recipe -> recipe.ingredient),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
                Codec.FLOAT.optionalFieldOf("experience", 0.0F).forGetter(recipe -> recipe.experience),
                ExtraCodecs.POSITIVE_INT.optionalFieldOf("cookingtime", DEFAULT_COOKING_TIME).forGetter(recipe -> recipe.cookingTime)
        ).apply(instance, FusionRecipe::new));

        private static final StreamCodec<RegistryFriendlyByteBuf, FusionRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, recipe -> recipe.group,
                ByteBufCodecs.fromCodec(CookingBookCategory.CODEC), recipe -> recipe.category(),
                Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.ingredient,
                ItemStack.STREAM_CODEC, recipe -> recipe.result,
                ByteBufCodecs.FLOAT, recipe -> recipe.experience,
                ByteBufCodecs.VAR_INT, recipe -> recipe.cookingTime,
                FusionRecipe::new
        );

        @Override
        public MapCodec<FusionRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, FusionRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
