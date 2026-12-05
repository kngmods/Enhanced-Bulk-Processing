package com.kng.create_ebp.content.electric_blasting_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.MediumConsumeResult;
import com.kng.create_ebp.medium.EnergyMedium;
import com.kng.create_ebp.medium.FluidMedium;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class ElectricBlastingCatalystBE extends GenericCatalystBE {

    public ElectricBlastingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new EnergyMedium(5000), 20.0f, 80.0f,
                ParticleTypes.SMOKE, ParticleTypes.LARGE_SMOKE);
        mediumBufferTicks = 10;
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

    private void onEnergyChanged() {
        setChanged();
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void lazyTick() {
        super.lazyTick();
    }

}
