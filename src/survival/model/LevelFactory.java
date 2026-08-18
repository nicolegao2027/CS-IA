package survival.model;

public class LevelFactory {
    public static final int TOTAL_LEVELS = 5;

    public static Disaster getDisasterForLevel(int levelNumber) {
        return switch (levelNumber) {
            case 1 -> new DroughtDisaster();
            case 2 -> new TsunamiDisaster();
            case 3 -> new TyphoonDisaster();
            case 4 -> new BlizzardDisaster();
            case 5 -> new EarthquakeDisaster();
            default -> new DroughtDisaster();
        };
    }

    public static Level createLevel(int levelNumber) {
        if (levelNumber < 1 || levelNumber > TOTAL_LEVELS) {
            throw new IllegalArgumentException("Invalid level: " + levelNumber);
        }
        return new Level(levelNumber, getDisasterForLevel(levelNumber));
    }
}
