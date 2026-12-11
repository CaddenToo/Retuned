package cd.arnett.retuned.items.broadcaster;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.nettachment.items.interaction.AttachableInteractionPlacementModule;
import cd.arnett.nettachment.network.value.NetworkValue;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.frequency.FrequencyHelper;
import cd.arnett.retuned.items.FrequencyStrategy;
import cd.arnett.retuned.modules.FrequencyModule;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Interaction;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class BroadcasterLibrary extends InteractorPlaceableItemLibrary implements AttachmentPlacementModule, FrequencyModule, AttachableInteractionPlacementModule {

    public static NamespacedKey broadcasterFrequencyKey = new NamespacedKey("retuned", "broadcasting");

    @Override
    public String name() {
        return "broadcaster";
    }

    @Override
    public String displayName() {
        return "Broadcaster";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "broadcaster");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "speaker");
    }

    @Override
    public Material baseMaterial() {
        return Material.IRON_INGOT;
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
    public HashMap<NamespacedKey, NetworkValue<?>> initNetworkValues(UUID uuid) {
        HashMap<NamespacedKey, NetworkValue<?>> map = new HashMap<>();

        Entity entity = Bukkit.getEntity(uuid);
        String frequency = "N/A";
        if(entity instanceof Interaction interaction)
            frequency = getFrequency(interaction);

        map.put(broadcasterFrequencyKey, new NetworkValue<>(frequency, uuid));

        return map;
    }

    @Override
    public boolean dropFrequencyTaggedItemInstance() {
        return true;
    }

}
