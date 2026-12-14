import java.util.Scanner;

public class Program {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the filepath to the maze file: ");
        String input = scanner.next();
        System.out.print('\n');
        try {
            MazeLoader mazeLoader = new MazeLoader(input);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
