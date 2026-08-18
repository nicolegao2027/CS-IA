package survival.model;

public enum ResourceType {
    WATER("Water"),
    SANDBAGS("Sandbags"),
    SUPPLIES("Supplies"),
    FUEL("Fuel"),
    MEDICINE("Medicine");

    private final String displayName;

    ResourceType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
