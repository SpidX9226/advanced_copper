package net.spidx.advanced_copper_mod.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.spidx.advanced_copper_mod.block.ModBlockEntities;
import net.spidx.advanced_copper_mod.util.ModRecipeType;

import org.jetbrains.annotations.Nullable;
import java.util.List;

/**
 * A furnace that smelts {@link net.spidx.advanced_copper_mod.util.FusionRecipe fusion recipes}.
 * Used directly for the waxed variants. {@link WeatheredProductionFurnaceBlock} adds oxidation.
 */
public class ProductionFurnaceBlock extends AbstractFurnaceBlock {
    public static final MapCodec<ProductionFurnaceBlock> CODEC = simpleCodec(ProductionFurnaceBlock::new);

    public ProductionFurnaceBlock(Properties properties) {
        super(properties);
    }

    @Override
    public MapCodec<? extends ProductionFurnaceBlock> codec() {
        return CODEC;
    }

    /** Each oxidation stage and waxed variant is a separate block. Keep the contents when only that changes. */
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!(newState.getBlock() instanceof ProductionFurnaceBlock)) {
            super.onRemove(state, level, pos, newState, movedByPiston);
        }
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ProductionFurnaceBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, ModBlockEntities.PRODUCTION_FURNACE_BLOCK_ENTITY.get(), ProductionFurnaceBlockEntity::serverTick);
    }

    @Override
    protected void openContainer(Level level, BlockPos pos, Player player) {
        if (player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof ProductionFurnaceBlockEntity furnace) {
            // Unlock every fusion recipe, so new ones show up in the recipe book without needing an advancement.
            serverPlayer.awardRecipes(List.copyOf(
                    serverPlayer.serverLevel().getRecipeManager().getAllRecipesFor(ModRecipeType.FUSION_RECIPE.get())
            ));
            serverPlayer.openMenu(furnace);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) {
            return;
        }

        double x = pos.getX() + 0.5;
        double y = pos.getY();
        double z = pos.getZ() + 0.5;
        if (random.nextDouble() < 0.1) {
            level.playLocalSound(x, y, z, SoundEvents.BLASTFURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 1.0F, 1.0F, false);
        }

        Direction facing = state.getValue(FACING);
        double sideways = random.nextDouble() * 0.6 - 0.3;
        double dx = facing.getAxis() == Direction.Axis.X ? facing.getStepX() * 0.52 : sideways;
        double dy = random.nextDouble() * 9.0 / 16.0;
        double dz = facing.getAxis() == Direction.Axis.Z ? facing.getStepZ() * 0.52 : sideways;
        level.addParticle(ParticleTypes.SMOKE, x + dx, y + dy, z + dz, 0.0, 0.0, 0.0);
    }
}
