package com.kng.create_ebp.content.blasting_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.kng.create_ebp.content.generic_catalyst.HeatedCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.MediumConsumeResult;
import com.kng.create_ebp.medium.FluidMedium;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.Locale;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;

public class BlastingCatalystBE extends HeatedCatalystBE {


    public BlastingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new FluidMedium(1000, fs-> fs.is(FluidTags.LAVA)), 1.0f, 0.0f,
                ParticleTypes.LAVA, ParticleTypes.DRIPPING_LAVA);
        lazyTickRate = 18;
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
        lazyTickCounter = 18 + level.random.nextInt(6) - 3;
    }

}
