package net.spidx.advanced_copper_mod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.util.FusionRecipe;
import net.spidx.advanced_copper_mod.util.ModRecipeType;

import org.jetbrains.annotations.Nullable;

public class ProductionFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    private static final int INPUT = 0;
    private static final int FUEL = 1;
    private static final int OUTPUT = 2;

    private final RecipeManager.CachedCheck<SingleRecipeInput, FusionRecipe> recipeCheck =
            RecipeManager.createCheck(ModRecipeType.FUSION_RECIPE.get());

    public ProductionFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PRODUCTION_FURNACE_BLOCK_ENTITY.get(), pos, blockState, ModRecipeType.FUSION_RECIPE.get());
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.advanced_copper.production_furnace");
    }

    /** Fusion recipes take half as long as smelting by default, so fuel burns twice as fast (like a blast furnace). */
    @Override
    protected int getBurnDuration(ItemStack fuel) {
        return super.getBurnDuration(fuel) / 2;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new ProductionFurnaceMenu(id, inventory, this, this.dataAccess);
    }

    /** Replaces the vanilla furnace tick, which can't make more than one item per recipe on Fabric. */
    public static void serverTick(Level level, BlockPos pos, BlockState state, ProductionFurnaceBlockEntity furnace) {
        boolean wasLit = furnace.litTime > 0;
        boolean changed = false;
        if (wasLit) {
            furnace.litTime--;
        }

        RecipeHolder<FusionRecipe> recipe = furnace.findUsableRecipe(level);
        if (recipe != null && furnace.litTime <= 0 && (furnace.burnFuel() || furnace.useBattery(level))) {
            changed = true;
        }

        if (furnace.litTime > 0) {
            if (recipe != null) {
                furnace.cookingProgress++;
                if (furnace.cookingProgress >= furnace.cookingTotalTime) {
                    furnace.finish(recipe);
                    furnace.cookingProgress = 0;
                    changed = true;
                }
            } else {
                furnace.cookingProgress = 0;
            }
        } else if (furnace.cookingProgress > 0) {
            furnace.cookingProgress = Mth.clamp(furnace.cookingProgress - 2, 0, furnace.cookingTotalTime);
        }

        boolean lit = furnace.litTime > 0;
        if (wasLit != lit) {
            changed = true;
            state = state.setValue(ProductionFurnaceBlock.LIT, lit);
            level.setBlock(pos, state, 3);
        }

        if (changed) {
            setChanged(level, pos, state);
        }
    }

    /** Finds the recipe for the current input, or null if there is none or its result doesn't fit in the output slot. */
    @Nullable
    private RecipeHolder<FusionRecipe> findUsableRecipe(Level level) {
        ItemStack input = this.items.get(INPUT);
        if (input.isEmpty()) {
            return null;
        }

        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        RecipeHolder<FusionRecipe> recipe = this.recipeCheck.getRecipeFor(recipeInput, level).orElse(null);
        if (recipe == null) {
            return null;
        }

        ItemStack result = recipe.value().assemble(recipeInput, level.registryAccess());
        ItemStack output = this.items.get(OUTPUT);
        boolean fits = output.isEmpty() || ItemStack.isSameItemSameComponents(output, result)
                && output.getCount() + result.getCount() <= this.getMaxStackSize(output);
        if (!fits) {
            return null;
        }

        // Follows recipe changes from /reload.
        this.cookingTotalTime = recipe.value().getCookingTime();
        return recipe;
    }

    private boolean burnFuel() {
        ItemStack fuel = this.items.get(FUEL);
        int duration = this.getBurnDuration(fuel);
        if (duration <= 0) {
            return false;
        }

        this.litTime = duration;
        this.litDuration = duration;
        Item remainder = fuel.getItem().getCraftingRemainingItem();
        fuel.shrink(1);
        if (fuel.isEmpty()) {
            this.items.set(FUEL, remainder == null ? ItemStack.EMPTY : new ItemStack(remainder));
        }
        return true;
    }

    /** Runs on a copper battery next to the furnace when there is no fuel. */
    private boolean useBattery(Level level) {
        if (!CopperBatteryBlockEntity.takeCharge(level, this.worldPosition)) {
            return false;
        }

        this.litTime = CopperBatteryBlockEntity.FURNACE_TICKS_PER_CHARGE;
        this.litDuration = CopperBatteryBlockEntity.FURNACE_TICKS_PER_CHARGE;
        return true;
    }

    private void finish(RecipeHolder<FusionRecipe> recipe) {
        ItemStack input = this.items.get(INPUT);
        ItemStack output = this.items.get(OUTPUT);
        ItemStack result = recipe.value().assemble(new SingleRecipeInput(input), this.level.registryAccess());
        if (output.isEmpty()) {
            this.items.set(OUTPUT, result);
        } else {
            output.grow(result.getCount());
        }

        // Drying a sponge fills a bucket in the fuel slot, like in vanilla furnaces.
        if (input.is(Items.WET_SPONGE) && this.items.get(FUEL).is(Items.BUCKET)) {
            this.items.set(FUEL, new ItemStack(Items.WATER_BUCKET));
        }

        input.shrink(1);
        this.setRecipeUsed(recipe);
    }
}
