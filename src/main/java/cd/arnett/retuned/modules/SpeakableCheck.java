package cd.arnett.retuned.modules;

import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.function.BiFunction;

public class SpeakableCheck<T> {

    public final NamespacedKey key;
    public final BiFunction<MicrophonePacketEvent, Player, T> checkFunction;

    public SpeakableCheck(NamespacedKey key, BiFunction<MicrophonePacketEvent, Player, T> checkFunction) {
        this.key = key;
        this.checkFunction = checkFunction;
    }

}
