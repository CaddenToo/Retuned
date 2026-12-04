package cd.arnett.retuned.frequency;

import cd.arnett.retuned.config.RTConfig;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import de.maxhenkel.voicechat.api.audiochannel.AudioChannel;

import java.time.Duration;
import java.util.UUID;
import java.util.function.Function;

public class FrequencyListenerCache {

    //region Properties

    /*=================================================================================================
                        -  Properties  -
    =================================================================================================*/


    /**
     * Cache which stores the audio channels keyed by the sender's ID
     */
    public Cache<UUID, AudioChannel> cache;
    Function<UUID, AudioChannel> channelCreationFunction;


    //endregion


    //region Constructor

    /*=================================================================================================
                        -  Constructor  -
    =================================================================================================*/

    /**
     * Creates an audio channel cache
     * @param channelCreationFunction Function to create an audio channel cache for a given Player
     */
    public FrequencyListenerCache(Function<UUID, AudioChannel> channelCreationFunction)
    {
        cache = CacheBuilder.newBuilder()
                .maximumSize(RTConfig.listenerCacheSize)
                .expireAfterAccess(Duration.ofSeconds(360l))
                .build();

        this.channelCreationFunction = channelCreationFunction;
    }


    //endregion

    //region Methods

    /*=================================================================================================
                        -  Methods  -
    =================================================================================================*/


    /**
     * Makes space in the cache for the speaker's audio channel
     * @param speaker UUID of player speaking
     */
    void connectChannel(UUID speaker)
    {
        cache.put(speaker,  channelCreationFunction.apply(speaker));
    }


    //endregion

}
