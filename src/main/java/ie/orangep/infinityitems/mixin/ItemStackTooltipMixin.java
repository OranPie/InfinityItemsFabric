package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackTooltipMixin {

    @Inject(method = "getTooltip", at = @At("RETURN"))
    private void iis_getTooltip(Item.TooltipContext context, PlayerEntity player, TooltipType type,
                                CallbackInfoReturnable<List<Text>> cir) {
        if (!InfinityItems.getConfig().enableInfinityTooltip) {
            return;
        }
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.isInfinity(self)) {
            return;
        }
        List<Text> tooltip = cir.getReturnValue();
        tooltip.add(Text.translatable("tooltip.infinityitems.infinity").formatted(Formatting.AQUA));
    }
}
