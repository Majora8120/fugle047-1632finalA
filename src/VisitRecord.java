import java.util.Objects;

public class VisitRecord {
    private Node node;
    // Direction of travel into the node.
    private Direction direction;

    public VisitRecord(Node node, Direction direction) {
        this.node = node;
        this.direction = direction;
    }

    public Node GetNode() {
        return node;
    }

    public Direction GetDirection() {
        return direction;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisitRecord)) {
            return false;
        }
        VisitRecord other = (VisitRecord) obj;
        return Objects.equals(node.getPosition(), other.node.getPosition()) && direction == other.direction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(node, direction);
    }

    @Override
    public String toString() {
        return String.format("Position(%d, %d) Direction(%s)", node.getPosition().x, node.getPosition().y, direction.name());
    }
}
