package com.kng.create_ebp.mixins;

import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBE;
import com.kng.create_ebp.content.generic_catalyst.GenericCatalystBlock;
import com.simibubi.create.content.kinetics.fan.AirCurrent;
import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import com.simibubi.create.content.kinetics.fan.IAirCurrentSource;
import com.simibubi.create.content.kinetics.fan.processing.AllFanProcessingTypes;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

import static com.kng.create_ebp.CreateEnhancedBulkProcessing.LOGGER;

@Mixin(AirCurrent.class)
public abstract class AirCurrentMixin {

    @Shadow
    @Final
    public IAirCurrentSource source;

    @Unique
    private final List<BlockPos> bulkmedia$catalysts = new ArrayList<>();

    @Inject(method = "rebuild", at = @At("HEAD"))
    private void bulkmedia$clear(CallbackInfo ci) {
        bulkmedia$catalysts.clear();
    }

    @Redirect(method = "rebuild", at = @At(value = "INVOKE",
            target = "Lcom/simibubi/create/content/kinetics/fan/processing/FanProcessingType;getAt(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lcom/simibubi/create/content/kinetics/fan/processing/FanProcessingType;"))
    private FanProcessingType bulkmedia$track(Level level, BlockPos pos) {
        FanProcessingType type = FanProcessingType.getAt(level, pos);
        if (type != null && level.getBlockEntity(pos) instanceof GenericCatalystBE) {
            bulkmedia$catalysts.add(pos.immutable());
        }
        BlockState state = level.getBlockState(pos);

        boolean powered = state.hasProperty(GenericCatalystBlock.CATALYST_WORKING)
                && state.getValue(GenericCatalystBlock.CATALYST_WORKING);
        boolean isBuiltIn = type == AllFanProcessingTypes.BLASTING
                || type == AllFanProcessingTypes.HAUNTING
                || type == AllFanProcessingTypes.SMOKING
                || type == AllFanProcessingTypes.SPLASHING;

        if (!powered && isBuiltIn) {
            return null;
        }

        return type;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void bulkmedia$consume(CallbackInfo ci) {
        if (bulkmedia$catalysts.isEmpty())
            return;
        Level level = source.getAirCurrentWorld();
        float speed = source.getMaxDistance();
        if (level == null || level.isClientSide || speed == 0)
            return;

        boolean changed = false;
        for (BlockPos pos : bulkmedia$catalysts) {
            if (level.getBlockEntity(pos) instanceof GenericCatalystBE consumer && consumer.consume(speed - 2.0f).stateChanged())
                changed = true;
        }
        // Wymusza rebuild() w nastepnym ticku wentylatora, zeby segment bez medium natychmiast przestal dzialac.
        if (changed && source instanceof EncasedFanBlockEntity fan)
            fan.blockInFrontChanged();
    }
}
