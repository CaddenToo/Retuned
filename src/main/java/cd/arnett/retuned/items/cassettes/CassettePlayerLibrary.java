package cd.arnett.retuned.items.cassettes;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.items.ListenerInteractorLibrary;
import de.maxhenkel.voicechat.api.packets.SoundPacket;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Interaction;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.UUID;

public class CassettePlayerLibrary extends ListenerInteractorLibrary {

    @Override
    public String name() {
        return "cassette_player";
    }

    @Override
    public String displayName() {
        return "Cassette Player";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "cassette_player");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "cassette_player");
    }

    @Override
    public Material baseMaterial() {
        return Material.HEART_OF_THE_SEA;
    }

    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "cassette_player");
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
        return 1f;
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

    @Override
    public void HandleAudioPacket(SoundPacket packet, UUID sender, UUID value) {
        System.out.println("hearing packet");
    }

    public void onInteractedWithCassette()
    {

    }
}
