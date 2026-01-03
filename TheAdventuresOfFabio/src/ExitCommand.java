import java.util.Map;

public class ExitCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        Character isExit = actor.getCurrentTileItem();
        Map<String, Integer> inventory = actor.getInventory();
        if (isExit == 'E') {
            System.out.println("Escape! Fabio got away with " + inventory.get("Gold") + " gold and " + inventory.get("Candle") + " candle.");
            game.stop();
        } else {
            System.out.println("This is not the way out.");
        }
    }
}
