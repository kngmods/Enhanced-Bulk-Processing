package com.kng.create_ebp.content.generic_catalyst;

import com.kng.create_ebp.medium.ICatalystMedium;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Locale;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;
import static com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock.CATALYST_WORKING;


public class GenericCatalystBE extends SmartBlockEntity implements IHaveGoggleInformation {
    private final ICatalystMedium medium;

    private SimpleParticleType poweredParticle;
    private SimpleParticleType workingParticle;

    private int watchdogCounter;
    private int watchdogKick;

    protected float baseUsage;
    protected float usageBySpeed;

    protected float lastAmount = 0;


    private int randomSoundCounter;
    protected int mediumBufferTicks;

    public GenericCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState, ICatalystMedium medium, float usageBySpeed, float baseUsage,
                             SimpleParticleType workingParticle, SimpleParticleType poweredParticle) {
        super(type, pos, blockState);
        this.medium = medium;
        this.medium.setChangeListener(this::onChangeListener);
        this.usageBySpeed = usageBySpeed;
        this.baseUsage = baseUsage;

        this.poweredParticle = poweredParticle;
        this.workingParticle = workingParticle;

        lazyTickRate = 20;
        watchdogCounter = 0;
        watchdogKick = 2;
        randomSoundCounter = 0;
        mediumBufferTicks = 20;
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {

    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        String usage = String.format(Locale.ROOT, "%.2f", lastAmount);
        CreateLang.builder()
                .add(Component.literal("Medium Usage: ").withStyle(ChatFormatting.WHITE))
                .add(Component.literal(usage + medium.getUnit()).withStyle(ChatFormatting.BLUE))
                .forGoggles(tooltip, 1);
        return true;
    }

    public MediumConsumeResult consume(float speedMultiplier)
    {
        if(level == null || level.isClientSide()) {
            return new MediumConsumeResult(false, false, 0.0f);
        }
        float amount = baseUsage + speedMultiplier * usageBySpeed;

        BlockState blockState = level.getBlockState(worldPosition);
        boolean alreadyWorking = blockState.getValue(CATALYST_WORKING);

        if (!alreadyWorking && !medium.hasAtLeast(amount * mediumBufferTicks))
            return new MediumConsumeResult(false, false, 0.0f);
        boolean fuelConsumed = medium.consume(amount);


        if(fuelConsumed)
        {
            lastAmount = amount;
            kickWatchdog();
            if(!alreadyWorking) {
                ((GenericCatalystBlock) getBlockState().getBlock()).getSounds().playStart(level, worldPosition);
                level.setBlock(worldPosition, blockState.setValue(CATALYST_WORKING, true), 3);
                return new MediumConsumeResult(true, true, amount);
            }
        }
        else if (alreadyWorking) {
            level.setBlock(worldPosition, blockState.setValue(CATALYST_WORKING, false), 3);
            return new MediumConsumeResult(false, true, 0.0f);
        }

        return new MediumConsumeResult(true, false, amount);
    }

    void kickWatchdog() {
        this.watchdogCounter = watchdogKick;
    }

    void onChangeListener(boolean consumed) {
        return;
        /*if (level == null || level.isClientSide)
            return;
        BlockState blockState = level.getBlockState(worldPosition);
        boolean powered = blockState.getValue(CATALYST_POWERED);

        if(consumed != powered)
        {
            level.setBlock(worldPosition, blockState.setValue(CATALYST_POWERED, consumed), 3);
        }*/
    }
    public ICatalystMedium getMedium() {
        return medium;
    }

    @Override
    public void onLoad() {
        super.onLoad();
        this.onChangeListener(false);
    }

    @Override
    public void tick() {
        super.tick();

        if (level.isClientSide) {
            BlockState blockState = level.getBlockState(worldPosition);
            if(blockState.getValue(CATALYST_WORKING)) {
                spawnWorkingParticles();
                spawnPoweredParticles();
            }
            return;
        }

        BlockState blockState = level.getBlockState(worldPosition);

        if(blockState.getValue(CATALYST_WORKING)) {
            watchdogCounter--;
            if(watchdogCounter == 0) {
                level.setBlock(worldPosition, blockState.setValue(CATALYST_WORKING, false), 3);
            }
        }
    }

    @Override
    public void lazyTick() {
        super.lazyTick();
        if (level != null && !level.isClientSide) {
            sendData();
        }
        BlockState blockState = level.getBlockState(worldPosition);
        if(blockState.getValue(CATALYST_WORKING)) {
            spawnPoweredParticles();
            ((GenericCatalystBlock) getBlockState().getBlock()).getSounds().playWorking(level, worldPosition);
            tickRandomSound();
        } else {
            lastAmount = 0;
        }
        if (level == null || level.isClientSide) return;
    }

    void spawnWorkingParticles()
    {
        float angle = level.random.nextFloat() * 360;
        Vec3 offset = new Vec3(0, 0, 0.5f);
        offset = VecHelper.rotate(offset, angle, Direction.Axis.Y);
        Vec3 target = VecHelper.rotate(offset, 25, Direction.Axis.Y);

        Vec3 center = offset.add(VecHelper.getCenterOf(worldPosition));
        target = VecHelper.offsetRandomly(target.subtract(offset), level.random, 1 / 128f);
        level.addParticle(workingParticle, center.x, center.y, center.z, target.x, target.y, target.z);
    }

    protected void spawnPoweredParticles()
    {
        float angle = level.random.nextFloat() * 360;
        Vec3 offset = new Vec3(0, 0, 0.2f);
        offset = VecHelper.rotate(offset, angle, Direction.Axis.Y);
        Vec3 target = VecHelper.rotate(offset, 25, Direction.Axis.Y);

        Vec3 center = offset.add(VecHelper.getCenterOf(worldPosition));
        target = VecHelper.offsetRandomly(target.subtract(offset), level.random, 1 / 256f);
        level.addParticle(poweredParticle, center.x, center.y, center.z, target.x, target.y, target.z);
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        getMedium().write(compound, registries, clientPacket);
        compound.putFloat("LastAmount", lastAmount);
        super.write(compound, registries, clientPacket);
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        getMedium().read(compound, registries, clientPacket);
        lastAmount = compound.getFloat("LastAmount");
        super.read(compound, registries, clientPacket);
    }

    protected void tickRandomSound() {
        GenericCatalystBlock.CatalystSounds sounds = ((GenericCatalystBlock)getBlockState().getBlock()).getSounds();
        if (++randomSoundCounter >= sounds.randomInterval()) {
            randomSoundCounter = 0;
            ((GenericCatalystBlock) getBlockState().getBlock()).getSounds().playRandom(level, worldPosition);
        }
    }

}
