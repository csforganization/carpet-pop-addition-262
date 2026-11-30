package carpetpop;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class CarpetPopTranslations {
    private static final Map<String, String> EN_US = new HashMap<>();
    private static final Map<String, String> ZH_CN = new HashMap<>();

    private CarpetPopTranslations() {
    }

    public static Map<String, String> forLanguage(String language) {
        if (language != null && language.toLowerCase(Locale.ROOT).startsWith("zh")) {
            return ZH_CN;
        }
        return EN_US;
    }

    static {
        EN_US.put(
                "carpet.rule.craftableEndPortalFrame.desc",
                "Allows crafting an end portal frame in a crafting table (end crystal on top, diamonds on the middle sides, end stone in the middle and on the bottom row). The recipe is only loaded while this rule is on.");
        EN_US.put(
                "carpet.rule.mineableEndPortalFrame.desc",
                "Makes the end portal frame mineable: hardness 50 (the same as obsidian), mined faster with a pickaxe, and it drops itself when broken.");
        EN_US.put(
                "carpet.rule.breakableEndPortal.desc",
                "Lets survival players break the end portal block: hardness 0.3 (the same as glass), and the mining speed is not affected by the Efficiency enchantment.");
        EN_US.put(
                "carpet.rule.scaleCommand.desc",
                "Enables /scale <0.1|0.5|1.0> for every player, which sets their own minecraft:scale attribute base value to one of the three presets.");

        ZH_CN.put("carpet.rule.craftableEndPortalFrame.name", "可合成的末地传送门框架");
        ZH_CN.put(
                "carpet.rule.craftableEndPortalFrame.desc",
                "允许在工作台合成末地传送门框架（第一行中间放末影水晶，第二行两侧放钻石、中间放末地石，第三行放满末地石）。规则关闭时这条配方不会被加载。");
        ZH_CN.put("carpet.rule.mineableEndPortalFrame.name", "可挖掘的末地传送门框架");
        ZH_CN.put(
                "carpet.rule.mineableEndPortalFrame.desc",
                "末地传送门框架可以被挖掘：硬度 50（与黑曜石相同），用镐子挖掘更快，破坏后掉落框架本体。");
        ZH_CN.put("carpet.rule.breakableEndPortal.name", "可拆除的末地传送门方块");
        ZH_CN.put(
                "carpet.rule.breakableEndPortal.desc",
                "生存模式玩家可以拆除末地传送门方块：硬度 0.3（与玻璃相同），并且挖掘速度不受效率附魔影响。");
        ZH_CN.put("carpet.rule.scaleCommand.name", "玩家缩放指令");
        ZH_CN.put(
                "carpet.rule.scaleCommand.desc",
                "向所有玩家开放 /scale <0.1|0.5|1.0>，把自己的 minecraft:scale 属性基础值设置为这三个档位之一。");
    }
}
