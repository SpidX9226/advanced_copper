package net.spidx.advanced_copper_mod.block.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.spidx.advanced_copper_mod.util.FusionRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.level.block.state.BlockState;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.util.ModRecipeType;

public class ProductionFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    /** Set while this block is being replaced by another oxidation stage of the furnace. */
    private boolean changingStage;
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
    protected int getBurnDuration(FuelValues fuelValues, ItemStack stack) {
        return super.getBurnDuration(fuelValues, stack) / 2;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new ProductionFurnaceMenu(id, inventory, this, this.dataAccess);
    }

    public static void tick(ServerLevel level, BlockPos pos, BlockState state, ProductionFurnaceBlockEntity furnace) {
        // The vanilla tick starts by counting down, so 1 means that the fire would go out now.
        int litTime = furnace.dataAccess.get(DATA_LIT_TIME);
        if (litTime <= 1 && furnace.needsBattery(level) && CopperBatteryBlockEntity.takeCharge(level, pos)) {
            furnace.dataAccess.set(DATA_LIT_TIME, CopperBatteryBlockEntity.FURNACE_TICKS_PER_CHARGE + 1);
            furnace.dataAccess.set(DATA_LIT_DURATION, CopperBatteryBlockEntity.FURNACE_TICKS_PER_CHARGE);
            if (litTime == 0) {
                state = state.setValue(ProductionFurnaceBlock.LIT, true);
                level.setBlockAndUpdate(pos, state);
            }
            setChanged(level, pos, state);
        }
        serverTick(level, pos, state, furnace);
    }

    /** Batteries are only used if there is something to smelt and no fuel for it. */
    private boolean needsBattery(ServerLevel level) {
        SingleRecipeInput input = new SingleRecipeInput(this.items.get(SLOT_INPUT));
        if (input.isEmpty() || this.getBurnDuration(level.fuelValues(), this.items.get(SLOT_FUEL)) > 0) {
            return false;
        }

        ItemStack result = this.recipeCheck.getRecipeFor(input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
        ItemStack output = this.items.get(SLOT_RESULT);
        return !result.isEmpty() && (output.isEmpty() || ItemStack.isSameItemSameComponents(output, result)
                && output.getCount() + result.getCount() <= this.getMaxStackSize(output));
    }

    // Each oxidation stage is a separate block, and Minecraft discards the block entity whenever the block changes.
    // The two methods below keep it, so oxidizing or scraping a furnace doesn't spill its items or reset its progress.

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState oldState) {
        // The new block is already in the world at this point.
        if (this.level != null && this.level.getBlockState(pos).getBlock() instanceof ProductionFurnaceBlock) {
            this.changingStage = true;
        } else {
            super.preRemoveSideEffects(pos, oldState);
        }
    }

    @SuppressWarnings("deprecation") // setBlockState
    @Override
    public void setRemoved() {
        super.setRemoved();
        if (this.changingStage) {
            this.changingStage = false;
            BlockState newState = this.level.getBlockState(this.worldPosition);
            if (!newState.is(this.getBlockState().getBlock()) && this.getType().isValid(newState)) {
                this.setBlockState(newState);
                this.level.setBlockEntity(this);
            }
        }
    }
}
