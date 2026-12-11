package cd.arnett.retuned.items.radio.speaker;

import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import cd.arnett.nettachment.items.PDCListHelper;
import cd.arnett.nettachment.items.interaction.AttachableInteractionPlacementModule;
import cd.arnett.nettachment.network.Network;
import cd.arnett.nettachment.network.value.NetworkValue;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.frequency.FrequencyListenerCache;
import cd.arnett.retuned.items.radio.RadioLibrary;
import cd.arnett.retuned.items.reciever.ReceiverLibrary;
import cd.arnett.retuned.modules.FrequencyModule;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.UUID;

public class SpeakerLibrary extends RadioLibrary implements AttachableInteractionPlacementModule {

    @Override
    public String name() {
        return "speaker";
    }

    @Override
    public String displayName() {
        return "Speaker";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "speaker");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "speaker");
    }

    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "speaker_display");
    }

    @Override
    public NamespacedKey wallDisplayModelKey() {
        return new NamespacedKey("radio", "speaker_wall_display");
    }

    @Override
    public void onPlaced(Interaction interaction, ItemStack placed, Player placer) {
        if(hasAttachedFrequencyReceiver(interaction))
            super.onPlaced(interaction, placed, placer);
    }

    @Override
    public void onInteractionLoad(EntitiesLoadEvent e, Entity entity) {
        if(hasAttachedFrequencyReceiver((Interaction) entity))
            super.onInteractionLoad(e, entity);
    }

    @Override
    public HashMap<NamespacedKey, NetworkValue<?>> initNetworkValues(UUID uuid) {
        return new HashMap<>(0);
    }

    @Override
    public void onNetworkOscillates(Interaction interaction, Network network) {
        System.out.println("OSCIALLTION " + hasAttachedFrequencyReceiver(interaction));
        if(hasAttachedFrequencyReceiver(interaction)) {
            UUID interactionId = interaction.getUniqueId();
            addFrequencyConnection(
                    interactionId,
                    getFrequency(interaction),
                    () ->
                            new FrequencyListenerCache((id) ->
                                    Retuned.api.createEntityAudioChannel(id, Retuned.api.fromEntity(interaction))
                            )
            );
        }
        else
        {
            removeFrequencyConnection(interaction.getUniqueId(), getFrequency(interaction));
        }
    }

    @Override
    public void onNetworkRemoval(Interaction interaction, Network network) {
        System.out.println("REMOVAL " + hasAttachedFrequencyReceiver(interaction));
        removeFrequencyConnection(interaction.getUniqueId(), getFrequency(interaction));
    }

    boolean hasAttachedFrequencyReceiver(Interaction interaction)
    {
        Network network = getNetwork(interaction);

        if(network == null)
        {
            return false;
        }

        var frequencies = network.getValues(ReceiverLibrary.receiverFrequencyKey);

        if(frequencies == null)
            return false;


        var frequency = getFrequency(interaction);
        for (NetworkValue<?> networkFrequency : frequencies) {
            if(networkFrequency.getValue().equals(frequency))
            {
                return true;
            }
        }

        return false;
    }


}
