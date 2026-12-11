package cd.arnett.retuned.frequency;

import cd.arnett.retuned.items.FrequencyStrategy;
import de.maxhenkel.voicechat.api.audiochannel.AudioChannel;
import de.maxhenkel.voicechat.api.packets.*;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class FrequencyManager {

    //region Variables

    /*=================================================================================================
                        -  Variables  -
    =================================================================================================*/

    static HashMap<String, LinkedList<UUID>> directFrequencyListeners = new HashMap<>();
    static HashMap<String, LinkedList<UUID>> releaseFrequencyListeners = new HashMap<>();

    static HashMap<UUID, FrequencyListenerCache> frequencyListeners = new HashMap<>();

    //endregion

    //region connecting

    /*=================================================================================================
                        -  connecting  -
    =================================================================================================*/


    /**
     * Adds a listener cache to tracked listeners. Does not attach it to a frequency strategy
     * @param listenerID ID of listener
     * @param cache Channel cache of this listener
     */
    public static void addListenerCache(UUID listenerID, FrequencyListenerCache cache)
    {
        frequencyListeners.put(listenerID, cache);
    }

    /**
     * Connects a registered Frequency listener to a given strategy
     * @param listenerID ID of listener to connect
     * @param strategy Strategy to use
     * @param frequency Frequency to connect to
     * @return whether the listener cache was registered (i.e. whether it could complete the connection)
     */
    public static boolean connectListenerToFrequency(UUID listenerID, String frequency, FrequencyStrategy strategy)
    {
        FrequencyListenerCache cache = frequencyListeners.get(listenerID);

        if(cache == null)
            return false;

        switch (strategy)
        {
            case Released -> {
                releaseFrequencyListeners.computeIfAbsent(frequency, (k) -> new LinkedList<>()).add(listenerID);
                cache.connections++;
            }
            case Direct -> {
                directFrequencyListeners.computeIfAbsent(frequency, (k) -> new LinkedList<>()).add(listenerID);
                cache.connections++;
            }
            case Both -> {
                releaseFrequencyListeners.computeIfAbsent(frequency, (k) -> new LinkedList<>()).add(listenerID);
                cache.connections++;
                directFrequencyListeners.computeIfAbsent(frequency, (k) -> new LinkedList<>()).add(listenerID);
                cache.connections++;
            }
        }

        return true;
    }

    public static boolean hasRegisteredListenerCache(UUID listenerID)
    {
        return frequencyListeners.containsKey(listenerID);
    }

    //region Helper

    //----------= Helper =-----------------------------------------------------------------------------


    /**
     * Adds a listener cache to tracked listeners and Connects a registered Frequency listener to a given strategy
     * @param listenerID ID of listener
     * @param cache Channel cache of this listener
     * @param frequency Frequency to connect to
     * @param strategy Strategy to use
     */
    public static void addAndConnectListenerCacheToFrequency(UUID listenerID, FrequencyListenerCache cache, String frequency, FrequencyStrategy strategy)
    {
        addListenerCache(listenerID, cache);
        connectListenerToFrequency(listenerID, frequency, strategy);
    }


    //endregion



    //endregion


    //region Getting

    /*=================================================================================================
                        -  Getting  -
    =================================================================================================*/


    /**
     * Gets an audio listener Cache
     * @param id key of
     * @return FrequencyListenerCache found
     */
    public static @Nullable FrequencyListenerCache getFrequencyListenerCache(UUID id)
    {
        return frequencyListeners.get(id);
    }


    //endregion


    //region Removing

    /*=================================================================================================
                        -  Removing  -
    =================================================================================================*/

    /**
     * Removes a frequency listener by its UUID key, the key will stay in direct/release listener maps
     * but will be removed once an attempt to send to it is made, and it realizes it is null.
     * This removes it from ALL frequencies.
     */
    public static void removeListener(UUID id)
    {
        var cache = frequencyListeners.get(id);
        cache.connections = 0;

        frequencyListeners.remove(id);
    }

    /**
     * Removes a frequency listener by its UUID key, and the frequency to be removed from.
     * This only removes it from one frequency so it's other connections are maintained.
     * Once it is no longer
     */
    public static void removeListenerFromFrequency(UUID listenerID, String frequency, FrequencyStrategy strategy)
    {
        FrequencyListenerCache cache = frequencyListeners.get(listenerID);

        //if there is no listener cache connected then I think it's fine to just remove it (i'm not confident about this)
        if(cache == null)
        {
            frequencyListeners.remove(listenerID);
            return;
        }

        var released = releaseFrequencyListeners.get(frequency);
        var direct = directFrequencyListeners.get(frequency);

        switch (strategy)
        {
            case Released -> {
                if(released != null && released.remove(listenerID))
                {
                    cache.connections--;
                    if(released.isEmpty())
                    {
                        releaseFrequencyListeners.remove(frequency);
                    }
                }
            }
            case Direct -> {
                if(direct != null && direct.remove(listenerID))
                {
                    cache.connections--;
                    if(direct.isEmpty())
                    {
                        directFrequencyListeners.remove(frequency);
                    }
                }
            }
            case Both -> {
                if(released != null && released.remove(listenerID))
                {
                    cache.connections--;
                    if(released.isEmpty())
                    {
                        releaseFrequencyListeners.remove(frequency);
                    }
                }

                if(direct != null && direct.remove(listenerID))
                {
                    cache.connections--;
                    if(direct.isEmpty())
                    {
                        directFrequencyListeners.remove(frequency);
                    }
                }
            }
        }

        if(cache.connections <= 0)
            frequencyListeners.remove(listenerID);
    }


    //endregion


    //region Sending

    /*=================================================================================================
                        -  Sending  -
    =================================================================================================*/

    /**
     * Sends a packet to direct audio listeners.
     */
    public static void sendDirectPacket(SoundPacket packet, UUID senderID, String frequency)
    {
        if(packet instanceof MicrophonePacket micPacket)
        {
            iterateThroughList(directFrequencyListeners.get(frequency), senderID, (channel) -> {
                channel.send(micPacket);
            });
        }
        else
        {
            byte[] opus = packet.getOpusEncodedData();
            iterateThroughList(directFrequencyListeners.get(frequency), senderID, (channel) -> {
                channel.send(opus);
            });
        }
    }


    /**
     * Sends a packet to release audio listeners.
     */
    public static void sendReleaseAudio(byte[] audio, UUID senderID, String frequency)
    {
        iterateThroughList(releaseFrequencyListeners.get(frequency), senderID, (channel) -> {
            channel.send(audio);
        });

    }

    static void iterateThroughList(List<UUID> listenerIDs, UUID senderID, Consumer<AudioChannel> sendFunction)
    {
        if(listenerIDs == null || listenerIDs.isEmpty())
            return;

        HashSet<UUID> computed = new HashSet<>(listenerIDs.size());
        computed.add(senderID);

        //send this packet to each listener
        listenerIDs.removeIf(id -> {

            if(computed.contains(id))
                return false;

            //get (or create) this speakers channel for that listener
            FrequencyListenerCache cache = getFrequencyListenerCache(id);

            //remove if this listener is no longer listening
            if(cache == null)
                return true;

            AudioChannel channel = cache.getOrCreateChannel(senderID);

            //sent the packet data
            sendFunction.accept(channel);

            //save this as computed so that one channel doesn't double backed by the same sender
            computed.add(id);

            //still listening so keep in list
            return false;
        });
    }


    /**
     * Sends a packet to release audio listeners.
     */
    public static byte[] releasePacket(SoundPacket micPacket)
    {
        return micPacket.getOpusEncodedData();
    }


    //endregion

}
