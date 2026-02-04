package ie.orangep.infinityitems.client;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.config.InfinityItemsConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class InfinityItemsConfigScreen {
    private InfinityItemsConfigScreen() {
    }

    public static Screen create(Screen parent) {
        InfinityItemsConfig current = InfinityItems.getConfig();
        InfinityItemsConfig working = current.copy();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.translatable("config.infinityitems.title"));

        builder.setSavingRunnable(() -> {
            working.save();
            InfinityItems.CONFIG = working;
        });

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.general"));
        ConfigCategory behavior = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.behavior"));
        ConfigCategory arrows = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.arrows"));
        ConfigCategory fuel = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.fuel"));
        ConfigCategory costs = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.costs"));
        ConfigCategory lists = builder.getOrCreateCategory(Text.translatable("config.infinityitems.category.lists"));

        general.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableInjectCommand"),
                        working.enableInjectCommand)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableInjectCommand.desc"))
                .setSaveConsumer(value -> working.enableInjectCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.injectLevelCost"),
                        working.injectLevelCost)
                .setDefaultValue(7)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.injectLevelCost.desc"))
                .setSaveConsumer(value -> working.injectLevelCost = value)
                .build());
        general.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableRemoveCommand"),
                        working.enableRemoveCommand)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableRemoveCommand.desc"))
                .setSaveConsumer(value -> working.enableRemoveCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.removeLevelCost"),
                        working.removeLevelCost)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.removeLevelCost.desc"))
                .setSaveConsumer(value -> working.removeLevelCost = value)
                .build());
        general.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableMoveCommand"),
                        working.enableMoveCommand)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableMoveCommand.desc"))
                .setSaveConsumer(value -> working.enableMoveCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.moveLevelCost"),
                        working.moveLevelCost)
                .setDefaultValue(7)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.moveLevelCost.desc"))
                .setSaveConsumer(value -> working.moveLevelCost = value)
                .build());

        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableBucketInfiniteUse"),
                        working.enableBucketInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableBucketInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enableBucketInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enablePotionInfiniteUse"),
                        working.enablePotionInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enablePotionInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enablePotionInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableTotemInfiniteUse"),
                        working.enableTotemInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableTotemInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enableTotemInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableNonBlockInfiniteDurability"),
                        working.enableNonBlockInfiniteDurability)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableNonBlockInfiniteDurability.desc"))
                .setSaveConsumer(value -> working.enableNonBlockInfiniteDurability = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableDurabilityFloor"),
                        working.enableDurabilityFloor)
                .setDefaultValue(false)
                .setTooltip(Text.translatable("config.infinityitems.enableDurabilityFloor.desc"))
                .setSaveConsumer(value -> working.enableDurabilityFloor = value)
                .build());
        behavior.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.durabilityFloor"),
                        working.durabilityFloor)
                .setDefaultValue(1)
                .setMin(1)
                .setTooltip(Text.translatable("config.infinityitems.durabilityFloor.desc"))
                .setSaveConsumer(value -> working.durabilityFloor = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableNonBlockMinStackTwo"),
                        working.enableNonBlockMinStackTwo)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableNonBlockMinStackTwo.desc"))
                .setSaveConsumer(value -> working.enableNonBlockMinStackTwo = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableBlockInfinitePlace"),
                        working.enableBlockInfinitePlace)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableBlockInfinitePlace.desc"))
                .setSaveConsumer(value -> working.enableBlockInfinitePlace = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableKeepInfinityOnDeath"),
                        working.enableKeepInfinityOnDeath)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableKeepInfinityOnDeath.desc"))
                .setSaveConsumer(value -> working.enableKeepInfinityOnDeath = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableInfinityTooltip"),
                        working.enableInfinityTooltip)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableInfinityTooltip.desc"))
                .setSaveConsumer(value -> working.enableInfinityTooltip = value)
                .build());

        arrows.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enablePotionArrowInfiniteDuration"),
                        working.enablePotionArrowInfiniteDuration)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enablePotionArrowInfiniteDuration.desc"))
                .setSaveConsumer(value -> working.enablePotionArrowInfiniteDuration = value)
                .build());
        arrows.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableSpectralArrowInfiniteDuration"),
                        working.enableSpectralArrowInfiniteDuration)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableSpectralArrowInfiniteDuration.desc"))
                .setSaveConsumer(value -> working.enableSpectralArrowInfiniteDuration = value)
                .build());

        fuel.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableLavaBucketInfiniteFuel"),
                        working.enableLavaBucketInfiniteFuel)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableLavaBucketInfiniteFuel.desc"))
                .setSaveConsumer(value -> working.enableLavaBucketInfiniteFuel = value)
                .build());
        fuel.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableInfinityFuelAll"),
                        working.enableInfinityFuelAll)
                .setDefaultValue(true)
                .setTooltip(Text.translatable("config.infinityitems.enableInfinityFuelAll.desc"))
                .setSaveConsumer(value -> working.enableInfinityFuelAll = value)
                .build());
        fuel.addEntry(entryBuilder.startStringDropdownMenu(
                        Text.translatable("config.infinityitems.infinityFuelMode"),
                        working.infinityFuelMode)
                .setSelections(java.util.Arrays.asList("SET_FUEL_TIME_MAX", "PREVENT_DECREASE_COUNT"))
                .setDefaultValue("SET_FUEL_TIME_MAX")
                .setTooltip(Text.translatable("config.infinityitems.infinityFuelMode.desc"))
                .setSaveConsumer(value -> working.infinityFuelMode = value)
                .build());

        costs.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.enableUseCost"),
                        working.enableUseCost)
                .setDefaultValue(false)
                .setTooltip(Text.translatable("config.infinityitems.enableUseCost.desc"))
                .setSaveConsumer(value -> working.enableUseCost = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.useCostExperienceLevels"),
                        working.useCostExperienceLevels)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.useCostExperienceLevels.desc"))
                .setSaveConsumer(value -> working.useCostExperienceLevels = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.useCostHunger"),
                        working.useCostHunger)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.useCostHunger.desc"))
                .setSaveConsumer(value -> working.useCostHunger = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        Text.translatable("config.infinityitems.useCooldownTicks"),
                        working.useCooldownTicks)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(Text.translatable("config.infinityitems.useCooldownTicks.desc"))
                .setSaveConsumer(value -> working.useCooldownTicks = value)
                .build());

        lists.addEntry(entryBuilder.startStrList(
                        Text.translatable("config.infinityitems.whitelistItems"),
                        working.whitelistItems)
                .setTooltip(Text.translatable("config.infinityitems.whitelistItems.desc"))
                .setSaveConsumer(value -> working.whitelistItems = value)
                .build());
        lists.addEntry(entryBuilder.startStrList(
                        Text.translatable("config.infinityitems.blacklistItems"),
                        working.blacklistItems)
                .setTooltip(Text.translatable("config.infinityitems.blacklistItems.desc"))
                .setSaveConsumer(value -> working.blacklistItems = value)
                .build());
        lists.addEntry(entryBuilder.startBooleanToggle(
                        Text.translatable("config.infinityitems.listAppliesToEffects"),
                        working.listAppliesToEffects)
                .setDefaultValue(false)
                .setTooltip(Text.translatable("config.infinityitems.listAppliesToEffects.desc"))
                .setSaveConsumer(value -> working.listAppliesToEffects = value)
                .build());

        return builder.build();
    }
}
