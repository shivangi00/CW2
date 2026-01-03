import java.util.Map;

public class InventoryCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        Map<String, Integer> inventory = actor.getInventory();
        if (inventory.isEmpty()) {
            System.out.println("I am not carrying anything.");
        } else {
            System.out.println("I have:");
            for (Map.Entry<String, Integer> item : inventory.entrySet()) {
                System.out.println(item.getValue() + " " + item.getKey());
            }
        }
    }
}
