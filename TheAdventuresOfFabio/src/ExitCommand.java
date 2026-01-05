import java.util.Map;

public class ExitCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // get the current tile item
        Character isExit = actor.getCurrentTileItem();
        // get actor inventory
        Map<String, Integer> inventory = actor.getInventory();
        // exit successfully if the actor is on tile E
        if (isExit != null && isExit == 'E') {
            System.out.println("Escape! Fabio got away with " + inventory.get("Gold") + " gold and " + inventory.get("Candle") + " candle.");
            game.stop();
        } else {
            System.out.println("This is not the way out.");
        }
        // decrement candle moves, if candle is active
        if (actor.getCandleMovesRemaining() > 0) {
            actor.decrementCandleMoves();
        }
    }
}
