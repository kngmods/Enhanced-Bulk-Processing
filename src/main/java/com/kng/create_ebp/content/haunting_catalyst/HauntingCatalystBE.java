package com.kng.create_ebp.content.haunting_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.kng.create_ebp.medium.FluidMedium;
import com.kng.create_ebp.registry.FluidRegistry;
import com.kng.create_ebp.registry.TagRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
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

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;
import static com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock.CATALYST_WORKING;

public class HauntingCatalystBE extends GenericCatalystBE {

    private float lastAmount = 0;
    private float witherUnrest = 0;

    public HauntingCatalystBE(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState, new FluidMedium(1000, fs -> fs.is(TagRegistry.HAUNTING_MEDIUM)), 1.0f, 0.0f,
                ParticleTypes.SOUL_FIRE_FLAME, ParticleTypes.SOUL);
    }

    @Override
    public boolean consume(float amount) {
        lastAmount = amount;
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
            witherUnrest += lastAmount * 0.001f;
            playRandomWitherSound();
            if(witherUnrest >= 1.0f) {
                spawnWither();
                witherUnrest = 0.0f;
            }
            if (candles < 4) {
                playRandomSkeletonSound();
            }
        }

        LOGGER.info("candles:{}", candles);
    }

    void playRandomSkeletonSound() {
        int random = level.random.nextInt(5);
        ((HauntingCatalystBlock) getBlockState().getBlock()).playSkeletonSound(level, worldPosition, random);
    }

    void playRandomWitherSound() {
        int random = level.random.nextInt(5);
        if(random == 1) {
            if(witherUnrest < 0.95f) {
                level.playSound(null, worldPosition, SoundEvents.WITHER_AMBIENT, SoundSource.BLOCKS, witherUnrest, 1.0f);
            } else {
                level.playSound(null, worldPosition, SoundEvents.WITHER_DEATH, SoundSource.BLOCKS, witherUnrest, 1.0f);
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

