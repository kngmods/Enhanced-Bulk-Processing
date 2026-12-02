package com.kng.create_ebp.mixins;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.kinetics.fan.processing.AllFanProcessingTypes;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;

@Mixin(FanProcessingType.class)
public interface FanProcessingTypeMixin {


    @Inject(method = "getAt", at = @At("HEAD"), cancellable = true)
    private static void mod$isPowered(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {

    }
}