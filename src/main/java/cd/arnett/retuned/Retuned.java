package cd.arnett.retuned;

import cd.arnett.retuned.frequency.FrequencyConnector;
import cd.arnett.retuned.listener.GenericVoiceChatListener;
import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class Retuned extends JavaPlugin implements VoicechatPlugin {

    public static VoicechatServerApi api;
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


    @Override
    public String getPluginId() {
        return "Retuned";
    }

    @Override
    public void initialize(VoicechatApi api)
    {
        if (api instanceof VoicechatServerApi serverApi) {
            Retuned.api = serverApi;
        }
    }

    @Override
    public void registerEvents(EventRegistration registration)
    {
        registration.registerEvent(MicrophonePacketEvent.class, FrequencyConnector::onMicrophone);
    }

}
