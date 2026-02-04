package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.access.InfinityArrowAccessor;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TippedArrowItem;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArrowItem.class)
public class ArrowItemMixin {

    @Inject(method = "createArrow", at = @At("RETURN"))
    private void iis_createArrow(World world, ItemStack stack, LivingEntity shooter,
                                 CallbackInfoReturnable<PersistentProjectileEntity> cir) {
        if (!InfinityItems.getConfig().enablePotionArrowInfiniteDuration) {
            return;
        }
        if (!InfinityItems.isInfinity(stack)) {
            return;
        }
        if (!(stack.getItem() instanceof TippedArrowItem)) {
            return;
        }
        PersistentProjectileEntity projectile = cir.getReturnValue();
        if (projectile instanceof ArrowEntity) {
            ((InfinityArrowAccessor) projectile).iis$setInfinityArrow(true);
        }
    }
}
