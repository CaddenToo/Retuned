package cd.arnett.retuned.items.cassettes;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.retuned.Retuned;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Interaction;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class CassetteLibrary extends InteractorPlaceableItemLibrary  {

    @Override
    public String name() {
        return "cassette";
    }

    @Override
    public String displayName() {
        return "Cassette";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "cassette");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "cassette");
    }

    @Override
    public Material baseMaterial() {
        return Material.HEART_OF_THE_SEA;
    }

    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "cassette");
    }

    @Override
    public float hitboxHeight() {
        return .4f;
    }

    @Override
    public List<ItemStack> basicDroppedItems(Interaction interaction) {
        return List.of();
    }

    @Override
    public float hitboxWidth() {
        return .6f;
    }

    @Override
    public Directionality directionality() {
        return Directionality.NESW;
    }

    @Override
    public Sound breakSound() {
        return Sound.BLOCK_CANDLE_BREAK;
    }

    @Override
    public Sound placementSound() {
        return Sound.BLOCK_CANDLE_PLACE;
    }



}
