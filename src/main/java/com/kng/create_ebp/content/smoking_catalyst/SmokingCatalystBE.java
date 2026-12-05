package com.kng.create_ebp.content.smoking_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.MediumConsumeResult;
import com.kng.create_ebp.medium.ItemMedium;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class SmokingCatalystBE extends GenericCatalystBE {
    public SmokingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new ItemMedium(1, 1000, s -> s.is(Items.CHARCOAL)), 2.0f, 0.0f,
                ParticleTypes.SMOKE, ParticleTypes.LARGE_SMOKE);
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
    }
}
