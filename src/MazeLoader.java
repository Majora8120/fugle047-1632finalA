import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class MazeLoader {
    private HashMap<String, Maze> mazes = new HashMap<>();

    public MazeLoader(String filepath) {
        ArrayList<String> file = readFile(filepath);
        if (file == null) {
            throw new RuntimeException("Failed to load maze.");
        }
        int sectionStartIndex = 0;
        for (int i = 0; i < file.size(); i++) {
            if (file.get(i).equals("END")) {
                break;
            }
            if (file.get(i).equals("0")) {
                int sectionEndIndex = i;
                ArrayList<String> mazeData = new ArrayList<>(file.subList(sectionStartIndex, sectionEndIndex));
                Maze maze = new Maze(mazeData);
                mazes.put(maze.getName(), maze);
                sectionStartIndex = i + 1;
            }
        }
    }

    private static ArrayList<String> readFile(String filepath) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            return lines;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return null;
    }
}
