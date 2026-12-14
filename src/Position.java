import java.util.Objects;

public class Position {
    public int x = 0;
    public int y = 0;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static Position moveInDirection(Position p, Direction d) {
        Position pos = new Position(p.x, p.y);
        switch (d) {
            case NORTH -> pos.y -= 1;
            case SOUTH -> pos.y += 1;
            case EAST -> pos.x += 1;
            case WEST -> pos.x -= 1;
            default -> {
                // assert if unimplemented direction
                assert(false);
            }
        }
        return pos;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position other = (Position) obj;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return String.format("Position(%d, %d)", x, y);
    }
}
