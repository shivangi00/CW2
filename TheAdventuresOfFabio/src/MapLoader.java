import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class MapLoader {
    public static GameMap load (String path) {
        // load the game map from file map.txt
        File myObj = new File(path);
        // read all lines from the file
        List<String> lines;
        char[][] grid = null;
        try {
            lines = Files.readAllLines(Paths.get(myObj.getPath()));
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Unable to load map. File is empty.");
            }
            // convert lines to a 2D char array, converts "abc" to {'a', 'b', 'c'}, collects to char[][]
            grid = lines.stream().map(String::toCharArray).toArray(char[][]::new);

            // validate grid
            validateGrid(grid);

            // remove this print statement later
            for (char[] row : grid) {
                System.out.println(java.util.Arrays.toString(row));
            }
            // end remove


        } catch (IOException e) {
            e.printStackTrace();
        }
        return new GameMap(grid);
    }

    private static void validateGrid(char[][] grid) {
        validateBars(grid);
        validateChars(grid);
    }

    private static void validateBars(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // All rows must have the same length (no char leak)
        for (int r = 1; r < rows; r++) {
            if (grid[r].length != cols) {
                throw new IllegalArgumentException(
                        "Unable to load map: inconsistent row lengths (char leak).");
            }
        }

        // validate first and last columns
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] != '#' || grid[r][cols - 1] != '#') {
                throw new IllegalArgumentException("Unable to load map. The map should have proper # boundaries.");
            }
        }

        // validate first and last rows
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] != '#' || grid[rows - 1][c] != '#') {
                throw new IllegalArgumentException("Unable to load map. The map should have proper # boundaries.");
            }
        }
    }

    private static void validateChars(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean hasExit = false;
        boolean hasGold = false;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = grid[r][c];
                if (ch == 'E') hasExit = true;
                if (ch == 'G') hasGold = true;
                // check chars in walkable region
                if (ch != '#') {
                    if (ch != 'E' && ch != 'G' && ch != 'C' && ch != '.') {
                        throw new IllegalArgumentException("Unable to load map. Invalid walkable char " + ch);
                    }
                }
            }
        }

        if (!hasExit) {
            throw new IllegalArgumentException("Unable to load map. The map must have at least one exit.");
        }

        if (!hasGold) {
            throw new IllegalArgumentException("Unable to load map. The map must have at least one gold");
        }
    }
}