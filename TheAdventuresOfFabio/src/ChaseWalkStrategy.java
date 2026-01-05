import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChaseWalkStrategy implements BotStrategy {
    /* This class decides the command for the bot, M that chases player, P on the grid */
    private final Random random = new Random();
    private final RandomWalkStrategy fallback = new RandomWalkStrategy(); // reuse existing random walk

    @Override
    public CommandType decideCommand(BotPlayer bot, char[][] lastLookView) {
        // If the bot never implemented LOOK command
        // let random walk strategy decide (it may choose LOOK or a MOVE)
        if (lastLookView == null) {
            return fallback.decideCommand(bot, lastLookView);
        }

        // In the 5x5 view, bot is at center (2, 2)
        int size = lastLookView.length;
        int cy = size / 2;
        int cx = size / 2;
        // the row and col position of bot's target, P
        int targetRow = -1;
        int targetCol = -1;

        // Search for human player 'P' in the 5x5 view
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (lastLookView[r][c] == 'P') {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
            // break the loop if player is found in visibility
            if (targetRow != -1) break;
        }

        // Player not visible: fall back to random movement instead of chasing the player P
        if (targetRow == -1) {
            return fallback.decideCommand(bot, lastLookView);
        }

        // calculate the distance between bot, M and player, P
        // positive = P is below, right and negative = P is above, left of M
        int dRow = targetRow - cy;
        int dCol = targetCol - cx;

        // Try to move in direction that reduces distance the most
        List<CommandType> options = new ArrayList<>();

        if (Math.abs(dRow) >= Math.abs(dCol)) {
            // player, P is either one step up or down from M, choose either, if not blocked by wall
            if (dRow < 0 && lastLookView[cy - 1][cx] != '#') {
                options.add(CommandType.MOVE_NORTH);
            } else if (dRow > 0 && lastLookView[cy + 1][cx] != '#') {
                options.add(CommandType.MOVE_SOUTH);
            }
        } else {
            // player, P is either one step left or right from M, choose either, if not blocked by wall
            if (dCol < 0 && lastLookView[cy][cx - 1] != '#') {
                options.add(CommandType.MOVE_WEST);
            } else if (dCol > 0 && lastLookView[cy][cx + 1] != '#') {
                options.add(CommandType.MOVE_EAST);
            }
        }

        // Fallback: any non-wall direction around the bot to ensure bot still moves
        if (options.isEmpty()) {
            if (lastLookView[cy - 1][cx] != '#') options.add(CommandType.MOVE_NORTH);
            if (lastLookView[cy + 1][cx] != '#') options.add(CommandType.MOVE_SOUTH);
            if (lastLookView[cy][cx - 1] != '#') options.add(CommandType.MOVE_WEST);
            if (lastLookView[cy][cx + 1] != '#') options.add(CommandType.MOVE_EAST);
        }

        if (options.isEmpty()) {
            // Completely stuck: let random walk strategy decide (it may choose LOOK again)
            return fallback.decideCommand(bot, lastLookView);
        }
        // choose a random move for the bot M
        return options.get(random.nextInt(options.size()));
    }
}
