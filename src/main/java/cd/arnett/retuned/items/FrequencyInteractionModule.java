package cd.arnett.retuned.items;

import arnett.customItemsAPI.items.modules.ItemModule;
import arnett.customItemsAPI.items.modules.callbacks.annotations.OnInteractionDropItems;
import arnett.customItemsAPI.items.modules.callbacks.annotations.OnInteractionPlaced;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;

public interface FrequencyInteractionModule extends ItemModule {

    NamespacedKey frequencyTag = new NamespacedKey("retuned", "frequency");


    //region properties

    /*=================================================================================================
                        -  properties  -
    =================================================================================================*/

    /**
     * @return What type of Frequency Strategy will this item use.<br>
     * This is only important when listening as packets have to be sent using two strategies<br>
     * 1. Direct is to keep the packets signed, allowing for volume sliders to be effective but
     * dissallowing the packet to be played from multiple sources for one player
     * (i.e. two speakers in earshot, a player would only hear noise from one)<br>
     * 2. Released is to unsign the packets, keeping then being considered identical by SVC allowing for it to be
     * heard from multiple sources at once for one player, but not allowing the volume slider to be of any
     * effect.
     */
    FrequencyStrategy frequencyStrategy();


    //endregion



    //region Tagging

    /*=================================================================================================
                        -  Tagging  -
    =================================================================================================*/

    /**
     * Tags the provided item with the given frequency which can later be found with getItemFrequency
     */
    default void tagWithFrequency(ItemStack item, String frequency)
    {
        if(frequency == null)
            return;

        ItemMeta meta = item.getItemMeta();

        var existingLore = meta.lore();

        ArrayList<Component> newLore = existingLore == null ? new ArrayList<>() : new ArrayList<>(existingLore);

        newLore.add(MiniMessage.miniMessage().deserialize(
                "<shadow:blue><bold><color:#8c00ff>" + frequencyStrategy().getTag() + frequency
        ));

        meta.lore(newLore);

        //tag the items pdc with this frequency
        var pdc = meta.getPersistentDataContainer();
        pdc.set(frequencyTag, PersistentDataType.STRING, frequency);

        item.setItemMeta(meta);
    }

    /**
     * @param placement Interaction entity placement of this item
     * @param frequency The frequency to tag on this placement
     */
    default void tagWithFrequency(Interaction placement, String frequency)
    {
        if(frequency == null)
            return;

        placement.getPersistentDataContainer().set(frequencyTag, PersistentDataType.STRING, frequency);
    }

    /**
     * @param item Item to check
     * @return The frequency tagged on this item
     */
    default String getFrequency(ItemStack item)
    {
        return item.getPersistentDataContainer().get(frequencyTag, PersistentDataType.STRING);
    }

    /**
     * @param placement Interaction entity placement of this item
     * @return The frequency tagged on this placement
     */
    default String getFrequency(Interaction placement)
    {
        return placement.getPersistentDataContainer().get(frequencyTag, PersistentDataType.STRING);
    }

    /**
     * Gets the item for this library tagged with the provided frequency
     * @param fq frequency to tag
     * @return frequency tagged item
     */
    default ItemStack getFrequencyTaggedItem(String fq)
    {
        var item = getLibrary().getItem();
        tagWithFrequency(item, fq);
        return item;
    }

    //region Overloads

    //----------= Overloads =-----------------------------------------------------------------------------


    /**
     * Gets the item for this library tagged with the provided frequency
     * @param fq frequency to tag
     * @param count number of item to give
     * @return frequency tagged item
     */
    default ItemStack getFrequencyTaggedItem(String fq, int count)
    {
        var item = getLibrary().getItem(count);
        tagWithFrequency(item, fq);
        return item;
    }


    //endregion


    //endregion



    //region Events

    /*=================================================================================================
                        -  Events  -
    =================================================================================================*/

    @OnInteractionPlaced
    default void handleFrequencyPlacement(Interaction interaction, ItemStack placed, Player placer)
    {
        //tag placement with the frequency on the placed item
        tagWithFrequency(interaction, getFrequency(placed));
    }

    /**
     * @return Itemstack dropped that gets tagged with the frequency of a placement
     * @param placement custom item placement (use getPlacementFrequency to get its frequency)
     */
    @OnInteractionDropItems
    default ItemStack droppedFrequencyTaggedItem(Interaction placement)
    {
        var item = getLibrary().getItem();
        tagWithFrequency(item, getFrequency(placement));
        return item;
    }

    //endregion

}
