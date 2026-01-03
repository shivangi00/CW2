public class MoveCommand implements Command {
    private final int dx;
    private final int dy;

    public MoveCommand(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void execute(Player actor, GameMap map, Game game) {
        int x = actor.getX();
        int y = actor.getY();
        int nx = x + dx;
        int ny = y + dy;

        if (!map.isInside(nx, ny) || !map.isWalkable(nx, ny)) {
            System.out.println("Hm, this wall is in the way.");
            return;
        }

        Character leavingItem = actor.getCurrentTileItem();
        if (leavingItem != null) {
            map.setSymbol(x, y, leavingItem);
        } else{
            map.setSymbol(x, y, '.');
        }

        Character presentItem = map.getSymbol(nx, ny);
        if (presentItem == 'C' || presentItem == 'G' || presentItem == 'E') {
            actor.setCurrentTileItem(presentItem);
        } else {
            actor.setCurrentTileItem(null);
        }

        actor.setPosition(nx, ny);
        map.setSymbol(nx, ny, 'P');

        actor.decrementCandleMoves();
    }
}
