package ie.orangep.infinityitems;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Hand;

public final class InfinityItemsCommands {
    private InfinityItemsCommands() {
    }

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        LiteralArgumentBuilder<ServerCommandSource> root = CommandManager.literal("inject")
                .requires(source -> source.getEntity() instanceof ServerPlayerEntity)
                .executes(context -> inject(context.getSource(), null))
                .then(CommandManager.literal("mainhand")
                        .executes(context -> inject(context.getSource(), Hand.MAIN_HAND)))
                .then(CommandManager.literal("offhand")
                        .executes(context -> inject(context.getSource(), Hand.OFF_HAND)));

        if (InfinityItems.getConfig().enableRemoveCommand) {
            root.then(CommandManager.literal("remove")
                    .executes(context -> remove(context.getSource(), null))
                    .then(CommandManager.literal("mainhand")
                            .executes(context -> remove(context.getSource(), Hand.MAIN_HAND)))
                    .then(CommandManager.literal("offhand")
                            .executes(context -> remove(context.getSource(), Hand.OFF_HAND))));
        }

        if (InfinityItems.getConfig().enableMoveCommand) {
            root.then(CommandManager.literal("move")
                    .then(CommandManager.literal("mainhand")
                            .then(CommandManager.literal("offhand")
                                    .executes(context -> move(context.getSource(), Hand.MAIN_HAND, Hand.OFF_HAND))))
                    .then(CommandManager.literal("offhand")
                            .then(CommandManager.literal("mainhand")
                                    .executes(context -> move(context.getSource(), Hand.OFF_HAND, Hand.MAIN_HAND)))));
        }

        dispatcher.register(root);
    }

    private static int inject(ServerCommandSource source, Hand handOverride) throws CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayer();
        ItemStack target = resolveTargetStack(player, handOverride);
        if (target.isEmpty()) {
            source.sendError(new TranslatableText("command.infinityitems.inject.no_item"));
            return 0;
        }

        if (InfinityItems.isInfinity(target)) {
            source.sendError(new TranslatableText("command.infinityitems.inject.already"));
            return 0;
        }
        if (!InfinityItems.canApplyInfinity(target)) {
            source.sendError(new TranslatableText("command.infinityitems.inject.blocked"));
            return 0;
        }

        int cost = Math.max(0, InfinityItems.getConfig().injectLevelCost);
        if (!player.getAbilities().creativeMode && player.experienceLevel < cost) {
            source.sendError(new TranslatableText("command.infinityitems.inject.level", cost));
            return 0;
        }

        if (!player.getAbilities().creativeMode && cost > 0) {
            player.addExperienceLevels(-cost);
        }

        InfinityItems.markInfinity(target);
        target.setDamage(0);

        int minimum = InfinityItems.getMinimumCount(target);
        if (!InfinityItems.isBlockItem(target) && !InfinityItems.isBucketItem(target) && !InfinityItems.isTotem(target)) {
            if (InfinityItems.getConfig().enableNonBlockMinStackTwo
                    && target.getMaxCount() > 1
                    && target.getCount() < 2) {
                target.setCount(2);
            }
        } else if (target.getCount() < minimum) {
            target.setCount(minimum);
        }

        source.sendFeedback(new TranslatableText("command.infinityitems.inject.success"), true);
        return 1;
    }

    private static int remove(ServerCommandSource source, Hand handOverride) throws CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayer();
        ItemStack target = resolveTargetStack(player, handOverride);
        if (target.isEmpty()) {
            source.sendError(new TranslatableText("command.infinityitems.remove.no_item"));
            return 0;
        }
        if (!InfinityItems.isInfinity(target)) {
            source.sendError(new TranslatableText("command.infinityitems.remove.missing"));
            return 0;
        }

        int cost = Math.max(0, InfinityItems.getConfig().removeLevelCost);
        if (!player.getAbilities().creativeMode && player.experienceLevel < cost) {
            source.sendError(new TranslatableText("command.infinityitems.remove.level", cost));
            return 0;
        }
        if (!player.getAbilities().creativeMode && cost > 0) {
            player.addExperienceLevels(-cost);
        }

        InfinityItems.unmarkInfinity(target);
        source.sendFeedback(new TranslatableText("command.infinityitems.remove.success"), true);
        return 1;
    }

    private static int move(ServerCommandSource source, Hand from, Hand to) throws CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayer();
        ItemStack sourceStack = player.getStackInHand(from);
        ItemStack targetStack = player.getStackInHand(to);
        if (sourceStack.isEmpty() || targetStack.isEmpty()) {
            source.sendError(new TranslatableText("command.infinityitems.move.need_both"));
            return 0;
        }
        if (!InfinityItems.isInfinity(sourceStack)) {
            source.sendError(new TranslatableText("command.infinityitems.move.source_missing"));
            return 0;
        }
        if (InfinityItems.isInfinity(targetStack)) {
            source.sendError(new TranslatableText("command.infinityitems.move.target_has"));
            return 0;
        }
        if (!InfinityItems.canApplyInfinity(targetStack)) {
            source.sendError(new TranslatableText("command.infinityitems.move.blocked"));
            return 0;
        }

        int cost = Math.max(0, InfinityItems.getConfig().moveLevelCost);
        if (!player.getAbilities().creativeMode && player.experienceLevel < cost) {
            source.sendError(new TranslatableText("command.infinityitems.move.level", cost));
            return 0;
        }
        if (!player.getAbilities().creativeMode && cost > 0) {
            player.addExperienceLevels(-cost);
        }

        InfinityItems.unmarkInfinity(sourceStack);
        InfinityItems.markInfinity(targetStack);
        source.sendFeedback(new TranslatableText("command.infinityitems.move.success"), true);
        return 1;
    }

    private static ItemStack resolveTargetStack(ServerPlayerEntity player, Hand handOverride) {
        if (handOverride != null) {
            return player.getStackInHand(handOverride);
        }
        ItemStack main = player.getStackInHand(Hand.MAIN_HAND);
        if (!main.isEmpty()) {
            return main;
        }
        return player.getStackInHand(Hand.OFF_HAND);
    }
}
