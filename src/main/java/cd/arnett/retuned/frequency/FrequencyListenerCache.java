package cd.arnett.retuned.frequency;

import cd.arnett.retuned.config.RTConfig;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import de.maxhenkel.voicechat.api.audiochannel.AudioChannel;

import java.time.Duration;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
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
    public int connections;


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
    AudioChannel connectChannel(UUID speaker)
    {
        var channel = createChannelCallable();
        cache.put(speaker,  channel);
        return channel;
    }

    /**
     * Gets or creates an audio channel for the speaker in the case one isn't present
     * @param speaker speaker id
     * @return Audio channel belonging to speaking player
     */
    AudioChannel getOrCreateChannel(UUID speaker) {
        try {
            return cache.get(speaker, this::createChannelCallable);
        }
        catch (Exception e)
        {
            var channel = cache.getIfPresent(speaker);
            if(channel == null)
            {
                return connectChannel(speaker);
            }
            else
                return channel;
        }
    }

    /**
     * @return A newly created Unique audio channel<br>
     * this is separated because it can be called in two places
     */
    AudioChannel createChannelCallable()
    {
        return channelCreationFunction.apply(UUID.randomUUID());
    }


    //endregion

}
