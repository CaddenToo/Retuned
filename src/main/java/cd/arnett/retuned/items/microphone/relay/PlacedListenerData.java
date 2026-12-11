package cd.arnett.retuned.items.microphone.relay;

import org.bukkit.Location;

public class PlacedListenerData {

    public Location location;
    public final String frequency;

    public PlacedListenerData(Location location, String frequency) {
        this.location = location;
        this.frequency = frequency;
    }
}
