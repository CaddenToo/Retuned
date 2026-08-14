package cd.arnett.retuned.frequency;


import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import de.maxhenkel.voicechat.api.packets.MicrophonePacket;

public interface FrequencyListener  {

    default void receivePacket(MicrophonePacketEvent e)
    {

    }

}
