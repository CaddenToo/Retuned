package cd.arnett.retuned.items;

import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.retuned.config.RTConfig;
import cd.arnett.retuned.items.microphone.relay.PlacedListenerData;
import cd.arnett.retuned.modules.SpeakableCheck;
import cd.arnett.retuned.modules.SpeakableModule;
import com.google.common.collect.TreeMultimap;
import de.maxhenkel.voicechat.api.packets.SoundPacket;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;

import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

public abstract class ListenerInteractorLibrary extends InteractorPlaceableItemLibrary implements SpeakableModule<UUID> {

    /**
     * need to track this info here because we can't query it in async on packet runtime
     */
    public static HashMap<UUID, PlacedListenerData> placedListenerInfo = new HashMap<>();
    static NamespacedKey listenerSpeakingCheckKey = new NamespacedKey("retuned", "relay_check");

    @Override
    public SpeakableCheck<UUID> speakingCheck() {
        return new SpeakableCheck<>(
                listenerSpeakingCheckKey,
                (e, player) -> {
                    Location playerLoc = player.getEyeLocation();

                    double pickupRangeSquared = RTConfig.relayPickupRange * RTConfig.relayPickupRange;
                    TreeMultimap<Double, UUID> foundDistance = TreeMultimap.create();
                    HashSet<String> sentFrequencies = new HashSet<>();
                    placedListenerInfo.forEach((uuid, info) -> {
                        Location location = info.location;
                        double distanceSquared = location.distanceSquared(playerLoc);
                        if(
                                location.getWorld() == playerLoc.getWorld() &&
                                        distanceSquared <= pickupRangeSquared
                        )
                        {
                            foundDistance.put(distanceSquared, uuid);
                        }
                    });

                    foundDistance.forEach((distance, uuid) -> {
                        String frequency = placedListenerInfo.get(uuid).frequency;

                        if(sentFrequencies.contains(frequency)) {
                            return;
                        }

                        HandleAudioPacket((SoundPacket) e.getPacket(), player.getUniqueId(), uuid);
                        sentFrequencies.add(frequency);
                    });

                    //we call the method ourselves here because we have multiple
                    return null;
                }
        );
    }
}
