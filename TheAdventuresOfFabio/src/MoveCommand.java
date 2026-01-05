public class MoveCommand implements Command {
    private final int dx;
    private final int dy;

    public MoveCommand(int dx, int dy) {
        // direction in which the actor wishes to move
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void execute(Player actor, GameMap map, Game game) {
        // current position of the actor
        int x = actor.getX();
        int y = actor.getY();
        // new expected position of the actor
        int nx = x + dx;
        int ny = y + dy;
        // check if the new expected position is in the walkable region
        // or if it is a wall
        if (!map.isWalkable(nx, ny)) {
            if (actor.getSymbol() == 'P') {
                System.out.println("Hm, this wall is in the way.");
            }
            return;
        }
        // get the item that was present on the current tile (C or E or G)
        // before the actor moved here
        Character leavingItem = actor.getCurrentTileItem();
        if (leavingItem != null) {
            // reset the symbol on the tile
            map.setSymbol(x, y, leavingItem);
        } else{
            // mark the tile with '.' walkable symbol
            map.setSymbol(x, y, '.');
        }

        // get the present item on the current tile
        Character presentItem = map.getSymbol(nx, ny);
        if (presentItem == 'C' || presentItem == 'G' || presentItem == 'E') {
            // store the current tile item
            actor.setCurrentTileItem(presentItem);
        } else {
            actor.setCurrentTileItem(null);
        }
        // move actor to the new expected position
        actor.setPosition(nx, ny);
        // set the actor's symbol on the grid of game map
        map.setSymbol(nx, ny, actor.getSymbol());
        // decrement candle moves remaining, if candle is already active
        actor.decrementCandleMoves();
    }
}
