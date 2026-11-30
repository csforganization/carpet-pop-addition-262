# 更新日志

## 0.2.1+mc26.2 — 2026-11-30

首个面向 Minecraft 26.2 的正式发布，内容移植自 `carpet-pop-addition-v2.1-mc26.3`。

### 功能

- `craftableEndPortalFrame`：可合成末地传送门框架（规则开启时配方才会被数据包加载）。
- `mineableEndPortalFrame`：末地传送门框架可挖掘（硬度 50）。
- `breakableEndPortal`：末地传送门方块可破坏（硬度 0.3）。
- `scaleCommand`：允许所有玩家用 `/scale <0.1|0.5|1.0>` 修改自身 `minecraft:scale` 属性。
- `/scale query` 查看当前基础值与生效值，`/scale` 输出用法提示。
- 规则名称与描述提供中英文本地化，规则分类为 `pop`，默认全部关闭。

### 移植说明

- 工程按 26.2 线重建：loom 1.17.19、Loader 0.19.5、Fabric API 0.161.0+26.2、Gradle 9.5.1、Java 25 工具链。
- `fabric.mod.json` 依赖下限改为 `minecraft >= 26.2`、`carpet >= 26.2`、`fabricloader >= 0.19.3`。
- 上游 Carpet 依赖改为经 Modrinth Maven 固定版本（`maven.modrinth:carpet:bGrLxJ8v`，即 `26.2+v260616`），克隆仓库即可构建。

### 已验证

- `./gradlew build` 成功，产物 `build/libs/carpet-pop-0.2.1+mc26.2.jar`。
- 开发服务器（MC 26.2）实测规则注册、规则开关触发的数据包重载（配方数 1585 ↔ 1586）、`/scale` 指令。
- 开发客户端（MC 26.2）实测加载成功，无 mixin 注入错误。
- 与 `yetanothercarpetaddition`、`gugle-carpet-addition` 同环境共存无冲突。
