import java.util.Scanner;

public class Game {
    private final GameMap map;
    private final Player player; // P
    private BotPlayer randomBot; //Z
    private BotPlayer chaseBot; //M
    private final Scanner scanner;
    private final CommandRegistry commands;
    private boolean running = true;
    private final int level; // 0, 1, 2

    // initialise class constructor
    public Game(GameMap map, Player player, int level, Scanner scanner) {
        this.map = map;
        this.player = player;
        player.setCurrentTileItem(map.getSymbol(player.getX(), player.getY()));
        this.level = level;
        this.scanner = scanner;
        this.commands = new CommandRegistry();

        // if level 1 or level 2 is selected, Z becomes active in the game
        if (level >= 1) {
            // place bot player, Z on the grid
            int zx = 1;
            int zy = 1;
            // for bot implementation 1, random bot moves
            this.randomBot = new BotPlayer(zx, zy, new RandomWalkStrategy(), 'Z');
            // set bot on grid
            map.setSymbol(zx, zy, 'Z');
        }

        // if level 2 is selected, M player becomes active in the game
        if (level == 2) {
            // place bot player, M on the grid
            int mx = 1;
            int my = 2;
            // for bot implementation 2: chase player P
            this.chaseBot = new BotPlayer(mx, my, new ChaseWalkStrategy(), 'M');
            // set bot on grid
            map.setSymbol(mx, my, 'M');
        }
    }

    // initialise scanner object to be reused across the project
    public Scanner getScanner() {            
        return scanner;
    }

    public void run() {
        /*  This function runs the game on the console for the user.
            It reads user inputs, parses the commands and executes it.
            After human-player has took its turn, it checks for turns of Z and M 
            and checks if P got caught or P escaped.
         */
        System.out.println("Commands: look, move north, move south, move east, move west, pickup, inventory, exit, quit");
        while (running) {
            System.out.print("[Enter Command: ");
            if (!scanner.hasNextLine()) {
                System.out.println("Would you like to play again?\n" + //
                                                "Enter yes or no (y/n): ");
                String response = scanner.nextLine().trim().toLowerCase();
                if (response.equals("y")) {
                    continue;
                } else{
                    break;
                }
            }
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.isEmpty()) {
                continue;
            }
            // parse user input command
            CommandType type = parseCommand(line);
            if (type == null) {
                System.out.println("Invalid command. Try again.");
                continue;
            }
            // execute human player, P's turn
            commands.execute(type, player, map, this);
            // check if game still running
            if(!running) break;
            // execute bot Z's turn
            if(level >= 1) {
                CommandType zType = randomBot.decideNextCommand();
                commands.execute(zType, randomBot, map, this);
                if (player.getX() == randomBot.getX() && player.getY() == randomBot.getY()) {
                    System.out.println("Game over! Fabio was caught!");
                    stop();
                }
            }
            // check if game is still running
            if(!running) break;
            // execute bot M's turn
            if(level == 2) {
                CommandType mType = chaseBot.decideNextCommand();
                commands.execute(mType, chaseBot, map, this);
                if (player.getX() == chaseBot.getX() && player.getY() == chaseBot.getY()) {
                    System.out.println("Game over! Fabio was caught!");
                    stop();
                }
            }
        }
        System.out.println("Game over.");
    }

    CommandType parseCommand(String input) {
        switch (input) {
            case "look":
                return CommandType.LOOK;
            case "move north":
                return CommandType.MOVE_NORTH;
            case "move south":
                return CommandType.MOVE_SOUTH;
            case "move west":
                return CommandType.MOVE_WEST;
            case "move east":
                return CommandType.MOVE_EAST;
            case "pickup":
                return CommandType.PICKUP;
            case "candle":
                return CommandType.CANDLE;
            case "inventory":
                return CommandType.INVENTORY;
            case "exit":
                return CommandType.EXIT;
            case "quit":
                return CommandType.QUIT;
            default:
                return null;
        }
    }

    public void stop() {
        this.running = false;
    }
}
