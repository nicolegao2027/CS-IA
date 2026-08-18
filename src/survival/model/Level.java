package survival.model;

public class Level {
    private final int levelNumber;
    private final Disaster disaster;
    private final int requiredResources;
    private final GameMap gameMap;
    private final Player player;
    public static final int TIMER_SECONDS = 40;

    public Level(int levelNumber, Disaster disaster) {
        this.levelNumber = levelNumber;
        this.disaster = disaster;
        this.requiredResources =  levelNumber*4;
        this.gameMap = new GameMap();
        Position start = new Position(GameMap.GRID_SIZE / 2, GameMap.GRID_SIZE / 2);
        this.player = new Player(start);
        this.gameMap.generateMap(disaster, levelNumber, start);
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public Disaster getDisaster() {
        return disaster;
    }

    public int getRequiredResources() {
        return requiredResources;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public Player getPlayer() {
        return player;
    }

    public boolean hasMetRequirement() {
        return player.getResourceCount() >= requiredResources;
    }
}
