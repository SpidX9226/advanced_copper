package net.spidx.advanced_copper_mod.block.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;

/** A production furnace that oxidizes over time. All four oxidation stages are instances of this class. */
public class WeatheredProductionFurnaceBlock extends ProductionFurnaceBlock implements WeatheringCopper {
    public static final MapCodec<WeatheredProductionFurnaceBlock> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            WeatheringCopper.WeatherState.CODEC.fieldOf("weathering_state").forGetter(WeatheredProductionFurnaceBlock::getAge),
                            propertiesCodec()
                    )
                    .apply(instance, WeatheredProductionFurnaceBlock::new)
    );

    private final WeatheringCopper.WeatherState weatherState;

    public WeatheredProductionFurnaceBlock(WeatheringCopper.WeatherState weatherState, Properties properties) {
        super(properties);
        this.weatherState = weatherState;
    }

    @Override
    public MapCodec<WeatheredProductionFurnaceBlock> codec() {
        return CODEC;
    }

    @Override
    public WeatheringCopper.WeatherState getAge() {
        return this.weatherState;
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return this.weatherState != WeatheringCopper.WeatherState.OXIDIZED;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        this.changeOverTime(state, level, pos, random);
    }
}
