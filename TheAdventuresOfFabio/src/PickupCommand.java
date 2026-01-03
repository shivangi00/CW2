public class PickupCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        Character item = actor.getCurrentTileItem();
        if (item == null) {
            System.out.println("There is nothing to pickup here...");
            return;
        }

        if (item == 'C') {
            actor.addToInventory("Candle");
            System.out.println("A candle! This should light the way.");
        } else if (item == 'G') {
            actor.addToInventory("Gold");
            System.out.println("What's this? Some treasure?");
        }
        actor.setCurrentTileItem(null);
        map.setSymbol(actor.getX(), actor.getY(), 'P');
    }
}
