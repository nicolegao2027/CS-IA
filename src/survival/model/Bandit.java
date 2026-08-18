package survival.model;

public class Bandit {
    private final Position position;

    public Bandit(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }
}
