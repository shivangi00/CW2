import java.util.Scanner;

public class Game {
    private final GameMap map;
    private final Player player;
    private final BotPlayer randomBot; //Z
    private final BotPlayer chaseBot; //M
    private final CommandRegistry commands;
    private boolean running = true;
    private final int level; // 0, 1, 2

    public Game(GameMap map, Player player, int level) {
        this.map = map;
        this.player = player;
        this.level = level;
        this.commands = new CommandRegistry();

        if (level >= 1) {
            // place bot player on the grid
            int zx = 1;
            int zy = 1;
            // for bot implementation 1
            this.bot = new BotPlayer(zx, zy, new RandomWalkStrategy());
            // set bot on grid
            map.setSymbol(zx, zy, 'Z');
        }

        if (level == 2) {
            // place bot player on the grid
            int mx = 1;
            int my = 2;
            this.bot = new BotPlayer(mx, my, new ChaseWalkStrategy());
            // set bot on grid
            map.setSymbol(mx, my, 'M');
        }
        
    }

    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Commands: look, move north, move south, move east, move west, pickup, inventory, exit, quit");

            while (running) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String line = scanner.nextLine().trim().toLowerCase();
                if (line.isEmpty()) {
                    continue;
                }

                CommandType type = parseCommand(line);
                if (type == null) {
                    System.out.println("Invalid command. Try again.");
                    continue;
                }
                // for human player
                commands.execute(type, player, map, this);

                if(!running) break;

                if(level >= 1) {
                    CommandType zType = randomBot.decideNextCommand();
                    commands.execute(zType, randomBot, map, this);
                    if (player.getX() == randomBot.getX() && player.getY() == randomBot.getY()) {
                        System.out.println("Z caught you. You are dead.");
                        stop();
                    }
                }
                
                if(!running) break;

                if(level == 2) {
                    CommandType mType = chaseBot.decideNextCommand();
                    commands.execute(mType, chaseBot, map, this);
                    if (player.getX() == chaseBot.getX() && player.getY() == chaseBot.getY()) {
                        System.out.println("Z caught you. You are dead.");
                        stop();
                    }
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
