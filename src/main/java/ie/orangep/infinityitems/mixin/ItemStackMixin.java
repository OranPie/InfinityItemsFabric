package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import java.util.function.Consumer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow
    public abstract void setCount(int count);

    @Shadow
    public abstract ItemStack copy();

    @Shadow
    public abstract int getDamage();

    @Shadow
    public abstract int getMaxDamage();

    @Shadow
    public abstract void setDamage(int damage);

    @Shadow
    private int count;

    private boolean iis_shouldCancelDamage(ItemStack self, int amount) {
        if (!InfinityItems.shouldIgnoreDurability(self)) {
            return false;
        }
        if (InfinityItems.getConfig().enableDurabilityFloor) {
            int floor = Math.max(1, InfinityItems.getConfig().durabilityFloor);
            int maxDamage = getMaxDamage();
            int damage = getDamage();
            int maxAllowed = Math.max(0, maxDamage - floor);
            if (damage >= maxAllowed) {
                return true;
            }
            if (damage + amount > maxAllowed) {
                setDamage(maxAllowed);
                return true;
            }
            return false;
        }
        return true;
    }

    @Inject(method = "decrement(I)V", at = @At("HEAD"), cancellable = true)
    private void iis_decrement(int amount, CallbackInfo ci) {
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.isInfinity(self)) {
            return;
        }

        int minimum = InfinityItems.getMinimumCount(self);
        if (minimum <= 0) {
            return;
        }
        if (this.count - amount < minimum) {
            if (this.count != minimum) {
                setCount(minimum);
            }
            ci.cancel();
        }
    }

    @Inject(method = "split(I)Lnet/minecraft/item/ItemStack;", at = @At("HEAD"), cancellable = true)
    private void iis_split(int amount, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.isInfinity(self)) {
            return;
        }

        int minimum = InfinityItems.getMinimumCount(self);
        if (minimum <= 0) {
            return;
        }

        int current = this.count;
        if (amount >= current) {
            ItemStack result = copy();
            setCount(0);
            cir.setReturnValue(result);
            return;
        }

        int maxRemovable = current - minimum;
        if (maxRemovable <= 0) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }

        int actual = Math.min(amount, maxRemovable);
        ItemStack result = copy();
        result.setCount(actual);
        setCount(current - actual);
        cir.setReturnValue(result);
    }

    @Inject(method = "damage(ILnet/minecraft/server/world/ServerWorld;Lnet/minecraft/server/network/ServerPlayerEntity;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"), cancellable = true)
    private void iis_damage(int amount, ServerWorld world, ServerPlayerEntity player,
                            Consumer<Item> breakCallback, CallbackInfo ci) {
        ItemStack self = (ItemStack) (Object) this;
        if (iis_shouldCancelDamage(self, amount)) {
            ci.cancel();
        }
    }

    @Inject(method = "damage(ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)V",
            at = @At("HEAD"), cancellable = true)
    private void iis_damage(int amount, LivingEntity entity, EquipmentSlot slot, CallbackInfo ci) {
        ItemStack self = (ItemStack) (Object) this;
        if (iis_shouldCancelDamage(self, amount)) {
            ci.cancel();
        }
    }

    @Inject(method = "damage(ILnet/minecraft/item/ItemConvertible;Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)Lnet/minecraft/item/ItemStack;",
            at = @At("HEAD"), cancellable = true)
    private void iis_damage(int amount, ItemConvertible item, LivingEntity entity, EquipmentSlot slot,
                            CallbackInfoReturnable<ItemStack> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (iis_shouldCancelDamage(self, amount)) {
            cir.setReturnValue(self);
        }
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void iis_use(World world, PlayerEntity user, Hand hand,
                         CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.shouldApplyUseCost(self)) {
            if (InfinityItems.isInfinity(self)
                    && self.get(DataComponentTypes.FOOD) != null
                    && user != null
                    && !user.canConsume(false)) {
                user.setCurrentHand(hand);
                cir.setReturnValue(TypedActionResult.consume(self));
            }
            return;
        }
        if (!InfinityItems.canUseWithCosts(user, self)) {
            cir.setReturnValue(TypedActionResult.fail(self));
        }
    }

    @Inject(method = "use", at = @At("RETURN"))
    private void iis_useReturn(World world, PlayerEntity user, Hand hand,
                               CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
        if (world.isClient) {
            return;
        }
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.shouldApplyUseCost(self)) {
            return;
        }
        TypedActionResult<ItemStack> result = cir.getReturnValue();
        if (result != null && result.getResult().isAccepted()) {
            InfinityItems.applyUseCosts(user, self);
        }
    }

    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    private void iis_useOnBlock(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.shouldApplyUseCost(self)) {
            return;
        }
        PlayerEntity player = context.getPlayer();
        if (player != null && !InfinityItems.canUseWithCosts(player, self)) {
            cir.setReturnValue(ActionResult.FAIL);
        }
    }

    @Inject(method = "useOnBlock", at = @At("RETURN"))
    private void iis_useOnBlockReturn(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (context.getWorld().isClient) {
            return;
        }
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.shouldApplyUseCost(self)) {
            return;
        }
        ActionResult result = cir.getReturnValue();
        if (result != null && result.isAccepted()) {
            PlayerEntity player = context.getPlayer();
            if (player != null) {
                InfinityItems.applyUseCosts(player, self);
            }
        }
    }

    @Inject(method = "hasGlint", at = @At("HEAD"), cancellable = true)
    private void iis_hasGlint(CallbackInfoReturnable<Boolean> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (InfinityItems.isInfinity(self)) {
            cir.setReturnValue(true);
        }
    }
}
