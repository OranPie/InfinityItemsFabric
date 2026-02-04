package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceBlockEntityMixin {

    @Inject(method = "getFuelTime", at = @At("HEAD"), cancellable = true)
    private void iis_getFuelTime(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (InfinityItems.getConfig().enableInfinityFuelAll
                && InfinityItems.isInfinity(stack)
                && AbstractFurnaceBlockEntity.canUseAsFuel(stack)
                && "SET_FUEL_TIME_MAX".equalsIgnoreCase(InfinityItems.getConfig().infinityFuelMode)) {
            cir.setReturnValue(Integer.MAX_VALUE);
            return;
        }
        if (InfinityItems.getConfig().enableLavaBucketInfiniteFuel
                && InfinityItems.isInfinity(stack)
                && stack.getItem() == Items.LAVA_BUCKET
                && "SET_FUEL_TIME_MAX".equalsIgnoreCase(InfinityItems.getConfig().infinityFuelMode)) {
            cir.setReturnValue(Integer.MAX_VALUE);
        }
    }

    @Redirect(method = "tick",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;decrement(I)V"))
    private static void iis_tickDecrement(ItemStack stack, int amount) {
        boolean infinityFuelAll = InfinityItems.getConfig().enableInfinityFuelAll
                && "PREVENT_DECREASE_COUNT".equalsIgnoreCase(InfinityItems.getConfig().infinityFuelMode)
                && InfinityItems.isInfinity(stack)
                && AbstractFurnaceBlockEntity.canUseAsFuel(stack);
        boolean infinityLava = InfinityItems.getConfig().enableLavaBucketInfiniteFuel
                && "PREVENT_DECREASE_COUNT".equalsIgnoreCase(InfinityItems.getConfig().infinityFuelMode)
                && InfinityItems.isInfinity(stack)
                && stack.getItem() == Items.LAVA_BUCKET;
        if (infinityFuelAll || infinityLava) {
            return;
        }
        stack.decrement(amount);
    }
}
