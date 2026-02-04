package ie.orangep.infinityitems.client;

import ie.orangep.infinityitems.InfinityItems;
import ie.orangep.infinityitems.config.InfinityItemsConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;

public final class InfinityItemsConfigScreen {
    private InfinityItemsConfigScreen() {
    }

    public static Screen create(Screen parent) {
        InfinityItemsConfig current = InfinityItems.getConfig();
        InfinityItemsConfig working = current.copy();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(new TranslatableText("config.infinityitems.title"));

        builder.setSavingRunnable(() -> {
            working.save();
            InfinityItems.CONFIG = working;
        });

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.general"));
        ConfigCategory behavior = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.behavior"));
        ConfigCategory arrows = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.arrows"));
        ConfigCategory fuel = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.fuel"));
        ConfigCategory costs = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.costs"));
        ConfigCategory lists = builder.getOrCreateCategory(new TranslatableText("config.infinityitems.category.lists"));

        general.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableInjectCommand"),
                        working.enableInjectCommand)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableInjectCommand.desc"))
                .setSaveConsumer(value -> working.enableInjectCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.injectLevelCost"),
                        working.injectLevelCost)
                .setDefaultValue(7)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.injectLevelCost.desc"))
                .setSaveConsumer(value -> working.injectLevelCost = value)
                .build());
        general.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableRemoveCommand"),
                        working.enableRemoveCommand)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableRemoveCommand.desc"))
                .setSaveConsumer(value -> working.enableRemoveCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.removeLevelCost"),
                        working.removeLevelCost)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.removeLevelCost.desc"))
                .setSaveConsumer(value -> working.removeLevelCost = value)
                .build());
        general.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableMoveCommand"),
                        working.enableMoveCommand)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableMoveCommand.desc"))
                .setSaveConsumer(value -> working.enableMoveCommand = value)
                .build());
        general.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.moveLevelCost"),
                        working.moveLevelCost)
                .setDefaultValue(7)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.moveLevelCost.desc"))
                .setSaveConsumer(value -> working.moveLevelCost = value)
                .build());

        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableBucketInfiniteUse"),
                        working.enableBucketInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableBucketInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enableBucketInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enablePotionInfiniteUse"),
                        working.enablePotionInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enablePotionInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enablePotionInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableTotemInfiniteUse"),
                        working.enableTotemInfiniteUse)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableTotemInfiniteUse.desc"))
                .setSaveConsumer(value -> working.enableTotemInfiniteUse = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableNonBlockInfiniteDurability"),
                        working.enableNonBlockInfiniteDurability)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableNonBlockInfiniteDurability.desc"))
                .setSaveConsumer(value -> working.enableNonBlockInfiniteDurability = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableDurabilityFloor"),
                        working.enableDurabilityFloor)
                .setDefaultValue(false)
                .setTooltip(new TranslatableText("config.infinityitems.enableDurabilityFloor.desc"))
                .setSaveConsumer(value -> working.enableDurabilityFloor = value)
                .build());
        behavior.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.durabilityFloor"),
                        working.durabilityFloor)
                .setDefaultValue(1)
                .setMin(1)
                .setTooltip(new TranslatableText("config.infinityitems.durabilityFloor.desc"))
                .setSaveConsumer(value -> working.durabilityFloor = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableNonBlockMinStackTwo"),
                        working.enableNonBlockMinStackTwo)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableNonBlockMinStackTwo.desc"))
                .setSaveConsumer(value -> working.enableNonBlockMinStackTwo = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableBlockInfinitePlace"),
                        working.enableBlockInfinitePlace)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableBlockInfinitePlace.desc"))
                .setSaveConsumer(value -> working.enableBlockInfinitePlace = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableKeepInfinityOnDeath"),
                        working.enableKeepInfinityOnDeath)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableKeepInfinityOnDeath.desc"))
                .setSaveConsumer(value -> working.enableKeepInfinityOnDeath = value)
                .build());
        behavior.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableInfinityTooltip"),
                        working.enableInfinityTooltip)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableInfinityTooltip.desc"))
                .setSaveConsumer(value -> working.enableInfinityTooltip = value)
                .build());

        arrows.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enablePotionArrowInfiniteDuration"),
                        working.enablePotionArrowInfiniteDuration)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enablePotionArrowInfiniteDuration.desc"))
                .setSaveConsumer(value -> working.enablePotionArrowInfiniteDuration = value)
                .build());
        arrows.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableSpectralArrowInfiniteDuration"),
                        working.enableSpectralArrowInfiniteDuration)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableSpectralArrowInfiniteDuration.desc"))
                .setSaveConsumer(value -> working.enableSpectralArrowInfiniteDuration = value)
                .build());

        fuel.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableLavaBucketInfiniteFuel"),
                        working.enableLavaBucketInfiniteFuel)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableLavaBucketInfiniteFuel.desc"))
                .setSaveConsumer(value -> working.enableLavaBucketInfiniteFuel = value)
                .build());
        fuel.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableInfinityFuelAll"),
                        working.enableInfinityFuelAll)
                .setDefaultValue(true)
                .setTooltip(new TranslatableText("config.infinityitems.enableInfinityFuelAll.desc"))
                .setSaveConsumer(value -> working.enableInfinityFuelAll = value)
                .build());
        fuel.addEntry(entryBuilder.startStringDropdownMenu(
                        new TranslatableText("config.infinityitems.infinityFuelMode"),
                        working.infinityFuelMode)
                .setSelections(java.util.Arrays.asList("SET_FUEL_TIME_MAX", "PREVENT_DECREASE_COUNT"))
                .setDefaultValue("SET_FUEL_TIME_MAX")
                .setTooltip(new TranslatableText("config.infinityitems.infinityFuelMode.desc"))
                .setSaveConsumer(value -> working.infinityFuelMode = value)
                .build());

        costs.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.enableUseCost"),
                        working.enableUseCost)
                .setDefaultValue(false)
                .setTooltip(new TranslatableText("config.infinityitems.enableUseCost.desc"))
                .setSaveConsumer(value -> working.enableUseCost = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.useCostExperienceLevels"),
                        working.useCostExperienceLevels)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.useCostExperienceLevels.desc"))
                .setSaveConsumer(value -> working.useCostExperienceLevels = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.useCostHunger"),
                        working.useCostHunger)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.useCostHunger.desc"))
                .setSaveConsumer(value -> working.useCostHunger = value)
                .build());
        costs.addEntry(entryBuilder.startIntField(
                        new TranslatableText("config.infinityitems.useCooldownTicks"),
                        working.useCooldownTicks)
                .setDefaultValue(0)
                .setMin(0)
                .setTooltip(new TranslatableText("config.infinityitems.useCooldownTicks.desc"))
                .setSaveConsumer(value -> working.useCooldownTicks = value)
                .build());

        lists.addEntry(entryBuilder.startStrList(
                        new TranslatableText("config.infinityitems.whitelistItems"),
                        working.whitelistItems)
                .setTooltip(new TranslatableText("config.infinityitems.whitelistItems.desc"))
                .setSaveConsumer(value -> working.whitelistItems = value)
                .build());
        lists.addEntry(entryBuilder.startStrList(
                        new TranslatableText("config.infinityitems.blacklistItems"),
                        working.blacklistItems)
                .setTooltip(new TranslatableText("config.infinityitems.blacklistItems.desc"))
                .setSaveConsumer(value -> working.blacklistItems = value)
                .build());
        lists.addEntry(entryBuilder.startBooleanToggle(
                        new TranslatableText("config.infinityitems.listAppliesToEffects"),
                        working.listAppliesToEffects)
                .setDefaultValue(false)
                .setTooltip(new TranslatableText("config.infinityitems.listAppliesToEffects.desc"))
                .setSaveConsumer(value -> working.listAppliesToEffects = value)
                .build());

        return builder.build();
    }
}
