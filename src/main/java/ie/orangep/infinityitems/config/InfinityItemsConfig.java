package ie.orangep.infinityitems.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class InfinityItemsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "iis-config.json";

    public boolean enableInjectCommand = true;
    public int injectLevelCost = 7;
    public boolean enableRemoveCommand = true;
    public int removeLevelCost = 0;
    public boolean enableMoveCommand = true;
    public int moveLevelCost = 7;

    public boolean enableBucketInfiniteUse = true;
    public boolean enablePotionInfiniteUse = true;
    public boolean enableTotemInfiniteUse = true;
    public boolean enableNonBlockInfiniteDurability = true;
    public boolean enableDurabilityFloor = false;
    public int durabilityFloor = 1;
    public boolean enableNonBlockMinStackTwo = true;
    public boolean enableBlockInfinitePlace = true;
    public boolean enablePotionArrowInfiniteDuration = true;
    public boolean enableSpectralArrowInfiniteDuration = true;
    public boolean enableLavaBucketInfiniteFuel = true;
    public boolean enableInfinityFuelAll = true;
    public String infinityFuelMode = "SET_FUEL_TIME_MAX";
    public boolean enableKeepInfinityOnDeath = true;

    public boolean enableInfinityTooltip = true;
    public boolean enableUseCost = false;
    public int useCostExperienceLevels = 0;
    public int useCostHunger = 0;
    public int useCooldownTicks = 0;

    public List<String> whitelistItems = new ArrayList<>();
    public List<String> blacklistItems = new ArrayList<>();
    public boolean listAppliesToEffects = false;

    public InfinityItemsConfig copy() {
        InfinityItemsConfig copy = new InfinityItemsConfig();
        copy.enableInjectCommand = this.enableInjectCommand;
        copy.injectLevelCost = this.injectLevelCost;
        copy.enableRemoveCommand = this.enableRemoveCommand;
        copy.removeLevelCost = this.removeLevelCost;
        copy.enableMoveCommand = this.enableMoveCommand;
        copy.moveLevelCost = this.moveLevelCost;
        copy.enableBucketInfiniteUse = this.enableBucketInfiniteUse;
        copy.enablePotionInfiniteUse = this.enablePotionInfiniteUse;
        copy.enableTotemInfiniteUse = this.enableTotemInfiniteUse;
        copy.enableNonBlockInfiniteDurability = this.enableNonBlockInfiniteDurability;
        copy.enableDurabilityFloor = this.enableDurabilityFloor;
        copy.durabilityFloor = this.durabilityFloor;
        copy.enableNonBlockMinStackTwo = this.enableNonBlockMinStackTwo;
        copy.enableBlockInfinitePlace = this.enableBlockInfinitePlace;
        copy.enablePotionArrowInfiniteDuration = this.enablePotionArrowInfiniteDuration;
        copy.enableSpectralArrowInfiniteDuration = this.enableSpectralArrowInfiniteDuration;
        copy.enableLavaBucketInfiniteFuel = this.enableLavaBucketInfiniteFuel;
        copy.enableInfinityFuelAll = this.enableInfinityFuelAll;
        copy.infinityFuelMode = this.infinityFuelMode;
        copy.enableKeepInfinityOnDeath = this.enableKeepInfinityOnDeath;
        copy.enableInfinityTooltip = this.enableInfinityTooltip;
        copy.enableUseCost = this.enableUseCost;
        copy.useCostExperienceLevels = this.useCostExperienceLevels;
        copy.useCostHunger = this.useCostHunger;
        copy.useCooldownTicks = this.useCooldownTicks;
        copy.whitelistItems = new ArrayList<>(this.whitelistItems);
        copy.blacklistItems = new ArrayList<>(this.blacklistItems);
        copy.listAppliesToEffects = this.listAppliesToEffects;
        return copy;
    }

    public static InfinityItemsConfig load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                InfinityItemsConfig config = GSON.fromJson(reader, InfinityItemsConfig.class);
                return config == null ? new InfinityItemsConfig() : config;
            } catch (IOException ignored) {
                return new InfinityItemsConfig();
            }
        }

        InfinityItemsConfig config = new InfinityItemsConfig();
        config.save();
        return config;
    }

    public void save() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException ignored) {
            // ignore config write failures to avoid crashing on startup
        }
    }
}
