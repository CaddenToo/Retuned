package cd.arnett.retuned.items.fieldradio;

import arnett.customItemsAPI.ItemManager;
import arnett.customItemsAPI.items.ItemLibrary;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.frequency.FrequencyListenerCache;
import cd.arnett.retuned.items.FrequencyStrategy;
import cd.arnett.retuned.modules.FrequencySpeakable;
import cd.arnett.retuned.modules.SpeakableCheck;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation;
import io.papermc.paper.event.player.PlayerInventorySlotChangeEvent;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.UUID;
import java.util.function.BiFunction;

public class FieldRadioLibrary extends ItemLibrary implements FrequencySpeakable<ItemStack> {

    static NamespacedKey fieldRadioSpeakingCheckKey = new NamespacedKey("retuned", "field_radio_check");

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

    @Override
    public ItemStack getItem() {
        ItemStack item = super.getItem();

        //make the item usable
        item.setData(DataComponentTypes.CONSUMABLE, Consumable.consumable()
                .consumeSeconds(Float.MAX_VALUE)
                .animation(ItemUseAnimation.TOOT_HORN)
                .hasConsumeParticles(false)
                .build());

        return item;
    }

    @Override
    public SpeakableCheck<ItemStack> speakingCheck() {
        return new SpeakableCheck<>(
            fieldRadioSpeakingCheckKey,
            (e, player) -> {
                //are they using a radio
                ItemStack activeItem = player.getActiveItem();
                if (ItemManager.getLibrary(activeItem) instanceof FieldRadioLibrary)
                    return activeItem;

                return null;
            }
        );
    }

    @Override
    public String getFrequencyByValue(ItemStack value) {
        return getFrequency(value);
    }

    @Override
    public FrequencyStrategy frequencyStrategy() {
        return FrequencyStrategy.Direct;
    }

    @Override
    public boolean trackInventoryMovements() {
        return true;
    }

    @Override
    public void onItemExitPlayerInventorySlot(PlayerInventorySlotChangeEvent e, ItemStack fieldRadio) {
        removeFrequencyConnection(e.getPlayer().getUniqueId(), fieldRadio);
    }

    @Override
    public void onItemEnterPlayerInventorySlot(PlayerInventorySlotChangeEvent e, ItemStack fieldRadio) {
        addFrequencyConnection(e.getPlayer().getUniqueId(), fieldRadio);
    }

    @Override
    public void onPlayerJoinWithItem(PlayerJoinEvent e, ItemStack item) {
        addFrequencyConnection(e.getPlayer().getUniqueId(), item);
    }

    @Override
    public void onPlayerQuitWithItem(PlayerQuitEvent e, ItemStack item) {
        removeFrequencyConnection(e.getPlayer().getUniqueId(), item);
    }

    void addFrequencyConnection(UUID playerId, ItemStack fieldRadio)
    {
        addFrequencyConnection(
                playerId,
                getFrequency(fieldRadio),
                () ->
                    new FrequencyListenerCache((id) -> {
                        var channel = Retuned.api.createStaticAudioChannel(id);
                        channel.addTarget(Retuned.api.getConnectionOf(playerId));
                        return channel;
                    })
        );
    }

    void removeFrequencyConnection(UUID playerId, ItemStack fieldRadio)
    {
        //remove channel cache
        removeFrequencyConnection(
                playerId,
                getFrequency(fieldRadio)
        );
    }
}
