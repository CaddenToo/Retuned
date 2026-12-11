package cd.arnett.retuned.items.radio;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.nettachment.items.interaction.AttachableInteractionPlacementModule;
import cd.arnett.nettachment.network.value.NetworkValue;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.frequency.FrequencyListenerCache;
import cd.arnett.retuned.modules.FrequencyModule;
import cd.arnett.retuned.items.FrequencyStrategy;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class RadioLibrary extends InteractorPlaceableItemLibrary implements AttachmentPlacementModule, FrequencyModule {

    @Override
    public String name() {
        return "radio";
    }

    @Override
    public String displayName() {
        return "Radio";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "radio");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "radio/philco/radio_off");
    }

    @Override
    public Material baseMaterial() {
        return Material.COPPER_INGOT;
    }

    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "radio/philco/radio_off");
    }

    @Override
    public PistonMoveReaction pistonPushable() {
        return PistonMoveReaction.BREAK;
    }

    @Override
    public Directionality directionality() {
        return Directionality.NESW;
    }

    @Override
    public Material placementMaterial() {
        return Material.ANVIL;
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
    public FrequencyStrategy frequencyStrategy() {
        return FrequencyStrategy.Released;
    }

    @Override
    public boolean dropFrequencyTaggedItemInstance() {
        return true;
    }

    @Override
    public void onPlaced(Interaction interaction, ItemStack placed, Player placer) {
        System.out.println("CONNECTING TO ");
        UUID interactionId = interaction.getUniqueId();
        addFrequencyConnection(
                interactionId,
                getFrequency(placed),
                () ->
                        new FrequencyListenerCache((id) ->
                                Retuned.api.createEntityAudioChannel(id, Retuned.api.fromEntity(interaction))
                        )
        );
    }

    @Override
    public void onBroken(Interaction interaction) {
        removeFrequencyConnection(interaction.getUniqueId(), getFrequency(interaction));
    }

    @Override
    public void onInteractionLoad(EntitiesLoadEvent e, Entity entity) {
        UUID interactionId = entity.getUniqueId();
        addFrequencyConnection(
                interactionId,
                getFrequency((Interaction)entity),
                () ->
                        new FrequencyListenerCache((id) ->
                                Retuned.api.createEntityAudioChannel(id, Retuned.api.fromEntity(entity))
                        )
        );
    }

    @Override
    public void onInteractionUnload(EntitiesUnloadEvent e, Entity entity) {
        removeFrequencyConnection(entity.getUniqueId(), getFrequency((Interaction)entity));
    }
}
