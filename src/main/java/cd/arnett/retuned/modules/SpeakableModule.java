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

public interface SpeakableModule<T> {

    HashSet<SpeakableModule<?>> registeredSpeakable = new HashSet<>();
    HashSet<NamespacedKey> registeredKeys = new HashSet<>();

    /**
     * Registers this library to the mic packet listener on registration
     */
    @OnRegistration
    default void registerMicSpeakingCheck()
    {
        var check = speakingCheck();
        if(check == null || registeredKeys.contains(check.key))
            return;

        registeredSpeakable.add(this);
        registeredKeys.add(check.key);
    }

    /**
     * Called when a player using a radio is speaking. By defualt this just uses the frequency strategy
     * to send off the packets to the respective frequencies
     * @param packet packet sent by the speaker
     * @param sender sender of packet
     * @param value value returned by speaking check
     */
    void HandleAudioPacket(SoundPacket packet, UUID sender, T value);

    /**
     * Called when a voice packet has been passed through this thing's T value
     * @param packet packet sent by the speaker
     * @param sender sender of packet
     * @param value value returned by speaking check
     */
    default void onPacketReceived(SoundPacket packet, UUID sender, T value)
    {}


    /**
     * @return Predicate to determine whether the player speaking is speaking into this item.
     * Return a non-null value to signify this type of item, a null to signify they are not speaking into this type of item
     * I.E. with a field radio this would check that the player is using a field radio.
     * if they are it would return the radio item, if not it would reutrn null
     *
     * this runs on EVERY microphone packet so LEAVE THIS AS SOON AS POSSIBLE IF NOT
     */
    default SpeakableCheck<T> speakingCheck()
    {
        return null;
    }

    default Packet filteringPacket(Packet packet, UUID sender)
    {
        return packet;
    }


    static void onMicrophonePacket(MicrophonePacketEvent e)
    {
        //check that player is speaking
        if(e.getSenderConnection() == null || !(e.getSenderConnection().getPlayer().getPlayer() instanceof Player player))
        {
            return;
        }

        //check for item uses
        registeredSpeakable.forEach(speakable -> {
            handleMicrophonePacketCallbacks(e, player, speakable);
        });
    }

    static <T> void handleMicrophonePacketCallbacks(MicrophonePacketEvent e, Player player, SpeakableModule<T> speakable)
    {
        T result = speakable.speakingCheck().checkFunction.apply(e, player);
        if(result != null)
        {
            speakable.HandleAudioPacket((SoundPacket) e.getPacket(), player.getUniqueId(), result);
        }
    }

}
