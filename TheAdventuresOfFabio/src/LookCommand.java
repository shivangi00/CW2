public class LookCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        char[][] view;
        // check if Candle command is still active or not
        if (actor.getCandleMovesRemaining() > 0) {
            // get candle view 5x5 matrix and decrement candle moves remaining
            view = map.getCandleView(actor.getX(), actor.getY());
            actor.decrementCandleMoves();
        } else {
            // get look view 9x9 matrix
            view = map.getLookView(actor.getX(), actor.getY());
        }
        if (!(actor instanceof BotPlayer)) {
            // display the view if player is P
            map.printView(view);
        }

        // set lastLook view for bot player
        if (actor instanceof BotPlayer){
            ((BotPlayer) actor).setLastLookView(view);
        }
    }
}
