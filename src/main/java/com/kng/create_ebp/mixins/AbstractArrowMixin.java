package com.kng.create_ebp.mixins;

import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import org.jline.utils.Log;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin {

    @Inject(method = "onHitBlock", at = @At("TAIL"), require = 1)
    private void mod$explode(CallbackInfo ci) {
        Log.info("ARROW AROW");
        AbstractArrow arrow = (AbstractArrow) (Object) this;
        Level level = arrow.level();
        if (level.isClientSide) {
            return;
        }
        level.explode(arrow, arrow.getX(), arrow.getY(), arrow.getZ(),
                100.0f, Level.ExplosionInteraction.TNT);
        arrow.discard();

    }
}
