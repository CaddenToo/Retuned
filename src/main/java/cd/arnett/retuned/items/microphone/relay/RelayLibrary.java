package cd.arnett.retuned.items.microphone.relay;

import cd.arnett.nettachment.items.interaction.AttachableInteractionPlacementModule;
import cd.arnett.nettachment.network.Network;
import cd.arnett.nettachment.network.value.NetworkValue;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.items.ListenerInteractorLibrary;
import cd.arnett.retuned.items.broadcaster.BroadcasterLibrary;
import cd.arnett.retuned.items.microphone.MicrophoneLibrary;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.UUID;

public class RelayLibrary extends MicrophoneLibrary implements AttachableInteractionPlacementModule {

    static NamespacedKey relayModelOffKey = new NamespacedKey("radio", "microphone/dictograph/microphone_off");
    static NamespacedKey relayModelOnKey = new NamespacedKey("radio", "microphone/dictograph/microphone_on");

    @Override
    public NamespacedKey displayModelKey() {
        return relayModelOffKey;
    }

    @Override
    public String name() {
        return "relay";
    }

    @Override
    public String displayName() {
        return "Relay";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "relay");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return relayModelOffKey;
    }

    @Override
    public void onPlaced(Interaction interaction, ItemStack placed, Player placer) {
        if(checkAttachedFrequencyReceiver(interaction))
            super.onPlaced(interaction, placed, placer);
    }

    @Override
    public void onInteractionLoad(EntitiesLoadEvent e, Entity entity) {
        if(checkAttachedFrequencyReceiver((Interaction) entity))
            super.onInteractionLoad(e, entity);
    }

    @Override
    public HashMap<NamespacedKey, NetworkValue<?>> initNetworkValues(UUID uuid) {
        return new HashMap<>(0);
    }

    @Override
    public void onNetworkOscillates(Interaction interaction, Network network) {
        if(checkAttachedFrequencyReceiver(interaction)) {
            ListenerInteractorLibrary.placedListenerInfo.put(interaction.getUniqueId(), new PlacedListenerData(interaction.getLocation(), getFrequency(interaction)));
        }
        else
        {
            ListenerInteractorLibrary.placedListenerInfo.remove(interaction.getUniqueId());
        }
    }

    @Override
    public void onNetworkRemoval(Interaction interaction, Network network) {
        System.out.println("REMOVAL " + checkAttachedFrequencyReceiver(interaction));
        ListenerInteractorLibrary.placedListenerInfo.remove(interaction.getUniqueId());
    }

    boolean checkAttachedFrequencyReceiver(Interaction interaction)
    {
        boolean result = false;
        Network network = getNetwork(interaction);

        if(network != null)
        {
            var frequencies = network.getValues(BroadcasterLibrary.broadcasterFrequencyKey);

            if(frequencies != null)
            {
                var frequency = getFrequency(interaction);
                for (NetworkValue<?> networkFrequency : frequencies) {
                    if(networkFrequency.getValue().equals(frequency))
                        result = true;
                }
            }
        }

        //change model base on result
        ItemDisplay display = getDisplayEntity(interaction);

        if(display != null)
        {
            ItemStack stack = display.getItemStack();
            ItemMeta meta = stack.getItemMeta();
            meta.setItemModel(result ? relayModelOnKey : relayModelOffKey);
            stack.setItemMeta(meta);
            display.setItemStack(stack);
        }

        return result;
    }

}
