package carpetpop;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CarpetPopMod implements ModInitializer {
    public static final String MOD_ID = "carpet-pop";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final String VERSION = FabricLoader.getInstance()
            .getModContainer(MOD_ID)
            .map(container -> container.getMetadata().getVersion().getFriendlyString())
            .orElse("dev");

    @Override
    public void onInitialize() {
        CarpetPopExtension.init();
        LOGGER.info("Carpet Pop {} 已加载", VERSION);
    }
}
