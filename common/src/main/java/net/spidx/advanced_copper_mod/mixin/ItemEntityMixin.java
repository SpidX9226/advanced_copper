package net.spidx.advanced_copper_mod.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import net.spidx.advanced_copper_mod.event.ModEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Architectury has no event for ticking entities. */
@Mixin(ItemEntity.class)
public class ItemEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void advanced_copper$oxidizeInCauldron(CallbackInfo ci) {
        ModEvents.oxidizeInCauldron((ItemEntity) (Object) this);
    }
}
