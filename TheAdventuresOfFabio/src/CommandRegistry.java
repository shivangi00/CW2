import java.util.HashMap;

public class CommandRegistry {
    private final HashMap<CommandType, Command> commands = new HashMap<>();

    public CommandRegistry() {
        commands.put(CommandType.LOOK, new LookCommand());
        commands.put(CommandType.MOVE_NORTH, new MoveCommand(0, -1));
        commands.put(CommandType.MOVE_SOUTH, new MoveCommand(0, 1));
        commands.put(CommandType.MOVE_WEST, new MoveCommand(-1, 0));
        commands.put(CommandType.MOVE_EAST, new MoveCommand(1, 0));
        commands.put(CommandType.PICKUP, new PickupCommand());
        commands.put(CommandType.INVENTORY, new InventoryCommand());
        commands.put(CommandType.EXIT, new ExitCommand());
        commands.put(CommandType.QUIT, new QuitCommand());
        commands.put(CommandType.CANDLE, new CandleCommand());
    }

    public void execute(CommandType type, Player actor, GameMap map, Game game) {
        Command c = commands.get(type);
        if (c != null) {
            c.execute(actor, map, game);
        } else {
            System.out.println("Command not implemented.");
        }
    }
}