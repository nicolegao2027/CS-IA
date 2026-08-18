package survival.model;

public class Player {
    private Position position;
    private int resourceCount;

    public Player(Position startPosition) {
        this.position = startPosition;
        this.resourceCount = 0;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getResourceCount() {
        return resourceCount;
    }

    public void addResource(int amount) {
        resourceCount += amount;
    }

    public void loseResource(int amount) {
        resourceCount = Math.max(0, resourceCount - amount);
    }

    public void resetResourceCount() {
        resourceCount = 0;
    }
}
