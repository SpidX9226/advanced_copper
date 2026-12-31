package net.spidx.advanced_copper_mod.item.custom;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    private static final int NUTRITION = 12;
    private static final float SATURATION = 0.7f;

    public static final FoodProperties RABBIT_STEW_IN_COPPER = new FoodProperties.Builder()
            .nutrition(NUTRITION)
            // The builder multiplies this by twice the nutrition.
            .saturationModifier(SATURATION / (NUTRITION * 2))
            .alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1), 1.0f)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 1), 1.0f)
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 1), 1.0f)
            .build();
}
