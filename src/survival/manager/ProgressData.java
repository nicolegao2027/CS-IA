package survival.manager;

import java.io.Serializable;

public class ProgressData implements Serializable {
    private static final long serialVersionUID = 1L;

    private int highestUnlockedLevel;

    public ProgressData(int highestUnlockedLevel) {
        this.highestUnlockedLevel = highestUnlockedLevel;
    }

    public int getHighestUnlockedLevel() {
        return highestUnlockedLevel;
    }

    public void unlockLevel(int levelNumber) {
        if (levelNumber + 1 > highestUnlockedLevel && levelNumber < 5) {
            highestUnlockedLevel = levelNumber + 1;
        }
        if (levelNumber == 5) {
            highestUnlockedLevel = 6;
        }
    }

    public boolean isLevelUnlocked(int levelNumber) {
        return levelNumber <= highestUnlockedLevel;
    }

    public boolean hasCompletedAllLevels() {
        return highestUnlockedLevel > 5;
    }

    public void reset() {
        highestUnlockedLevel = 1;
    }
}
