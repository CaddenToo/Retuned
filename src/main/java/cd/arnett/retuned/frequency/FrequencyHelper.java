package cd.arnett.retuned.frequency;

import cd.arnett.retuned.Retuned;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class FrequencyHelper {

    //region Static Properties

    /*=================================================================================================
                       -  Static Properties  -
    =================================================================================================*/

    public static NamespacedKey frequencyTag = new NamespacedKey(Retuned.singleton, "frequency");

    //endregion

    //region Tags

    /*=================================================================================================
                       -  Tags  -
    =================================================================================================*/

    /**
     * Tags the provided item with the given frequency
     * @param item Item to tag
     * @param frequency frequency to set to
     */
    public static void tagWithFrequency(ItemStack item, String frequency)
    {
        item.getItemMeta().getPersistentDataContainer().set(frequencyTag, PersistentDataType.STRING, frequency);
    }

    /**
     * Tags the provided item meta with the given frequency
     * @param meta Item meta to tag
     * @param frequency frequency to set to
     */
    public static void tagWithFrequency(ItemMeta meta, String frequency)
    {
        meta.getPersistentDataContainer().set(frequencyTag, PersistentDataType.STRING, frequency);
    }

    /**
     * Tags the provided persistent data container with the given frequency
     * @param pdc persistent data container to tag
     * @param frequency frequency to set to
     */
    public static void tagWithFrequency(PersistentDataContainer pdc, String frequency)
    {
        pdc.set(frequencyTag, PersistentDataType.STRING, frequency);
    }


    /**
     * Reads the frequency of the item as a String
     * @param item Item to read from
     * @return the tagged frequency, empty string "" if untagged
     */
    public static String readFrequency(ItemStack item)
    {
        return item.getPersistentDataContainer().getOrDefault(frequencyTag, PersistentDataType.STRING, "");
    }


    /**
     * Reads the frequency of the item as a String
     * @param meta Item meta to read from
     * @return the tagged frequency, empty string "" if untagged
     */
    public static String readFrequency(ItemMeta meta)
    {
        return meta.getPersistentDataContainer().getOrDefault(frequencyTag, PersistentDataType.STRING, "");
    }


    /**
     * Reads the frequency of the item as a String
     * @param pdc persistent data container to read from
     * @return the tagged frequency, empty string "" if untagged
     */
    public static String readFrequency(PersistentDataContainer pdc)
    {
        return pdc.getOrDefault(frequencyTag, PersistentDataType.STRING, "");
    }




    //endregion


}
