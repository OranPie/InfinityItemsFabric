package ie.orangep.infinityitems;

import ie.orangep.infinityitems.config.InfinityItemsConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BucketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.HungerManager;
import java.util.List;

public class InfinityItems implements ModInitializer {
    public static final String MOD_ID = "infinityitems";
    public static final String NBT_INFINITY_KEY = "iis_infinity";

    public static InfinityItemsConfig CONFIG;

    @Override
    public void onInitialize() {
        CONFIG = InfinityItemsConfig.load();

        if (getConfig().enableInjectCommand) {
            CommandRegistrationCallback.EVENT.register((dispatcher,  registryAccess, environment) ->
                    InfinityItemsCommands.register(dispatcher)
            );
        }
    }

    public static boolean isInfinity(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (getConfig().listAppliesToEffects && !isAllowedByList(stack)) {
            return false;
        }
        NbtComponent customData = stack.get(DataComponentTypes.CUSTOM_DATA);
        return customData != null && customData.getNbt().getBoolean(NBT_INFINITY_KEY);
    }

    public static void markInfinity(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        if (!isAllowedByList(stack)) {
            return;
        }
        NbtComponent.set(DataComponentTypes.CUSTOM_DATA, stack,
                nbt -> nbt.putBoolean(NBT_INFINITY_KEY, true));
        stack.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
    }

    public static void unmarkInfinity(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return;
        }
        NbtComponent.set(DataComponentTypes.CUSTOM_DATA, stack,
                nbt -> nbt.remove(NBT_INFINITY_KEY));
        stack.remove(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE);
    }

    public static boolean isBlockItem(ItemStack stack) {
        return stack.getItem() instanceof BlockItem;
    }

    public static boolean isBucketItem(ItemStack stack) {
        return stack.getItem() instanceof BucketItem;
    }

    public static boolean isTotem(ItemStack stack) {
        return stack.isOf(Items.TOTEM_OF_UNDYING);
    }

    public static boolean shouldIgnoreDurability(ItemStack stack) {
        return isInfinity(stack)
                && getConfig().enableNonBlockInfiniteDurability
                && !isBlockItem(stack)
                && !isBucketItem(stack)
                && !isTotem(stack);
    }

    public static int getMinimumCount(ItemStack stack) {
        if (!isInfinity(stack)) {
            return 0;
        }
        if (isBlockItem(stack)) {
            return getConfig().enableBlockInfinitePlace ? 1 : 0;
        }
        if (isBucketItem(stack)) {
            if (getConfig().enableBucketInfiniteUse) {
                return 1;
            }
            if (getConfig().enableLavaBucketInfiniteFuel && stack.isOf(Items.LAVA_BUCKET)) {
                return 1;
            }
            return 0;
        }
        if (isTotem(stack)) {
            return getConfig().enableTotemInfiniteUse ? 1 : 0;
        }
        if (stack.getMaxCount() > 1) {
            return getConfig().enableNonBlockMinStackTwo ? 2 : 0;
        }
        return 1;
    }

    public static boolean isAllowedByList(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        Identifier id = Registries.ITEM.getId(stack.getItem());
        List<String> whitelist = getConfig().whitelistItems;
        if (whitelist != null && !whitelist.isEmpty() && !whitelist.contains(id.toString())) {
            return false;
        }
        List<String> blacklist = getConfig().blacklistItems;
        if (blacklist != null && blacklist.contains(id.toString())) {
            return false;
        }
        return true;
    }

    public static boolean canApplyInfinity(ItemStack stack) {
        return isAllowedByList(stack);
    }

    public static boolean shouldApplyUseCost(ItemStack stack) {
        InfinityItemsConfig config = getConfig();
        return config.enableUseCost
                && (config.useCostExperienceLevels > 0 || config.useCostHunger > 0 || config.useCooldownTicks > 0)
                && isInfinity(stack);
    }

    public static boolean canUseWithCosts(PlayerEntity player, ItemStack stack) {
        InfinityItemsConfig config = getConfig();
        if (!shouldApplyUseCost(stack)) {
            return true;
        }
        if (player == null || player.getAbilities().creativeMode) {
            return true;
        }
        if (config.useCooldownTicks > 0 && player.getItemCooldownManager().isCoolingDown(stack.getItem())) {
            return false;
        }
        if (config.useCostExperienceLevels > 0 && player.experienceLevel < config.useCostExperienceLevels) {
            return false;
        }
        if (config.useCostHunger > 0) {
            HungerManager hunger = player.getHungerManager();
            if (hunger.getFoodLevel() < config.useCostHunger) {
                return false;
            }
        }
        return true;
    }

    public static void applyUseCosts(PlayerEntity player, ItemStack stack) {
        InfinityItemsConfig config = getConfig();
        if (!shouldApplyUseCost(stack)) {
            return;
        }
        if (player == null || player.getAbilities().creativeMode) {
            return;
        }
        if (config.useCostExperienceLevels > 0) {
            player.addExperienceLevels(-config.useCostExperienceLevels);
        }
        if (config.useCostHunger > 0) {
            HungerManager hunger = player.getHungerManager();
            hunger.setFoodLevel(Math.max(0, hunger.getFoodLevel() - config.useCostHunger));
        }
        if (config.useCooldownTicks > 0) {
            player.getItemCooldownManager().set(stack.getItem(), config.useCooldownTicks);
        }
    }

    public static InfinityItemsConfig getConfig() {
        if (CONFIG == null) {
            CONFIG = InfinityItemsConfig.load();
        }
        return CONFIG;
    }
}
