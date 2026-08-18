package survival.model;

import java.awt.Color;

public class TyphoonDisaster extends Disaster {
    public TyphoonDisaster() {
        super("Typhoon", ResourceType.SUPPLIES, new Color(90, 100, 110), new Color(60, 70, 80));
    }

    @Override
    public String getThemeDescription() {
        return "Violent winds ahead — stock up on supplies before the typhoon strikes.";
    }
}
