package cd.arnett.retuned.items.fieldradio;

import arnett.customItemsAPI.ItemLibraries.ItemLibrary;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.frequency.FrequencyListener;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class FieldRadioLibrary extends ItemLibrary implements FrequencyListener {

    @Override
    public String getName() {
        return "Field Radio";
    }

    @Override
    public NamespacedKey getIdentifier() {
        return new NamespacedKey(Retuned.singleton, "field_radio");
    }

    @Override
    public NamespacedKey getItemModelKey() {
        return new NamespacedKey("radio", "field_radio");
    }

    @Override
    public Material getBaseMaterial() {
        return Material.IRON_INGOT;
    }

    @Override
    public ItemMeta getModifiedItemMeta(ItemStack item) {
        ItemMeta meta = super.getModifiedItemMeta(item);
        meta.setMaxStackSize(1);
        return meta;
    }


    public void receivePacket() {



    }


}
