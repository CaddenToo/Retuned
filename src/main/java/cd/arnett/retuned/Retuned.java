package cd.arnett.retuned;

import arnett.customItemsAPI.ItemManager;
import cd.arnett.caddamands.cattamands.cattamand.LiteralCattamand;
import cd.arnett.retuned.config.RTConfig;
import cd.arnett.retuned.frequency.FrequencyDebugCommand;
import cd.arnett.retuned.items.broadcaster.BroadcasterLibrary;
import cd.arnett.retuned.items.cassettes.CassetteLibrary;
import cd.arnett.retuned.items.cassettes.CassettePlayerLibrary;
import cd.arnett.retuned.items.microphone.MicrophoneLibrary;
import cd.arnett.retuned.items.microphone.relay.RelayLibrary;
import cd.arnett.retuned.items.radio.RadioLibrary;
import cd.arnett.retuned.items.reciever.ReceiverLibrary;
import cd.arnett.retuned.modules.FrequencySpeakable;
import cd.arnett.retuned.items.box.FrequencyBoxLibrary;
import cd.arnett.retuned.items.fieldradio.FieldRadioLibrary;
import cd.arnett.retuned.items.radio.speaker.SpeakerLibrary;
import cd.arnett.retuned.modules.SpeakableModule;
import de.maxhenkel.voicechat.api.BukkitVoicechatService;
import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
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

        //set up config
        RTConfig.reload();

        ItemManager.registerItem(this, new FieldRadioLibrary());
        ItemManager.registerItem(this, new FrequencyBoxLibrary());
        ItemManager.registerItem(this, new MicrophoneLibrary());
        ItemManager.registerItem(this, new RelayLibrary());
        ItemManager.registerItem(this, new SpeakerLibrary());
        ItemManager.registerItem(this, new RadioLibrary());
        ItemManager.registerItem(this, new ReceiverLibrary());
        ItemManager.registerItem(this, new BroadcasterLibrary());
        ItemManager.registerItem(this, new CassetteLibrary());
        ItemManager.registerItem(this, new CassettePlayerLibrary());

        // check voicechat
        getServer().getServicesManager().load(BukkitVoicechatService.class).registerPlugin(this);
        new LiteralCattamand("retuneddebug", List.of(new FrequencyDebugCommand())).registerAsRoot(this);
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
        registration.registerEvent(MicrophonePacketEvent.class, SpeakableModule::onMicrophonePacket);
    }

}
