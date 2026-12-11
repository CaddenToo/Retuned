package cd.arnett.retuned.modules;

import arnett.customItemsAPI.items.ItemLibrary;
import arnett.customItemsAPI.items.modules.ItemModule;
import arnett.customItemsAPI.items.modules.callbacks.annotations.ItemGiveCommand;
import arnett.customItemsAPI.items.modules.callbacks.annotations.OnInteractionDropItems;
import arnett.customItemsAPI.items.modules.callbacks.annotations.OnInteractionPlaced;
import cd.arnett.caddamands.cattamands.arguments.ArgumentHelper;
import cd.arnett.caddamands.cattamands.arguments.Cattarameter;
import cd.arnett.caddamands.cattamands.cattamand.Cattamand;
import cd.arnett.caddamands.cattamands.cattamand.LiteralCattamand;
import cd.arnett.retuned.frequency.FrequencyListenerCache;
import cd.arnett.retuned.frequency.FrequencyManager;
import cd.arnett.retuned.items.FrequencyStrategy;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;

public interface FrequencyModule extends ItemModule {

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


    /**
     * @return When this placement is broken should a frequency tagged instance of this item from
     * droppedFrequencyTaggedItem be dropped as well as it's normal drops.
     */
    default boolean dropFrequencyTaggedItemInstance()
    {
        return true;
    }


    //endregion


    //region Connections

    /*=================================================================================================
                        -  Connections  -
    =================================================================================================*/


    /**
     * Adds a frequency connection to the Frequency manager for whatever you need to create it for
     * @param id Id of listener key, typically this would be the interaction entity like with a speaker
     * @param frequency Frequency to connect to
     * @param listenerCacheProvider Supplier for how to build a Frequency listener cache attached to the receiver,
     *                              Like with a speaker, this would build a cache based off an entity audio channel off the speaker.
     *                              You will probalby need to do lambda in lambda here.
     */
    default void addFrequencyConnection(UUID id, String frequency, Supplier<FrequencyListenerCache> listenerCacheProvider)
    {
        if(frequency == null)
            return;

        //add channel cache
        if(!FrequencyManager.hasRegisteredListenerCache(id))
            FrequencyManager.addAndConnectListenerCacheToFrequency(
                    id,
                    listenerCacheProvider.get(),
                    frequency,
                    frequencyStrategy()
            );
        else
        {
            FrequencyManager.connectListenerToFrequency(
                    id, frequency, frequencyStrategy()
            );
        }
    }

    default void removeFrequencyConnection(UUID id, String frequency)
    {
        if(frequency == null)
            return;

        //remove channel cache
        FrequencyManager.removeListenerFromFrequency(
                id,
                frequency,
                frequencyStrategy()
        );
    }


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

    @OnInteractionPlaced(priority = EventPriority.HIGH)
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


    @ItemGiveCommand()
    default Cattamand giveFrequencyItemCommand() {
        ItemLibrary library = getLibrary();
        return new LiteralCattamand(
                library.name(),
                "op",
                List.of(
                        new Cattarameter(
                                "frequency",
                                StringArgumentType.string(),
                                (ctx) -> List.of(
                                        "\"Test Frequency\""
                                ),
                                (ctx) -> {
                                    String fq = ctx.getArgument("frequency", String.class);

                                    //get the player(s) to give to
                                    ArgumentHelper.getPlayersFromArgs("receiver", ctx).forEach(player -> {
                                        player.give(getFrequencyTaggedItem(fq));
                                    });

                                    //successful execution
                                    return Command.SINGLE_SUCCESS;
                                }
                        ),
                        new Cattarameter(
                                "count",
                                IntegerArgumentType.integer(
                                        0,
                                        library.baseMaterial().getMaxStackSize()
                                ),
                                null,
                                (ctx) -> {
                                    String fq = ctx.getArgument("frequency", String.class);
                                    int count = ctx.getArgument("count", int.class);

                                    //get the player(s) to give to
                                    ArgumentHelper.getPlayersFromArgs("receiver", ctx).forEach(player -> {
                                        player.give(getFrequencyTaggedItem(fq, count));
                                    });

                                    //successful execution
                                    return Command.SINGLE_SUCCESS;
                                }
                        )
                ),
                context -> {

                    //get the player(s) to give to
                    ArgumentHelper.getPlayersFromArgs("receiver", context).forEach(player -> {
                        player.give(library.getItem());
                    });

                    //successful execution
                    return Command.SINGLE_SUCCESS;
                }
        ).setAliases(List.of(library.identifier().toString()));
    }

    //endregion

}
