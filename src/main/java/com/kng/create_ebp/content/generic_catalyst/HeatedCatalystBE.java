package com.kng.create_ebp.content.generic_catalyst;

import com.kng.create_ebp.medium.ICatalystMedium;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.Locale;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;
import static com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock.CATALYST_WORKING;

public class HeatedCatalystBE extends GenericCatalystBE {

    protected float internalTemperature;

    public HeatedCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState, ICatalystMedium medium, float usageBySpeed, float baseUsage, SimpleParticleType workingParticle, SimpleParticleType poweredParticle) {
        super(type, pos, blockState, medium, usageBySpeed, baseUsage, workingParticle, poweredParticle);
    }

    @Override
    public MediumConsumeResult consume(float amount)
    {
        MediumConsumeResult consumeResult = super.consume(amount);
        if (consumeResult.consumed()) {
            internalTemperature += consumeResult.amount() * 0.1f;
        }
        return consumeResult;
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        super.addToGoggleTooltip(tooltip, isPlayerSneaking);
        String temperature = String.format(Locale.ROOT, "%.2f", internalTemperature);
        CreateLang.builder()
                .add(Component.literal("Temperature: ").withStyle(ChatFormatting.WHITE))
                .add(Component.literal(temperature + " °C").withStyle(ChatFormatting.BLUE))
                .forGoggles(tooltip, 1);
        return true;
    }

    public void tick() {
        super.tick();

        if (level.isClientSide) {
            return;
        }

        BlockState blockState = level.getBlockState(worldPosition);
        if(!blockState.getValue(CATALYST_WORKING)) {
            if (internalTemperature >= 25.0f) {
                internalTemperature -= 0.3f;
            }
        }
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        compound.putFloat("InternalTemperature", internalTemperature);
        super.write(compound, registries, clientPacket);
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        internalTemperature = compound.getFloat("InternalTemperature");
        super.read(compound, registries, clientPacket);
    }
}
