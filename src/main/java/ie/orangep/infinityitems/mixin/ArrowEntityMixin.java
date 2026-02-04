package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.access.InfinityArrowAccessor;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArrowEntity.class)
public abstract class ArrowEntityMixin implements InfinityArrowAccessor {
    @Shadow
    private Potion potion;

    @Shadow
    private Set<StatusEffectInstance> effects;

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

        boolean hasPotion = this.potion != null && this.potion != Potions.EMPTY;
        boolean hasCustom = this.effects != null && !this.effects.isEmpty();
        if (!hasPotion && !hasCustom) {
            return;
        }

        Entity cause = ((ProjectileEntity) (Object) this).getEffectCause();
        if (hasPotion) {
            for (StatusEffectInstance effect : this.potion.getEffects()) {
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

        if (hasCustom) {
            for (StatusEffectInstance effect : this.effects) {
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
}
