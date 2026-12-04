package cd.arnett.retuned.items.fieldradio;

import arnett.customItemsAPI.items.ItemLibrary;
import cd.arnett.retuned.Retuned;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class FieldRadioLibrary extends ItemLibrary {

    @Override
    public String name() {
        return "field_radio";
    }

    @Override
    public String displayName() {
        return "Field Radio";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "field_radio");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "field_radio");
    }

    @Override
    public Material baseMaterial() {
        return Material.IRON_INGOT;
    }

    @Override
    public ItemMeta modifyNewItemMeta(ItemStack item) {
        ItemMeta meta = super.modifyNewItemMeta(item);
        meta.setMaxStackSize(1);
        return meta;
    }



}
