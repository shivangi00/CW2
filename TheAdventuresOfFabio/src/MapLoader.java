import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class MapLoader {
    /*The MapLoader class, reads the input map.txt file and converts the input 
    to a char[][] grid and also checks the validity of the grid. */
    public static GameMap load (String path) {
        // load the game map from file map.txt
        File myObj = new File(path);
        List<String> lines;
        char[][] grid = null;
        try {
            // read all lines from the file
            lines = Files.readAllLines(Paths.get(path));
            // validity check 1: check if the lines are empty
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Unable to load map. File is empty.");
            }
            // convert lines to a 2D char array, 
            // by taking the stream of line, converting "abc" to {'a', 'b', 'c'}
            // and then collecting the char array to char[][]
            grid = lines.stream().map(String::toCharArray).toArray(char[][]::new);

            // validity check 2: validate grid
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
        /* validity check 2.1: 
         a. checks if the grid has a consisten length and width
         b. checks if the first and last rows and cols have all '#' */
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
        /* validity check 2.2:
         a. check if the grid has at least one gold, G and at least on exit, E and
            at least 4 spaces.
         b. check for the presence of any invalid characters in the walkable region.
         */
        int rows = grid.length;
        int cols = grid[0].length;
        boolean hasExit = false;
        boolean hasGold = false;
        int walkableCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = grid[r][c];
                if (ch == 'E') hasExit = true;
                if (ch == 'G') hasGold = true;
                if (ch == '.') walkableCount++;
                // chars in walkable region should belong to the symbols [E, C, G, .]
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
            throw new IllegalArgumentException("Unable to load map. The map must have at least one gold.");
        }

        if (walkableCount < 4) {
            throw new IllegalArgumentException("Unable to load map. The map must have at least 4 spaces.");
        }
    }
}