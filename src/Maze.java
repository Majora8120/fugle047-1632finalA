import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Maze {
    private String name;
    // I don't store the start and goal as nodes because I don't want to deal
    // with it in the node class
    private Position startPosition;
    private Direction startDirection;
    private Position goalPosition;
    // A hacky way to get the direction the goal node would be entered if it was an actual node.
    private Direction goalDirectionEntered;
    private HashMap<Position, Node> nodes = new HashMap<>();

    public Maze(ArrayList<String> data) {
        this.name = data.get(0);
        String[] startGoalData = data.get(1).split(" ");
        String startY = startGoalData[0];
        String startX = startGoalData[1];
        String startDirection = startGoalData[2];
        String goalY = startGoalData[3];
        String goalX = startGoalData[4];

        this.startPosition = new Position(Integer.parseInt(startX), Integer.parseInt(startY));
        this.startDirection = Direction.stringToEnum(startDirection);
        this.goalPosition = new Position(Integer.parseInt(goalX), Integer.parseInt(goalY));

        ArrayList<String> nodeData = new ArrayList<>(data.subList(2, data.size()));
        for (int i = 0; i < nodeData.size(); i++) {
            Node node = new Node(nodeData.get(i));
            nodes.put(node.getPosition(), node);
        }

        solveMaze();
    }

    public String getName() {
        return name;
    }

    public void solveMaze() {
        System.out.printf("Solving maze: %s\n", name);
        ArrayList<VisitRecord> visited = new ArrayList<>();
        Position currentPosition = Position.moveInDirection(startPosition, startDirection);
        Node currentNode = nodes.get(currentPosition);
        visited = doSolveMaze(currentNode, startDirection, visited);
        if (visited == null) {
            System.out.println("Failed to solve maze");
            return;
        }
        System.out.printf("Position(%d, %d) Direction(%s)\n", startPosition.x, startPosition.y, startDirection.name());
        for (VisitRecord vr : visited) {
            System.out.println(vr.toString());
        }
        System.out.printf("Position(%d, %d) Direction(%s)\n", goalPosition.x, goalPosition.y, goalDirectionEntered.name());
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
            Position nextPosition = Position.moveInDirection(currentNode.getPosition(), d);
            if (nextPosition.equals(goalPosition)) {
                goalDirectionEntered = d;
                return visited;
            }

            Node nextNode = nodes.get(nextPosition);
            if ((nextNode == null)) throw new AssertionError();
            // Check if node is valid and not null.
            ArrayList<VisitRecord> result = doSolveMaze(nextNode, d, visited);
            if (result != null) {
                return result;
            }
        }
        visited.remove(visited.size() - 1);
        return null;
    }
}
