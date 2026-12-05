package com.kng.create_ebp.content.haunting_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.kng.create_ebp.content.generic_catalyst.MediumConsumeResult;
import com.kng.create_ebp.medium.FluidMedium;
import com.kng.create_ebp.registry.FluidRegistry;
import com.kng.create_ebp.registry.TagRegistry;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CandleCakeBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.List;
import java.util.Locale;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;
import static com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock.CATALYST_WORKING;

public class HauntingCatalystBE extends GenericCatalystBE {

    private float witherUnrest = 0;

    public HauntingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new FluidMedium(1000, fs -> fs.is(TagRegistry.HAUNTING_MEDIUM)), 1.0f, 0.0f,
                ParticleTypes.SOUL_FIRE_FLAME, ParticleTypes.SOUL);
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        int percent = Math.round(witherUnrest);
        super.addToGoggleTooltip(tooltip, isPlayerSneaking);
        CreateLang.builder()
                .add(Component.literal("Wither Unrest: ").withStyle(ChatFormatting.WHITE))
                .add(Component.literal(percent + "%").withStyle(ChatFormatting.BLUE))
                .forGoggles(tooltip, 1);
        return true;
    }

    @Override
    public MediumConsumeResult consume(float amount) {
        return super.consume(amount);
    }

    private void contentChanged() {
    }

    private void onTankChanged() {
        setChanged();   // oznacza chunk jako zmieniony, żeby zapisał się na dysku
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void lazyTick() {
        if (level != null && !level.isClientSide) {
            sendData();
        }
        BlockState blockState = level.getBlockState(worldPosition);
        if (blockState.getValue(CATALYST_WORKING)) {
            spawnPoweredParticles();
            ((GenericCatalystBlock) getBlockState().getBlock()).getSounds().playWorking(level, worldPosition);
            //tickRandomSound();
        } else {
            lastAmount = 0;
        }
        if (level == null || level.isClientSide) return;
        lazyTickCounter = 20 + level.random.nextInt(5) - 2;

        int candles = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos nearby = worldPosition.relative(direction);
            BlockState state = level.getBlockState(nearby);

            if ((state.getBlock() instanceof CandleBlock
                    || state.getBlock() instanceof CandleCakeBlock)
                    && state.hasProperty(BlockStateProperties.LIT)
                    && state.getValue(BlockStateProperties.LIT)) {
                candles++;
            }
        }

        if (blockState.getValue(CATALYST_WORKING)) {
            LOGGER.info("lastAmount: {} witherUnrest: {}", lastAmount, witherUnrest);
            witherUnrest += lastAmount * 0.05f;
            playRandomWitherSound();
            if(witherUnrest >= 100.0f) {
                spawnWither();
                witherUnrest = 0.0f;
            }
            if (candles < 4) {
                playRandomSkeletonSound();
            }
        }
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        compound.putFloat("Unrest", witherUnrest);
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound, registries, clientPacket);
        witherUnrest = compound.getFloat("Unrest");
    }

    void playRandomSkeletonSound() {
        int random = level.random.nextInt(5);
        ((HauntingCatalystBlock) getBlockState().getBlock()).playSkeletonSound(level, worldPosition, random);
    }

    void playRandomWitherSound() {
        int random = level.random.nextInt(5);
        if(random == 1) {
            if(witherUnrest < 95.0f) {
                level.playSound(null, worldPosition, SoundEvents.WITHER_AMBIENT, SoundSource.BLOCKS, witherUnrest / 100.0f, 1.0f);
            } else {
                level.playSound(null, worldPosition, SoundEvents.WITHER_DEATH, SoundSource.BLOCKS, witherUnrest / 100.0f, 1.0f);
            }
        }
    }

    private void spawnWither() {
        //level.explode(null, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(),
        //        3.0f, Level.ExplosionInteraction.TNT);

        WitherBoss wither = EntityType.WITHER.create(level);
        if (wither == null)
            return;
        wither.moveTo(worldPosition.getX(), worldPosition.getY() + 1.5f, worldPosition.getZ(),
                level.random.nextFloat() * 360f, 0f);
        wither.makeInvulnerable();
        level.addFreshEntity(wither);
    }
}

