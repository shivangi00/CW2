import java.util.HashMap;

public class Player {
    private int x;
    private int y;
    private final HashMap<String, Integer> inventory = new HashMap<>();
    public Character currentTileItem;
    public int candleMovesRemaining;
    public boolean candleActive;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void addToInventory(String item) {
        // if item is present in inventory, increase frequency by 1
        inventory.put(item, inventory.getOrDefault(item, 0) + 1);
    }

    public HashMap<String, Integer> getInventory() {
        return inventory;
    }

    public Character getCurrentTileItem() {
        return currentTileItem;
    }

    public void setCurrentTileItem(Character currentTileItem) {
        this.currentTileItem = currentTileItem;
    }

    public int getCandleMovesRemaining() {
        return candleMovesRemaining;
    }

    public void setCandleMovesRemaining(int candleMovesRemaining) {
        this.candleMovesRemaining = candleMovesRemaining;
        this.candleActive = true;
    }

    public void decrementCandleMoves() {
        if(candleMovesRemaining > 0) {
            candleMovesRemaining--;
        }

        if (candleMovesRemaining == 3) {
            System.out.println("The candle starts to dim...");
        }

        if (candleActive && candleMovesRemaining == 0) {
            System.out.println("The candle goes out...");
        }
    }

}
