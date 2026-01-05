public class PickupCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {

        // decrement candle moves if candle command is active
        if (actor.getCandleMovesRemaining() > 0) {
            actor.decrementCandleMoves();
        }
        // get the item present on the current tile where the actor is positioned
        Character item = actor.getCurrentTileItem();
        // check if the current tile item can be picked up or not
        if (item == null) {
            System.out.println("There is nothing to pickup here...");
            return;
        }
        // check if candle or gold items are present on the current tile
        // and add them to inventory
        if (item == 'C') {
            actor.addToInventory("Candle");
            System.out.println("A candle! This should light the way.");
        } else if (item == 'G') {
            actor.addToInventory("Gold");
            System.out.println("What's this? Some treasure?");
        }
        // remove the tile item and replace it with (.) after item is picked up
        actor.setCurrentTileItem(null);
        map.setSymbol(actor.getX(), actor.getY(), 'P');
    }
}
