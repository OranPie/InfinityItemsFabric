package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.access.InfinitySpectralArrowAccessor;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpectralArrowItem;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpectralArrowItem.class)
public class SpectralArrowItemMixin {

    @Inject(method = "createArrow", at = @At("RETURN"))
    private void iis_createArrow(World world, ItemStack stack, LivingEntity shooter,
                                 CallbackInfoReturnable<PersistentProjectileEntity> cir) {
        if (!InfinityItems.getConfig().enableSpectralArrowInfiniteDuration) {
            return;
        }
        if (!InfinityItems.isInfinity(stack)) {
            return;
        }
        PersistentProjectileEntity projectile = cir.getReturnValue();
        if (projectile instanceof SpectralArrowEntity) {
            ((InfinitySpectralArrowAccessor) projectile).iis$setInfinitySpectral(true);
        }
    }
}
