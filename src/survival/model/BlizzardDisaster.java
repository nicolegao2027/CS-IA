package survival.model;

import java.awt.Color;

public class BlizzardDisaster extends Disaster {
    public BlizzardDisaster() {
        super("Blizzard", ResourceType.FUEL, new Color(200, 220, 240), new Color(150, 180, 210));
    }

    @Override
    public String getThemeDescription() {
        return "Freezing temperatures — collect fuel to stay warm.";
    }
}
