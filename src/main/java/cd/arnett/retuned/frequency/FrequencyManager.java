package cd.arnett.retuned.frequency;

import cd.arnett.retuned.Retuned;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.SetMultimap;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.audiochannel.AudioChannel;
import de.maxhenkel.voicechat.api.audiochannel.ClientAudioChannel;
import de.maxhenkel.voicechat.api.audiochannel.EntityAudioChannel;
import de.maxhenkel.voicechat.api.audiochannel.LocationalAudioChannel;
import de.maxhenkel.voicechat.api.packets.MicrophonePacket;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class FrequencyManager {

    static SetMultimap<String, AudioChannel> frequencyListeners = HashMultimap.create();

    public static void sendMicrophoneAudioPacket(String frequency, MicrophonePacket packet)
    {
        frequencyListeners.get(frequency).forEach(audioChannel ->
                {
                    audioChannel.send(packet);
                }
        );
    }

    public static void sendGenericAudioPacket(String frequency, byte[] opusData)
    {
        frequencyListeners.get(frequency).forEach(audioChannel ->
            {
                audioChannel.send(opusData);
            }
        );
    }

    public static void sendEntityAudioPacket(String frequency, byte[] opusData)
    {

        frequencyListeners.get(frequency).forEach(audioChannel ->
                {
                    audioChannel.send(opusData);
                }
        );
    }
}
