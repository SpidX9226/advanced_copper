package net.spidx.advanced_copper_mod.item.custom;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.spidx.advanced_copper_mod.util.ModTags;

public enum ModToolMaterials implements Tier {
    COPPER_MATERIAL(200, 5f, 1.5f, 16),
    EXPOSED_COPPER_MATERIAL(185, 5.2f, 1.55f, 16),
    WEATHERED_COPPER_MATERIAL(175, 5.4f, 1.6f, 16),
    OXIDIZED_COPPER_MATERIAL(165, 5.6f, 1.7f, 24);

    /** Provided by both Fabric API and NeoForge. */
    private static final TagKey<Item> COPPER_INGOTS =
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/copper"));

    private final int uses;
    private final float speed;
    private final float attackDamageBonus;
    private final int enchantmentValue;

    ModToolMaterials(int uses, float speed, float attackDamageBonus, int enchantmentValue) {
        this.uses = uses;
        this.speed = speed;
        this.attackDamageBonus = attackDamageBonus;
        this.enchantmentValue = enchantmentValue;
    }

    @Override
    public int getUses() {
        return this.uses;
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.attackDamageBonus;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return ModTags.INCORRECT_FOR_COPPER_TOOL;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(COPPER_INGOTS);
    }
}
