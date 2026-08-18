package survival.model;

import java.awt.Color;

public abstract class Disaster {
    private final String name;
    private final ResourceType requiredResource;
    private final Color mapColor;
    private final Color accentColor;

    protected Disaster(String name, ResourceType requiredResource, Color mapColor, Color accentColor) {
        this.name = name;
        this.requiredResource = requiredResource;
        this.mapColor = mapColor;
        this.accentColor = accentColor;
    }

    public String getName() {
        return name;
    }

    public ResourceType getRequiredResource() {
        return requiredResource;
    }

    public Color getMapColor() {
        return mapColor;
    }

    public Color getAccentColor() {
        return accentColor;
    }

    public String getArrivalMessage() {
        return name + " arrives";
    }

    public abstract String getThemeDescription();
}
