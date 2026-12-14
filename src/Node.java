import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Node {
    // Should add a type enum so the start and end can just be nodes
    private Position position;
    // northwardOptions are the directions that can be traveled when the node
    // is approached while heading north. ie when you are south of the node and travel to it.
    private HashSet<Direction> northwardOptions = new HashSet<>();
    private HashSet<Direction> southwardOptions = new HashSet<>();
    private HashSet<Direction> eastwardOptions = new HashSet<>();
    private HashSet<Direction> westwardOptions = new HashSet<>();

    public Node(String data) {
        ArrayList<String> nodeData = new ArrayList<>(Arrays.asList(data.split(" ")));
        String posY = nodeData.get(0);
        String posX = nodeData.get(1);
        this.position = new Position(Integer.parseInt(posX), Integer.parseInt(posY));

        ArrayList<String> directionData = new ArrayList<>(nodeData.subList(2, nodeData.size()));
        for (String s : directionData) {
            if (s.equals("*")) {
                break;
            }

            char dirChar = s.charAt(0);
            Direction approtchDirection = Direction.stringToEnum(Character.toString(dirChar));

            for (int i = 1; i < s.length(); i++) {
                char c = s.charAt(i);
                switch (approtchDirection) {
                    case NORTH -> {
                        switch (c) {
                            case 'F' -> northwardOptions.add(Direction.NORTH);
                            case 'L' -> northwardOptions.add(Direction.WEST);
                            case 'R' -> northwardOptions.add(Direction.EAST);
                        }
                    }
                    case SOUTH -> {
                        switch (c) {
                            case 'F' -> southwardOptions.add(Direction.SOUTH);
                            case 'L' -> southwardOptions.add(Direction.EAST);
                            case 'R' -> southwardOptions.add(Direction.WEST);
                        }
                    }
                    case EAST -> {
                        switch (c) {
                            case 'F' -> eastwardOptions.add(Direction.EAST);
                            case 'L' -> eastwardOptions.add(Direction.NORTH);
                            case 'R' -> eastwardOptions.add(Direction.SOUTH);
                        }
                    }
                    case WEST -> {
                        switch (c) {
                            case 'F' -> westwardOptions.add(Direction.WEST);
                            case 'L' -> westwardOptions.add(Direction.SOUTH);
                            case 'R' -> westwardOptions.add(Direction.NORTH);
                        }
                    }
                }
            }
        }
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
