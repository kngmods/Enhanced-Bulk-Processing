package com.kng.create_ebp.content.smoking_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

import static com.kng.create_ebp.registry.BlockRegistry.POWERED_SMOKING_CATALYST_BE;

public class SmokingCatalystBlock extends GenericCatalystBlock implements IBE<SmokingCatalystBE> {

    private static final CatalystSounds SOUNDS = new CatalystSounds(
            () -> SoundEvents.FLINTANDSTEEL_USE,
            List.of(
                    () -> SoundEvents.FIRE_AMBIENT
            ),
            List.of(),
            1.0f, 1.0f, 5);

    public SmokingCatalystBlock(Properties properties) {
        super(properties, SOUNDS);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
    }

    @Override
    public Class<SmokingCatalystBE> getBlockEntityClass() {
        return SmokingCatalystBE.class;
    }

    @Override
    public BlockEntityType<? extends SmokingCatalystBE> getBlockEntityType() {
        return POWERED_SMOKING_CATALYST_BE.get();
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        IBE.onRemove(state, level, pos, newState);
    }
}
