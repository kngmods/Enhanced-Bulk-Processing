package com.kng.create_ebp.content.generic_catalyst;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import java.util.List;
import java.util.function.Supplier;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;

public class GenericCatalystBlock extends Block {

    public record CatalystSounds(
            Supplier<SoundEvent> start,
            List<Supplier<SoundEvent>> working,
            List<Supplier<SoundEvent>> random,
            float volume,
            float pitch,
            int randomInterval) {


        public void playStart(Level level, BlockPos pos) {
            play(level, pos, start.get());
        }

        public void playWorking(Level level, BlockPos pos) {
            for (Supplier<SoundEvent> s : working) {
                play(level, pos, s.get());
            }
        }

        public void playRandom(Level level, BlockPos pos) {
            LOGGER.info("playRandom called, list size={} client={}", random.size(), level.isClientSide);
            if (random.isEmpty()) return;
            SoundEvent s = random.get(level.random.nextInt(random.size())).get();
            LOGGER.info("playing {}", s.getLocation());
            play(level, pos, s);
        }

        public int randomInterval() {
            return randomInterval;
        }

        private void play(Level level, BlockPos pos, SoundEvent sound) {
            level.playSound(null, pos, sound, SoundSource.BLOCKS, volume, pitch);
        }
    }

    private final CatalystSounds sounds;

    public static final BooleanProperty CATALYST_WORKING = BooleanProperty.create("catalyst_working");

    public GenericCatalystBlock(Properties properties, CatalystSounds sounds) {

        super(properties);
        this.sounds = sounds;
        this.registerDefaultState(getStateDefinition().any()
                .setValue(CATALYST_WORKING, false)
        );
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        // this is where the properties are actually added to the state
        builder.add(CATALYST_WORKING);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
    }

    public CatalystSounds getSounds() {
        return sounds;
    }
}
