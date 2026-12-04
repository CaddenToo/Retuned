package cd.arnett.retuned.items.microphone;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.items.FrequencyInteractionModule;
import cd.arnett.retuned.items.FrequencyStrategy;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Interaction;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class MicrophoneLibrary extends InteractorPlaceableItemLibrary implements FrequencyInteractionModule, AttachmentPlacementModule {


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
}
