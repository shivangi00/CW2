import java.util.Scanner;

public class Main {
    /* The Main class prompts user to enter map.txt file, loads the game map, initialises the Player, 
    P position on the game map prompts the user to choose game level and runs the game. 
    It continues the game till user chooses not to play.*/
    public static void main(String[] args) {
        // initialise the scanner to be used throughout the program
        try (Scanner in = new Scanner(System.in)) {
            // playAgain enables the game to continue till the player chooses not to
            boolean playAgain = true;

            while (playAgain) {
                // enter the name of the map.txt file
                System.out.print("Enter map file name (e.g. map.txt): ");
                if (!in.hasNextLine()) {
                    break;
                }
                String mapFileName = in.nextLine().trim();
                GameMap map;
                try {
                    // load the game grid from the map.txt file and check if the grid is valid
                    map = MapLoader.load("src/" + mapFileName);
                } catch (Exception e) {
                    System.out.println("Failed to load map: " + e.getMessage());
                    System.out.println("Try again.\n");
                    continue;
                }
                // place the Player on a random valid starting position on the map
                int startX = 0;
                int startY = 0;
                for (int attempts = 0; attempts < 1000; attempts++) {
                    int x = (int) (Math.random() * map.getWidth());
                    int y = (int) (Math.random() * map.getHeight());
                    if (map.getSymbol(x, y) == '.') {
                        startX = x;
                        startY = y;
                        map.setSymbol(x, y, 'P');
                        break;
                    }
                }

                // choose game level
                int level = -1;
                System.out.println("Which difficulty would you like to play?");
                System.out.println("0: Fabio explores the cave alone.");
                System.out.println("1: Zack tries to catch Fabio.");
                System.out.println("2: Zack and Michael team up to catch Fabio.");
                System.out.print("> ");
                while (true) {
                    if (!in.hasNextInt()) {
                        if (!in.hasNextLine()) return;
                        in.nextLine();
                        System.out.println("Invalid input. Enter 0, 1, or 2.");
                        System.out.print("> ");
                        continue;
                    }
                    level = in.nextInt();
                    in.nextLine();
                    // check if the user enters the right option for level
                    if (level < 0 || level > 2) {
                        System.out.println("Invalid input. Enter 0, 1, or 2.");
                        System.out.print("> ");
                    } else {
                        break;
                    }
                }

                // start the game and initialise player and game class objects
                Player player = new Player(startX, startY);
                Game game = new Game(map, player, level, in);
                game.run();

                // prompt the user if they want to play again
                System.out.print("Would you like to play again?\n" + //
                                        "Enter yes or no (y/n):");
                if (!in.hasNextLine()) break;
                String answer = in.nextLine().trim().toLowerCase();
                while (!answer.equals("y") && !answer.equals("n")) {
                    System.out.print("Please enter 'y' or 'n': ");
                    if (!in.hasNextLine()) {
                        answer = "n";
                        break;
                    }
                    answer = in.nextLine().trim().toLowerCase();
                }
                playAgain = answer.equals("y");
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}