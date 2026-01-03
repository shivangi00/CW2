public class QuitCommand implements Command {
    @Override
    public void execute(Player actor, GameMap map, Game game) {
        System.out.println("Quitting the game.");
        game.stop();
    }
}
