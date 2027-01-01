package org.vivecraft.compat;

import org.vivecraft.ViveMain;
import org.vivecraft.util.reflection.ReflectionField;
import org.vivecraft.util.reflection.ReflectionMethod;

/**
 * to access non api bukkit classes
 */
public class SpigotReflector {

    private static final ReflectionField SpigotConfig_movedWrong = ReflectionField.getRaw(
        "org.spigotmc.SpigotConfig", "movedWronglyThreshold", false);

    private static final ReflectionField SpigotConfig_movedTooQuickly = ReflectionField.getRaw(
        "org.spigotmc.SpigotConfig", "movedTooQuicklyMultiplier", false);

    private static final ReflectionMethod Paper_GlobalConfiguration_get = ReflectionMethod.getRaw(
        "io.papermc.paper.configuration.GlobalConfiguration", "get", false);

    private static final ReflectionField Paper_GlobalConfiguration_anticheat = ReflectionField.getRaw(
        "io.papermc.paper.configuration.GlobalConfiguration", "anticheat", false);

    private static final ReflectionField Paper_Anticheat_movedWrong = ReflectionField.getRaw(
        "io.papermc.paper.configuration.GlobalConfiguration$Anticheat", "movedWronglyThreshold", false);

    private static final ReflectionField Paper_Anticheat_movedTooQuickly = ReflectionField.getRaw(
        "io.papermc.paper.configuration.GlobalConfiguration$Anticheat", "movedTooQuicklyMultiplier", false);

    public static void setMovedWrongly(double d) {
        if (SpigotConfig_movedWrong != null) {
            SpigotConfig_movedWrong.set(Math.max((double) SpigotConfig_movedWrong.get(), d));
        } else if (Paper_GlobalConfiguration_get != null && Paper_GlobalConfiguration_anticheat != null &&
            Paper_Anticheat_movedWrong != null)
        {
            Object anticheat = Paper_GlobalConfiguration_anticheat.get(Paper_GlobalConfiguration_get.invokes());
            Paper_Anticheat_movedWrong.set(anticheat, Math.max((double) Paper_Anticheat_movedWrong.get(anticheat), d));
        } else {
            ViveMain.LOGGER.warning("spigot config 'movedWronglyThreshold' not set, not available");
        }
    }

    public static void setMovedTooQuickly(double d) {
        if (SpigotConfig_movedTooQuickly != null) {
            SpigotConfig_movedTooQuickly.set(Math.max((double) SpigotConfig_movedTooQuickly.get(), d));
        } else if (Paper_GlobalConfiguration_get != null && Paper_GlobalConfiguration_anticheat != null &&
            Paper_Anticheat_movedTooQuickly != null)
        {
            Object anticheat = Paper_GlobalConfiguration_anticheat.get(Paper_GlobalConfiguration_get.invokes());
            Paper_Anticheat_movedTooQuickly.set(anticheat,
                Math.max((double) Paper_Anticheat_movedTooQuickly.get(anticheat), d));
        } else {
            ViveMain.LOGGER.warning("spigot config 'movedTooQuicklyMultiplier' not set, not available");
        }
    }
}
