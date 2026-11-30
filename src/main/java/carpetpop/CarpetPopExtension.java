package carpetpop;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import carpet.api.settings.SettingsManager;
import carpetpop.command.ScaleCommand;
import carpetpop.recipe.RecipeRuleCondition;
import com.mojang.brigadier.CommandDispatcher;
import java.util.Map;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;

public final class CarpetPopExtension implements CarpetExtension {
    private static final CarpetPopExtension INSTANCE = new CarpetPopExtension();
    private static SettingsManager parsedManager;
    private static SettingsManager observedManager;

    private CarpetPopExtension() {
    }

    public static void init() {
        RecipeRuleCondition.register();
        CarpetServer.manageExtension(INSTANCE);
    }

    @Override
    public String version() {
        return CarpetPopMod.VERSION;
    }

    @Override
    public void onGameStarted() {
        SettingsManager carpetSettings = CarpetServer.settingsManager;
        if (carpetSettings == null) {
            CarpetPopMod.LOGGER.warn("carpet 的设置管理器尚未就绪，carpet-pop 规则未注册");
            return;
        }
        if (parsedManager != carpetSettings) {
            parsedManager = carpetSettings;
            carpetSettings.parseSettingsClass(CarpetPopSettings.class);
        }
        if (observedManager != carpetSettings) {
            observedManager = carpetSettings;
            carpetSettings.registerRuleObserver((source, rule, value) -> CraftableRecipeSync.onRuleChanged(rule.name()));
        }
    }

    @Override
    public void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext) {
        ScaleCommand.register(dispatcher);
    }

    @Override
    public void onServerLoaded(MinecraftServer server) {
        CarpetPopMod.LOGGER.info(
                "Carpet Pop {} 已加载：craftableEndPortalFrame={} mineableEndPortalFrame={} breakableEndPortal={} scaleCommand={}",
                CarpetPopMod.VERSION,
                CarpetPopSettings.craftableEndPortalFrame,
                CarpetPopSettings.mineableEndPortalFrame,
                CarpetPopSettings.breakableEndPortal,
                CarpetPopSettings.scaleCommand);
    }

    @Override
    public void onServerLoadedWorlds(MinecraftServer server) {
        CraftableRecipeSync.onServerLoadedWorlds(server);
    }

    @Override
    public void onServerClosed(MinecraftServer server) {
        CraftableRecipeSync.onServerClosed();
    }

    @Override
    public Map<String, String> canHasTranslations(String language) {
        return CarpetPopTranslations.forLanguage(language);
    }
}
