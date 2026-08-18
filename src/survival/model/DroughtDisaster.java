package survival.model;

import java.awt.Color;

public class DroughtDisaster extends Disaster {
    public DroughtDisaster() {
        super("Drought", ResourceType.WATER, new Color(210, 180, 100), new Color(180, 140, 60));
    }

    @Override
    public String getThemeDescription() {
        return "A scorching desert — collect water before the drought hits.";
    }
}
