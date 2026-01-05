public class CandleCommand implements Command{
    public boolean candleView = false;

    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // check if actor has a candle in inventory
        boolean hasCandle = actor.getInventory().containsKey("Candle");
        if (!hasCandle) {
            System.out.println("There is no candle.");
            return;
        }
        // if candle is present, set candle moves remaining to 4
        actor.setCandleMovesRemaining(4);
        System.out.println("I light a candle. It won't last long though...");
        // get the candle view 9x9 matrix from game map
        char[][] view = map.getCandleView(actor.getX(), actor.getY());
        // print the candle view
        map.printView(view);
    }
}
