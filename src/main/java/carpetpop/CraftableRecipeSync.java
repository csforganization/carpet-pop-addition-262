package carpetpop;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.crafting.Recipe;

public final class CraftableRecipeSync {
    public static final ResourceKey<Recipe<?>> RECIPE_ID =
            ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CarpetPopMod.MOD_ID, "end_portal_frame"));

    private static MinecraftServer server;
    private static boolean reloadInFlight;
    private static boolean reconcileQueued;

    private CraftableRecipeSync() {
    }

    public static void onRuleChanged(String ruleName) {
        if ("craftableEndPortalFrame".equals(ruleName)) {
            scheduleReconcile();
        }
    }

    public static void onServerLoadedWorlds(MinecraftServer minecraftServer) {
        server = minecraftServer;
        if (mismatch()) {
            reload();
        }
    }

    public static void onServerClosed() {
        server = null;
        reloadInFlight = false;
        reconcileQueued = false;
    }

    private static void scheduleReconcile() {
        if (server == null) {
            return;
        }
        if (reloadInFlight) {
            reconcileQueued = true;
        } else if (mismatch()) {
            reload();
        }
    }

    private static boolean mismatch() {
        MinecraftServer current = server;
        if (current == null) {
            return false;
        }
        boolean present = current.getRecipeManager().byKey(RECIPE_ID).isPresent();
        return present != CarpetPopSettings.craftableEndPortalFrame;
    }

    private static void reload() {
        MinecraftServer current = server;
        if (current == null) {
            return;
        }
        reloadInFlight = true;
        CarpetPopMod.LOGGER.info(
                "可合成末地传送门框架已{}，正在重新加载数据包以使配方{}…",
                CarpetPopSettings.craftableEndPortalFrame ? "开启" : "关闭",
                CarpetPopSettings.craftableEndPortalFrame ? "生效" : "失效");

        CompletableFuture<Void> future;
        try {
            Collection<String> selectedPacks = current.getPackRepository().getSelectedIds();
            future = current.reloadResources(selectedPacks);
        } catch (Throwable t) {
            reloadInFlight = false;
            CarpetPopMod.LOGGER.error("触发数据包重载失败", t);
            return;
        }

        future.whenComplete((ignored, throwable) -> {
            reloadInFlight = false;
            if (throwable != null) {
                CarpetPopMod.LOGGER.error("数据包重载失败", throwable);
            }
            if (reconcileQueued) {
                reconcileQueued = false;
                scheduleReconcile();
            }
        });
    }

    public static boolean isRecipeLoaded() {
        return server != null && server.getRecipeManager().byKey(RECIPE_ID).isPresent();
    }

    public static boolean isReloading() {
        return reloadInFlight;
    }
}
