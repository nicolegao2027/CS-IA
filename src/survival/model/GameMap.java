package survival.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameMap {
    public static final int GRID_SIZE = 12;

    private final List<ResourceNode> resources;
    private final List<Bandit> bandits;
    private final Random random;

    public GameMap() {
        this.resources = new ArrayList<>();
        this.bandits = new ArrayList<>();
        this.random = new Random();
    }

    public List<ResourceNode> getResources() {
        return resources;
    }

    public List<Bandit> getBandits() {
        return bandits;
    }

    public void generateMap(Disaster disaster, int levelNumber, Position playerStart) {
        resources.clear();
        bandits.clear();

        double resourceDensity = Math.max(0.12, 0.35 - (levelNumber - 1) * 0.05);
        int banditCount = 2 + levelNumber;

        for (int x = 0; x < GRID_SIZE; x++) {
            for (int y = 0; y < GRID_SIZE; y++) {
                Position pos = new Position(x, y);
                if (pos.equals(playerStart)) {
                    continue;
                }

                if (random.nextDouble() < resourceDensity) {
                    resources.add(new ResourceNode(pos, disaster.getRequiredResource()));
                } else if (random.nextDouble() < 0.04 + levelNumber * 0.01) {
                    bandits.add(new Bandit(pos));
                }
            }
        }

        while (resources.size() < 8 + levelNumber * 2) {
            Position pos = randomEmptyPosition(playerStart);
            if (pos != null) {
                resources.add(new ResourceNode(pos, disaster.getRequiredResource()));
            } else {
                break;
            }
        }

        while (bandits.size() < banditCount) {
            Position pos = randomEmptyPosition(playerStart);
            if (pos != null && !hasResourceAt(pos) && !hasBanditAt(pos)) {
                bandits.add(new Bandit(pos));
            } else if (pos == null) {
                break;
            }
        }
    }

    private Position randomEmptyPosition(Position playerStart) {
        for (int attempt = 0; attempt < 50; attempt++) {
            Position pos = new Position(random.nextInt(GRID_SIZE), random.nextInt(GRID_SIZE));
            if (!pos.equals(playerStart) && !hasResourceAt(pos) && !hasBanditAt(pos)) {
                return pos;
            }
        }
        return null;
    }

    public ResourceNode getResourceAt(Position pos) {
        for (ResourceNode resource : resources) {
            if (resource.getPosition().equals(pos)) {
                return resource;
            }
        }
        return null;
    }

    public Bandit getBanditAt(Position pos) {
        for (Bandit bandit : bandits) {
            if (bandit.getPosition().equals(pos)) {
                return bandit;
            }
        }
        return null;
    }

    public void removeResource(ResourceNode resource) {
        resources.remove(resource);
    }

    public void removeBandit(Bandit bandit) {
        bandits.remove(bandit);
    }

    private boolean hasResourceAt(Position pos) {
        return getResourceAt(pos) != null;
    }

    private boolean hasBanditAt(Position pos) {
        return getBanditAt(pos) != null;
    }
}
