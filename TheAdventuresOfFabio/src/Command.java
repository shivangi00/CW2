public interface Command {
    // interface for command classes to execute each command independently
    void execute(Player actor, GameMap map, Game game);
}
