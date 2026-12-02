package com.kng.create_ebp.content.haunting_catalyst;

import com.kng.create_ebp.content.blasting_catalyst.BlastingCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

import static com.kng.create_ebp.registry.BlockRegistry.POWERED_HAUNTING_CATALYST_BE;

public class HauntingCatalystBlock  extends GenericCatalystBlock implements IBE<HauntingCatalystBE> {

    private static final CatalystSounds SOUNDS = new CatalystSounds(
            () -> SoundEvents.WITHER_AMBIENT,
            List.of(
                    () -> SoundEvents.FIRE_AMBIENT,
                    () -> SoundEvents.CAMPFIRE_CRACKLE

            ),
            List.of(),
            1.0f, 1.0f, 6);

    public static final List<SoundEvent> skeletonSounds = List.of(
            SoundEvents.SKELETON_AMBIENT,
            SoundEvents.WITHER_SKELETON_AMBIENT,
            SoundEvents.WITHER_SKELETON_STEP
    );

    public HauntingCatalystBlock(Properties properties) {
        super(properties, SOUNDS);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
    }

    @Override
    public Class<HauntingCatalystBE> getBlockEntityClass() {
        return HauntingCatalystBE.class;
    }

    @Override
    public BlockEntityType<? extends HauntingCatalystBE> getBlockEntityType() {
        return POWERED_HAUNTING_CATALYST_BE.get();
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        IBE.onRemove(state, level, pos, newState);
    }

    public void playSkeletonSound(Level level, BlockPos pos, int i)
    {
        if (i >= skeletonSounds.size()) return;
        level.playSound(null, pos, skeletonSounds.get(i), SoundSource.BLOCKS, 1.0f, 1.0f);
    }
}
