package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.access.InfinityArrowAccessor;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.component.type.PotionContentsComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArrowEntity.class)
public abstract class ArrowEntityMixin implements InfinityArrowAccessor {
    @Shadow
    protected abstract PotionContentsComponent getPotionContents();

    @Unique
    private boolean iis$infinityArrow;

    @Override
    public void iis$setInfinityArrow(boolean value) {
        this.iis$infinityArrow = value;
    }

    @Override
    public boolean iis$isInfinityArrow() {
        return this.iis$infinityArrow;
    }

    @Inject(method = "onHit", at = @At("TAIL"))
    private void iis_onHit(LivingEntity target, CallbackInfo ci) {
        if (!InfinityItems.getConfig().enablePotionArrowInfiniteDuration) {
            return;
        }
        if (!iis$infinityArrow) {
            return;
        }

        PotionContentsComponent contents = getPotionContents();
        if (contents == null || !contents.hasEffects()) {
            return;
        }

        Entity cause = ((ProjectileEntity) (Object) this).getEffectCause();
        for (StatusEffectInstance effect : contents.getEffects()) {
            StatusEffectInstance infinite = new StatusEffectInstance(
                    effect.getEffectType(),
                    Integer.MAX_VALUE,
                    effect.getAmplifier(),
                    effect.isAmbient(),
                    effect.shouldShowParticles()
            );
            target.addStatusEffect(infinite, cause);
        }
    }
}
