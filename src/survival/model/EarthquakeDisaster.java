package survival.model;

import java.awt.Color;

public class EarthquakeDisaster extends Disaster {
    public EarthquakeDisaster() {
        super("Earthquake", ResourceType.MEDICINE, new Color(120, 100, 80), new Color(80, 60, 40));
    }

    @Override
    public String getThemeDescription() {
        return "The ground is unstable — find medicine before the quake hits.";
    }
}
