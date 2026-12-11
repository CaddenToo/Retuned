package cd.arnett.retuned.modules;

import arnett.customItemsAPI.items.modules.callbacks.annotations.OnRegistration;
import cd.arnett.retuned.frequency.FrequencyManager;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import de.maxhenkel.voicechat.api.packets.Packet;
import de.maxhenkel.voicechat.api.packets.SoundPacket;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.UUID;

public interface FrequencySpeakable<T> extends FrequencyModule, SpeakableModule<T> {

    /**
     * Called when a player using a radio is speaking. By default, this just uses the frequency strategy
     * to send off the packets to the respective frequencies
     * @param packet packet beings sent
     * @param sender packet sender ID
     * @param value value returned by speaking check
     */
    default void HandleAudioPacket(SoundPacket packet, UUID sender, T value)
    {
        var strategy = frequencyStrategy();
        var frequency = getFrequencyByValue(value);

        if(frequency == null)
            return;

        //todo filter stuff here

        switch (strategy)
        {
            case Direct -> {
                FrequencyManager.sendDirectPacket(packet, sender, frequency);
            }
            case Released -> {
                FrequencyManager.sendReleaseAudio(FrequencyManager.releasePacket(packet), sender, frequency);
            }
            default -> {
                FrequencyManager.sendDirectPacket(packet, sender, frequency);
                FrequencyManager.sendReleaseAudio(FrequencyManager.releasePacket(packet), sender, frequency);
            }
        }
    }

    /**
     * @param value any T value
     * @return The frequency read off whatever the T value is
     */
    String getFrequencyByValue(T value);


}
