package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.access.InfinitySpectralArrowAccessor;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpectralArrowEntity.class)
public abstract class SpectralArrowEntityMixin implements InfinitySpectralArrowAccessor {
    @Shadow
    private int duration;

    @Unique
    private boolean iis$infinitySpectral;

    @Override
    public void iis$setInfinitySpectral(boolean value) {
        this.iis$infinitySpectral = value;
        if (value && InfinityItems.getConfig().enableSpectralArrowInfiniteDuration) {
            this.duration = Integer.MAX_VALUE;
        }
    }

    @Override
    public boolean iis$isInfinitySpectral() {
        return this.iis$infinitySpectral;
    }

    @Inject(method = "onHit", at = @At("HEAD"))
    private void iis_onHit(CallbackInfo ci) {
        if (iis$infinitySpectral && InfinityItems.getConfig().enableSpectralArrowInfiniteDuration) {
            this.duration = Integer.MAX_VALUE;
        }
    }
}
