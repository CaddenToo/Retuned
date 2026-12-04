package cd.arnett.retuned.frequency;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.UUID;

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
     * Connects a listener cache to the release listeners, (sender untagged audio packet sent to all listeners)
     * @param frequency Frequency this listener is connected to
     * @param cache Channel cache of this listener
     * @return UUID key to the audio channel chance stored in frequency listeners
     */
    public static UUID connectReleaseListener(String frequency, FrequencyListenerCache cache)
    {
        //add to frequency listeners
        var id = UUID.randomUUID();
        frequencyListeners.put(id, cache);

        //add to release list
        releaseFrequencyListeners.computeIfAbsent(frequency, (f)  -> new LinkedList<>()).add(id);

        return id;
    }


    /**
     * Connects a listener cache to the direct listeners, (sender tagged audio packet sent to all listeners)
     * @param frequency Frequency this listener is connected to
     * @param cache Channel cache of this listener
     * @return UUID key to the audio channel chance stored in frequency listeners
     */
    public static UUID connectDirectListener(String frequency, FrequencyListenerCache cache)
    {
        //add to frequency listeners
        var id = UUID.randomUUID();
        frequencyListeners.put(id, cache);

        //add to direct list
        directFrequencyListeners.computeIfAbsent(frequency, (f)  -> new LinkedList<>()).add(id);

        return id;
    }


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
    public FrequencyListenerCache getFrequencyListenerCache(UUID id)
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
     * but will be removed once an attempt to send to it is made, and it realizes it is null
     */
    public static void removeListener(UUID id)
    {
        frequencyListeners.remove(id);
    }


    //endregion


    //region Sending

    /*=================================================================================================
                        -  Sending  -
    =================================================================================================*/

    /**
     * Sends a packet to direct audio listeners.
     */
    public void sendDirectPacket()
    {

    }


    /**
     * Sends a packet to release audio listeners.
     */
    public void sendReleasePacket()
    {

    }


    //endregion

}
