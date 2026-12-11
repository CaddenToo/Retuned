package cd.arnett.retuned.items.microphone;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.items.FrequencyStrategy;
import cd.arnett.retuned.items.ListenerInteractorLibrary;
import cd.arnett.retuned.items.microphone.relay.PlacedListenerData;
import cd.arnett.retuned.modules.FrequencySpeakable;
import cd.arnett.retuned.modules.SpeakableCheck;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.UUID;

public class MicrophoneLibrary extends ListenerInteractorLibrary implements FrequencySpeakable<UUID>, AttachmentPlacementModule {



    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "microphone_display");
    }

    @Override
    public NamespacedKey wallDisplayModelKey() {
        return new NamespacedKey("radio", "microphone_wall_display");
    }

    @Override
    public float hitboxHeight() {
        return 1;
    }

    @Override
    public List<ItemStack> basicDroppedItems(Interaction interaction) {
        return List.of();
    }

    @Override
    public float hitboxWidth() {
        return 1;
    }

    @Override
    public String name() {
        return "microphone";
    }

    @Override
    public String displayName() {
        return "Microphone";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "microphone");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "microphone");
    }

    @Override
    public Material baseMaterial() {
        return Material.IRON_INGOT;
    }

    @Override
    public Directionality directionality() {
        return Directionality.WallUD;
    }

    @Override
    public Sound breakSound() {
        return Sound.BLOCK_AMETHYST_BLOCK_BREAK;
    }

    @Override
    public Sound placementSound() {
        return Sound.BLOCK_AMETHYST_BLOCK_PLACE;
    }

    @Override
    public Material placementMaterial() {
        return Material.ANVIL;
    }

    @Override
    public FrequencyStrategy frequencyStrategy() {
        return FrequencyStrategy.Released;
    }

    @Override
    public boolean dropFrequencyTaggedItemInstance() {
        return true;
    }

    @Override
    public String getFrequencyByValue(UUID value) {
        return ListenerInteractorLibrary.placedListenerInfo.get(value).frequency;
    }

    @Override
    public void onInteractionLoad(EntitiesLoadEvent e, Entity entity) {
        ListenerInteractorLibrary.placedListenerInfo.put(entity.getUniqueId(), new PlacedListenerData(entity.getLocation(), getFrequency((Interaction) entity)));
    }

    @Override
    public void onInteractionUnload(EntitiesUnloadEvent e, Entity entity) {
        ListenerInteractorLibrary.placedListenerInfo.remove(entity.getUniqueId());
    }

    @Override
    public void onPlaced(Interaction interaction, ItemStack placed, Player placer) {
        ListenerInteractorLibrary.placedListenerInfo.put(interaction.getUniqueId(), new PlacedListenerData(interaction.getLocation(), getFrequency(interaction)));
    }

    @Override
    public void onBroken(Interaction interaction) {
        ListenerInteractorLibrary.placedListenerInfo.remove(interaction.getUniqueId());
    }

}