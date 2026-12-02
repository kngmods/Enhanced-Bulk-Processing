package com.kng.create_ebp.content.blasting_catalyst;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

import static com.kng.create_ebp.registry.BlockRegistry.POWERED_BLASTING_CATALYST_BE;

public class BlastingCatalystBlock extends GenericCatalystBlock implements IBE<BlastingCatalystBE> {

    private static final CatalystSounds SOUNDS = new CatalystSounds(
            () -> SoundEvents.LAVA_EXTINGUISH,
            List.of (
                    () -> SoundEvents.FIRE_AMBIENT,
                    () -> SoundEvents.BLASTFURNACE_FIRE_CRACKLE
            ),
            //() -> BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.withDefaultNamespace("block.basalt_deltas.additions")),
            List.of(
                    () -> SoundEvents.LAVA_AMBIENT,
                    () -> SoundEvents.LAVA_POP
                    //() -> SoundEvents.GHAST_SHOOT
            ),
            1.0f, 1.0f, 0);


    public BlastingCatalystBlock(Properties properties) {
        super(properties, SOUNDS);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
    }

    @Override
    public Class<BlastingCatalystBE> getBlockEntityClass() {
        return BlastingCatalystBE.class;
    }

    @Override
    public BlockEntityType<? extends BlastingCatalystBE> getBlockEntityType() {
        return POWERED_BLASTING_CATALYST_BE.get();
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        IBE.onRemove(state, level, pos, newState);
    }
}
