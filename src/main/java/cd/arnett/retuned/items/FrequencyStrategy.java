package cd.arnett.retuned.items;

public enum FrequencyStrategy {
    Direct,
    Released,
    Both;

    public String getTag()
    {
        return switch (this)
        {
            case Direct -> "DF:";
            case Released -> "RF:";
            default -> "";
        };
    }
}
