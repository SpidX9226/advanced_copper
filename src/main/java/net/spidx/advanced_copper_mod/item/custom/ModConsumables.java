package net.spidx.advanced_copper_mod.item.custom;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class ModConsumables {
    public static final Consumable RABBIT_STEW_IN_COPPER = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.SPEED, 100, 1),
                    new MobEffectInstance(MobEffects.STRENGTH, 100, 1),
                    new MobEffectInstance(MobEffects.HASTE, 2400, 1)
            )))
            .build();
}
