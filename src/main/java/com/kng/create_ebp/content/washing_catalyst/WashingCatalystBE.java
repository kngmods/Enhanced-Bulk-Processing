package com.kng.create_ebp.content.washing_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.MediumConsumeResult;
import com.kng.create_ebp.medium.FluidMedium;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class WashingCatalystBE extends GenericCatalystBE {
    public WashingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new FluidMedium(1000, fs -> fs.is(FluidTags.WATER)), 2.0f, 0.0f,
                ParticleTypes.FALLING_WATER, ParticleTypes.DRIPPING_WATER);
        lazyTickRate = 10;
    }

    @Override
    public MediumConsumeResult consume(float amount)
    {
        return super.consume(amount);
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        super.addToGoggleTooltip(tooltip, isPlayerSneaking);
        return true;
    }

    private void contentChanged() {
    }

    private void onTankChanged() {
        setChanged();
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void lazyTick() {
        super.lazyTick();
        lazyTickCounter = 20 + level.random.nextInt(5) - 2;
    }
}
