public class LookCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        char[][] view;
        if (actor.getCandleMovesRemaining() > 0) {
            view = map.getCandleView(actor.getX(), actor.getY());
            actor.decrementCandleMoves();
        } else {
            view = map.getLookView(actor.getX(), actor.getY());
        }
        map.printView(view);
    }
}
