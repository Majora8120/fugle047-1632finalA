import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Maze {
    private Position startPosition;
    private Direction startDirection;
    private Position goalPosition;
    private HashMap<Position, Node> nodes;

    public Maze() {
        startPosition = new Position(1, 3);
        startDirection = Direction.NORTH;
        goalPosition = new Position(3, 3);

        nodes = new HashMap<>();
        HashSet<Direction> n1dn = new HashSet<Direction>();
        n1dn.add(Direction.EAST);
        nodes.put(new Position(1, 2),
                new Node(new Position(1, 2),
                        n1dn,
                        null,
                        null,
                        null));

        HashSet<Direction> n2de = new HashSet<Direction>();
        n2de.add(Direction.EAST);
        nodes.put(new Position(2, 2),
                new Node(new Position(2, 2),
                        null,
                        null,
                        n2de,
                        null));

        HashSet<Direction> n3de = new HashSet<Direction>();
        n3de.add(Direction.SOUTH);
        nodes.put(new Position(3, 2),
                new Node(new Position(3, 2),
                        null,
                        null,
                        n3de,
                        null));


        solveMaze();

        System.out.println("Fuckyou");
    }


    public void solveMaze() {
        ArrayList<VisitRecord> visited = new ArrayList<>();
        Node currentNode = nodes.get(new Position(1, 2));
        visited = doSolveMaze(currentNode, Direction.NORTH, visited);
        for (VisitRecord vr : visited) {
            System.out.println(vr.toString());
        }
    }

    public ArrayList<VisitRecord> doSolveMaze(Node currentNode, Direction directionApproached,
                                              ArrayList<VisitRecord> visited) {
        VisitRecord visit = new VisitRecord(currentNode, directionApproached);
        if (visited.contains(visit)) {
            return null;
        }
        visited.addLast(visit);
        HashSet<Direction> availableDirections = currentNode.getAvailableDirections(directionApproached);
        if (availableDirections == null || availableDirections.isEmpty()) {
            return null;
        }
        for (Direction d : availableDirections) {
            Position nextPosition = currentNode.getPosition();
            switch (d) {
                case NORTH -> nextPosition.y -= 1;
                case SOUTH -> nextPosition.y += 1;
                case EAST -> nextPosition.x += 1;
                case WEST -> nextPosition.x -= 1;
                default -> throw new UnsupportedOperationException("Unsupported direction.");
            }
            if (nextPosition.equals(goalPosition)) {
                return visited;
            }

            Node nextNode = nodes.get(nextPosition);
            // Check if node is valid and not null.
            ArrayList<VisitRecord> result = doSolveMaze(nextNode, d, visited);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
