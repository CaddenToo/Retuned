package cd.arnett.retuned.config;

import cd.arnett.caddamands.cattamands.interpretation.annotations.Catterpret;
import cd.arnett.retuned.Retuned;
import org.bukkit.configuration.file.FileConfiguration;

@Catterpret(value = "retunedconfig", aliases = {"rtconfig", "rtc"})
public class RTConfig {

    public static int listenerCacheSize;
    public static int relayPickupRange;

    @Catterpret("reload")
    public static void reload() {
        Retuned.singleton.reloadConfig();
        FileConfiguration config = Retuned.singleton.getConfig();

        //performance
        {
            listenerCacheSize = config.getInt("listener-cache-size");
            relayPickupRange = config.getInt("relay-pickup-range");
        }
    }

}
