import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            GameMap map = MapLoader.load("TheAdventuresOfFabio/src/map.txt");
            int startX = 0;
            int startY = 0;
            int level = -1;
            // Randomly assign a pstarting position for the player for cells that are '.'
            while (true) {
                int x = (int) (Math.random() * map.getWidth());
                int y = (int) (Math.random() * map.getHeight());
                if (map.getSymbol(x, y) == '.') {
                    startX = x;
                    startY = y;
                    map.setSymbol(x, y, 'P');
                    break;
                }
            }

            System.out.println("0: Fabio explores the cave alone.");
            System.out.println("1: Zack tries to catch Fabio.");
            System.out.println("2: Zack and Michael team up to catch Fabio.");
            try (Scanner in = new Scanner(System.in)) {
                System.out.print("> ");
                level = in.nextInt();
                while (level != 0 || level != 1 || level != 2) {
                    System.out.println("Invalid Input. Please enter correct level.");
                    level = in.nextInt();
                }
            }
            Player player = new Player(startX, startY);
            Game game = new Game(map, player, level);
            game.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
