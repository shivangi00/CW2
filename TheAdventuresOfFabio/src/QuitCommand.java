import java.util.Scanner;

public class QuitCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // decrement candle moves, if candle command is active
        if (actor.getCandleMovesRemaining() > 0) {
            actor.decrementCandleMoves();
        }
        // confirm if the user wants to quit the game
        Scanner in = game.getScanner();
        System.out.println("You're about to quit the game. Are you sure?\n" + //
                        "Enter yes or no (y/n): ");
        if (!in.hasNextLine()) return;
        String answer = in.nextLine().trim().toLowerCase();
        while (!answer.equals("y") && !answer.equals("n")) {
            System.out.print("Please enter 'y' or 'n': ");
            if (!in.hasNextLine()) {
                return;
            }
            answer = in.nextLine().trim().toLowerCase();
        }

        if (answer.equals("y")) {
            game.stop();
        }
    }
}
