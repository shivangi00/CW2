public class BotPlayer extends Player{
    private final BotStrategy strategy;
    private char[][] lastLookView;

    public BotPlayer(int x, int y, BotStrategy strategy, char symbol) {
        super(x, y, symbol);
        this.strategy = strategy;
    }

    public char[][] getlastLookView() {
        return lastLookView;
    }

    public void setLastLookView(char[][] lastLookView) {
        this.lastLookView = lastLookView;
    }

    public CommandType decideNextCommand() {
        return strategy.decideCommand(this, lastLookView);
    }
}
