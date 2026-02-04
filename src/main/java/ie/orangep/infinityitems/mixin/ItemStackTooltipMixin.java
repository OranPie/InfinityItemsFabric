package ie.orangep.infinityitems.mixin;

import ie.orangep.infinityitems.InfinityItems;
import java.util.List;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackTooltipMixin {

    @Inject(method = "getTooltip", at = @At("RETURN"))
    private void iis_getTooltip(PlayerEntity player, TooltipContext context,
                                CallbackInfoReturnable<List<Text>> cir) {
        if (!InfinityItems.getConfig().enableInfinityTooltip) {
            return;
        }
        ItemStack self = (ItemStack) (Object) this;
        if (!InfinityItems.isInfinity(self)) {
            return;
        }
        List<Text> tooltip = cir.getReturnValue();
        tooltip.add(new TranslatableText("tooltip.infinityitems.infinity").formatted(Formatting.AQUA));
    }
}
