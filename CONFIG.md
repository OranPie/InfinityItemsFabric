# InfinityItems 配置说明

配置文件：`config/iis-config.json`  
加载时机：游戏启动时读取；修改后需重启或通过 GUI 保存。

## 命令

- `enableInjectCommand`  
  是否启用 `/inject` 指令。
- `injectLevelCost`  
  `/inject` 消耗的经验等级（默认 7）。
- `enableRemoveCommand`  
  是否启用 `/inject remove`。
- `removeLevelCost`  
  `/inject remove` 消耗的经验等级。
- `enableMoveCommand`  
  是否启用 `/inject move`。
- `moveLevelCost`  
  `/inject move` 消耗的经验等级。

## 基础行为

- `enableBucketInfiniteUse`  
  无限附魔的桶使用后不会变为空桶。
- `enablePotionInfiniteUse`  
  无限附魔药水饮用后不会生成空瓶。
- `enableTotemInfiniteUse`  
  无限附魔不死图腾触发后不会消失。
- `enableNonBlockInfiniteDurability`  
  非方块/非桶/非图腾物品耐久不再消耗。
- `enableDurabilityFloor`  
  启用“耐久阈值”，不再完全无限。
- `durabilityFloor`  
  最低剩余耐久（启用阈值时生效）。
- `enableNonBlockMinStackTwo`  
  非方块可堆叠物品最小堆叠为 2。
- `enableBlockInfinitePlace`  
  方块物品最小堆叠为 1，可无限放置。
- `enableKeepInfinityOnDeath`  
  玩家死亡时无限附魔物品不会掉落。
- `enableInfinityTooltip`  
  Tooltip 显示“∞ 无限附魔”。

## 箭相关

- `enablePotionArrowInfiniteDuration`  
  无限附魔药水箭命中后效果时长为无限。
- `enableSpectralArrowInfiniteDuration`  
  无限附魔光灵箭命中后发光时长为无限。

## 燃料

- `enableLavaBucketInfiniteFuel`  
  无限附魔岩浆桶可无限作为燃料。
- `enableInfinityFuelAll`  
  所有燃料若被无限附魔则可无限使用。
- `infinityFuelMode`  
  燃料无限方式：  
  - `SET_FUEL_TIME_MAX`：把燃烧时间设为极大值  
  - `PREVENT_DECREASE_COUNT`：阻止燃料数量减少

## 使用成本 / 冷却

- `enableUseCost`  
  右键使用/放置时消耗经验、饥饿或冷却。
- `useCostExperienceLevels`  
  每次使用消耗的经验等级。
- `useCostHunger`  
  每次使用消耗的饥饿值。
- `useCooldownTicks`  
  每次使用后的冷却 Tick。

## 白名单/黑名单

- `whitelistItems`  
  白名单（非空时仅允许这些物品被附魔无限）。
  格式示例：`["minecraft:diamond_sword", "minecraft:bow"]`
- `blacklistItems`  
  黑名单（禁止附魔无限）。
- `listAppliesToEffects`  
  启用后，名单也会影响已附魔物品的效果生效。
