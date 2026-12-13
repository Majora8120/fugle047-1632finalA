import java.util.HashSet;

public class Node {
    // Should add a type enum so the start and end can just be nodes
    private Position position;
    // northwardOptions are the directions that can be traveled when the node
    // is approached while heading north. ie when you are south of the node and travel to it.
    private HashSet<Direction> northwardOptions;
    private HashSet<Direction> southwardOptions;
    private HashSet<Direction> eastwardOptions;
    private HashSet<Direction> westwardOptions;

    public Node(Position p, HashSet<Direction> n, HashSet<Direction> s,
                HashSet<Direction> e, HashSet<Direction> w) {
        this.position = p;
        this.northwardOptions = n;
        this.southwardOptions = s;
        this.eastwardOptions = e;
        this.westwardOptions = w;
    }

    // Returns the available directions of travel for the direction you are heading.
    public HashSet<Direction> getAvailableDirections(Direction d) {
        switch (d) {
            case NORTH -> {
                return northwardOptions;
            }
            case SOUTH -> {
                return southwardOptions;
            }
            case EAST -> {
                return eastwardOptions;
            }
            case WEST -> {
                return westwardOptions;
            }
        }
        return null;
    }

    public Position getPosition() {
        return position;
    }
}
