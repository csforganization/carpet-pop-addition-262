# Carpet Pop Addition（Minecraft 26.2 移植版）

从 `carpet-pop-addition-v2.1-mc26.3` 移植到 **Minecraft 26.2 / Fabric** 的 Carpet 拓展：
可合成 / 可挖掘的末地传送门框架、可拆除的末地传送门方块，以及面向所有玩家的 `/scale` 缩放指令。

- mod id：`carpet-pop`
- 版本：`0.2.1+mc26.2`
- 许可证：MIT

## 下载

正式包见 [Releases](https://github.com/csforganization/carpet-pop-addition-262/releases)：
`carpet-pop-0.2.1+mc26.2.jar` 放入实例的 `mods/` 目录即可（**需要同时安装 Carpet**，重启游戏后生效）。

## 环境要求

| 依赖 | 版本 |
| --- | --- |
| Minecraft | 26.2 |
| Fabric Loader | ≥ 0.19.3 |
| Fabric API | 26.2 线（开发用 0.161.0+26.2） |
| [Carpet](https://modrinth.com/mod/carpet) | ≥ 26.2（开发用 26.2+v260616） |
| Java | 25 |

## 功能

四条 Carpet 规则，默认全部为 `false`（与原版一致），分类 `pop`：

| 规则 | 作用 |
| --- | --- |
| `craftableEndPortalFrame` | 允许在工作台合成末地传送门框架（上中放末影水晶，中间两侧放钻石，中间与底行放末地石）；规则开启时配方才会被数据包加载 |
| `mineableEndPortalFrame` | 末地传送门框架可被挖掘（硬度 50） |
| `breakableEndPortal` | 末地传送门方块可被破坏（硬度 0.3） |
| `scaleCommand` | 允许所有玩家使用 `/scale <0.1\|0.5\|1.0>` 修改自己的 `minecraft:scale` 属性基础值 |

另外提供 `/scale query`（查看当前基础值与实际生效值）以及 `/scale` 用法提示。
规则名与描述带中英文本地化（`carpet.rule.<rule>.name/.desc`，中文环境自动使用 `zh_cn`）。

## 构建

```sh
./gradlew build          # Linux / macOS
gradlew.bat build        # Windows
```

产物：

- `build/libs/carpet-pop-0.2.1+mc26.2.jar`（安装用）
- `build/libs/carpet-pop-0.2.1+mc26.2-sources.jar`

上游 Carpet 通过 Modrinth Maven 固定版本解析（`maven.modrinth:carpet:bGrLxJ8v`），
克隆仓库后无需手动下载依赖 jar；首次构建需要联网。需要 JDK 25（由 Gradle toolchain 声明，缺失时经 foojay 自动下载）。

本地冒烟测试：

```sh
./gradlew runServer    # 开发服务器，需先在 run/eula.txt 写入 eula=true
./gradlew runClient    # 开发客户端
```

## 持续集成

`docs/ci/build.yml` 是 GitHub Actions 构建工作流模板（JDK 25 + Gradle 9.5.1，构建并上传 jar）。
当前仓库的 GitHub 授权缺少 `workflow` scope，无法通过命令行推送 `.github/workflows/`，因此以模板形式放在 `docs/ci/`。

启用方式（二选一）：

```sh
# 1) 刷新授权后由本地推送
gh auth refresh -s workflow
mkdir -p .github/workflows && cp docs/ci/build.yml .github/workflows/build.yml
git add .github/workflows/build.yml && git commit -m "ci: 启用构建工作流" && git push
```

2) 在 GitHub 网页端新建文件 `.github/workflows/build.yml`，内容复制 `docs/ci/build.yml`。

## 移植说明（26.3 → 26.2）

源码由原 jar 反编译后重新实现为独立 Gradle 工程，不是简单改版本号：

- 工程按 26.2 线重建：loom `1.17.19`、Loader `0.19.5`、Fabric API `0.161.0+26.2`、Gradle `9.5.1`、Java 25 工具链。原 jar 用 26.3 的 loom `1.18.4` / Gradle `9.7.1`；26.x 无混淆、无 mappings 行，包名沿用官方名（`net.minecraft.resources.Identifier` 等）。
- `fabric.mod.json` 依赖下限从 `minecraft/carpet >= 26.3` 改为 `>= 26.2`，Loader 从 `>= 0.19.5` 放宽到 `>= 0.19.3`，其余元数据（描述、作者、图标、ModMenu 父级 `carpet`）保持不变。
- 26.2 的 Carpet API 与 26.3 兼容：`CarpetServer.manageExtension`、`SettingsManager.parseSettingsClass/registerRuleObserver`、`registerCommands(CommandDispatcher, CommandBuildContext)`、Resource Conditions API（`ResourceConditions.register`）均按 26.2 的签名编译。
- 两个 mixin（`BlockBehaviour.BlockStateBase#getDestroySpeed`、`Player#getDestroySpeed`）的目标签名已对 26.2 合并 jar 校验，`defaultRequire: 1`，启动无注入失败。

## 目录结构

```
src/main/java/carpetpop/
  CarpetPopMod.java            # ModInitializer 入口
  CarpetPopExtension.java      # CarpetExtension：注册设置、指令、生命周期回调
  CarpetPopSettings.java       # 4 条 @Rule 定义
  CarpetPopTranslations.java   # 规则名/描述的中英翻译
  CraftableRecipeSync.java     # 规则切换时触发数据包重载
  command/ScaleCommand.java    # /scale 指令
  recipe/RecipeRuleCondition.java  # fabric:load_conditions 条件
  mixin/                       # 挖掘硬度相关 mixin
src/main/resources/
  fabric.mod.json
  carpet-pop.mixins.json
  assets/carpet-pop/           # 图标与语言文件
  data/carpet-pop/             # 末地传送门框架配方
  data/minecraft/              # 掉落表、挖掘 tag 补充
```

## 验证记录

- `./gradlew build` 成功，jar 内条目完整（8 个 class、mixin 配置、图标与两份语言文件、配方 / 战利品表 / 挖掘 tag、`LICENSE`），未把 Carpet 本体打进 jar。
- 开发服务器 `runServer`（MC 26.2）实测：规则注册成功、`/carpet craftableEndPortalFrame` 正常显示与切换；开启时配方数 1585 → 1586，关闭时回到 1585，日志有对应数据包重载记录；其余规则同样可读；`/scale` 输出用法提示。
- 开发客户端 `runClient`（MC 26.2）实测：mod 在 58 个 mod 的环境中正常加载，资源包列表包含 `carpet-pop`，无 mixin 注入错误。
- 与 `yetanothercarpetaddition`、`gugle-carpet-addition` 同时加载（50 个 mod）时无冲突，规则互不干扰。

## 致谢

规则与玩法设计来自原项目 carpet-pop-addition（v2.1，MC 26.3 版）；本仓库为 26.2 线的移植实现。
