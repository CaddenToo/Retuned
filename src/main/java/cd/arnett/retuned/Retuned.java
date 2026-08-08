package cd.arnett.retuned;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.logging.Logger;

public final class Retuned extends JavaPlugin {

    public static Logger logger;
    public static JavaPlugin singleton;

    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        logger = getLogger();
        singleton = this;

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic


    }
}
