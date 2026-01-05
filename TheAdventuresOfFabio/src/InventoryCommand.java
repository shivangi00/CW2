import java.util.Map;

public class InventoryCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // get the actor's inventory
        Map<String, Integer> inventory = actor.getInventory();
        // check if inventory is empty or has items present in it
        if (inventory.isEmpty()) {
            System.out.println("I am not carrying anything.");
        } else {
            System.out.println("I have:");
            for (Map.Entry<String, Integer> item : inventory.entrySet()) {
                System.out.println(item.getValue() + " " + item.getKey());
            }
        }
        // decrement candle moves if candle is active
        if (actor.getCandleMovesRemaining() > 0) {
            actor.decrementCandleMoves();
        }
    }
}
