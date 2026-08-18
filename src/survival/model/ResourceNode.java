package survival.model;

public class ResourceNode {
    private final Position position;
    private final ResourceType type;

    public ResourceNode(Position position, ResourceType type) {
        this.position = position;
        this.type = type;
    }

    public Position getPosition() {
        return position;
    }

    public ResourceType getType() {
        return type;
    }
}
