package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerInventory.class)
public abstract class PlayerInventoryMixin {
    @Shadow
    public abstract int size();

    @Shadow
    public abstract ItemStack getStack(int slot);

    @Shadow
    public abstract void setStack(int slot, ItemStack stack);

    @Shadow
    @Final
    public PlayerEntity player;

    @Inject(method = "dropAll", at = @At("HEAD"), cancellable = true)
    private void iis_dropAll(CallbackInfo ci) {
        if (!InfinityItems.getConfig().enableKeepInfinityOnDeath) {
            return;
        }
        for (int i = 0; i < size(); i++) {
            ItemStack stack = getStack(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (InfinityItems.isInfinity(stack)) {
                continue;
            }
            player.dropItem(stack, true, false);
            setStack(i, ItemStack.EMPTY);
        }
        ci.cancel();
    }
}
