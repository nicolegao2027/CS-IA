package survival.model;

import java.awt.Color;

public class TsunamiDisaster extends Disaster {
    public TsunamiDisaster() {
        super("Tsunami", ResourceType.SANDBAGS, new Color(70, 130, 180), new Color(30, 90, 150));
    }

    @Override
    public String getThemeDescription() {
        return "Coastal flooding — gather sandbags before the wave arrives.";
    }
}
