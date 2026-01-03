public class CandleCommand implements Command{
    public boolean candleView = false;

    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // check if payer has a candle
        boolean hasCandle = actor.getInventory().containsKey("Candle");
        if (!hasCandle) {
            System.out.println("There is no candle.");
            return;
        }
        actor.setCandleMovesRemaining(4);
        System.out.println("I light a candle. It won't last long though...");
        char[][] view = map.getCandleView(actor.getX(), actor.getY());
        // print the candle view
        map.printView(view);
    }
}
