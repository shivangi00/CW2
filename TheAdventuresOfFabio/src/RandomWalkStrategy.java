import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomWalkStrategy implements BotStrategy {
    /* This class decides the command for the bot,Z that walks randomly on the grid */
    private final Random random = new Random();

    @Override
    public CommandType decideCommand(BotPlayer bot, char[][] lastLookView) {
        if (lastLookView == null || random.nextInt(3) == 0) {
            // First turn or occasionally: LOOK
            return CommandType.LOOK;
        }

        // In the 5x5 view, bot is at center (2, 2)
        int size = lastLookView.length;
        int cy = size / 2;
        int cx = size / 2;
        // list of options in which the bot can move
        List<CommandType> options = new ArrayList<>();

        // north: view[1][2]
        if (lastLookView[cy - 1][cx] != '#') {
            options.add(CommandType.MOVE_NORTH);
        }
        // south: view[3][2]
        if (lastLookView[cy + 1][cx] != '#') {
            options.add(CommandType.MOVE_SOUTH);
        }
        // west: view[2][1]
        if (lastLookView[cy][cx - 1] != '#') {
            options.add(CommandType.MOVE_WEST);
        }
        // east: view[2][3]
        if (lastLookView[cy][cx + 1] != '#') {
            options.add(CommandType.MOVE_EAST);
        }

        if (options.isEmpty()) {
            // just LOOK again
            return CommandType.LOOK;
        }
        // choose bot's next move randomly from the list
        return options.get(random.nextInt(options.size()));
    }
}
