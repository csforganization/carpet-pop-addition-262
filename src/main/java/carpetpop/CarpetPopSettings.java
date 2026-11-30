package carpetpop;

import carpet.api.settings.Rule;

public final class CarpetPopSettings {
    public static final String POP = "pop";

    @Rule(categories = {POP, "survival", "feature"})
    public static boolean craftableEndPortalFrame = false;

    @Rule(categories = {POP, "survival", "feature"})
    public static boolean mineableEndPortalFrame = false;

    @Rule(categories = {POP, "survival", "feature"})
    public static boolean breakableEndPortal = false;

    @Rule(categories = {POP, "command", "feature"})
    public static boolean scaleCommand = false;

    private CarpetPopSettings() {
    }
}
