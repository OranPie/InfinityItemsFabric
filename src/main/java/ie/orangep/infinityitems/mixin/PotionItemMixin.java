package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.PotionItem;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PotionItem.class)
public class PotionItemMixin {

    @Unique
    private static final ThreadLocal<Boolean> IisPotionInfinite = ThreadLocal.withInitial(() -> false);

    @Inject(method = "finishUsing", at = @At("HEAD"))
    private void iis_begin(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        IisPotionInfinite.set(InfinityItems.getConfig().enablePotionInfiniteUse && InfinityItems.isInfinity(stack));
    }

    @Redirect(method = "finishUsing",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;decrementUnlessCreative(ILnet/minecraft/entity/LivingEntity;)V"))
    private void iis_decrement(ItemStack stack, int amount, LivingEntity user) {
        if (InfinityItems.getConfig().enablePotionInfiniteUse && InfinityItems.isInfinity(stack)) {
            return;
        }
        stack.decrementUnlessCreative(amount, user);
    }

    @Redirect(method = "finishUsing",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerInventory;insertStack(Lnet/minecraft/item/ItemStack;)Z"))
    private boolean iis_insertStack(net.minecraft.entity.player.PlayerInventory inventory, ItemStack bottle) {
        if (IisPotionInfinite.get()) {
            return false;
        }
        return inventory.insertStack(bottle);
    }

    @Inject(method = "finishUsing", at = @At("RETURN"))
    private void iis_end(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        IisPotionInfinite.remove();
    }
}
