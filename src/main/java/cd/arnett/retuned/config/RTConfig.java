package cd.arnett.retuned.config;

import cd.arnett.caddamands.cattamands.interpretation.annotations.Catterpret;
import cd.arnett.retuned.Retuned;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.data.BlockData;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.Vector;

import java.util.HashMap;

@Catterpret(value = "retunedconfig", aliases = {"rtconfig", "rtc"})
public class RTConfig {

    public static int listenerCacheSize;

    @Catterpret("reload")
    public static void reload() {
        Retuned.singleton.reloadConfig();
        FileConfiguration config = Retuned.singleton.getConfig();

        //performance
        {
            listenerCacheSize = config.getInt("listener-cache-size");
        }
    }

}
