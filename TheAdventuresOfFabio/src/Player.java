import java.util.HashMap;

/*
  Represents a game actor on the grid (Fabio or a bot).
  Tracks position, inventory, the item under the actor, and candle effect state.
 */
public class Player {
    // Current coordinates on the map grid
    private int x;
    private int y;

    // Counts of collected items, e.g. "Gold" -> 3, "Candle" -> 1
    private final HashMap<String, Integer> inventory = new HashMap<>();

    // Symbol stored on the tile underneath the player (e.g. 'E', 'G', 'C', or '.')
    public Character currentTileItem;

    // Number of moves for which the candle effect remains active
    public int candleMovesRemaining;

    // Whether the candle’s extended vision is currently active
    public boolean candleActive;

    // Character used to draw this player on the grid (e.g. 'P', 'Z', 'M')
    private final char symbol;

    public Player(int x, int y) {
        this(x, y, 'P');
    }

    public Player(int x, int y, char symbol) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /* Updates the player’s position on the grid. */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /* Adds one instance of the given item to the inventory (or increments its count). */
    public void addToInventory(String item) {
        inventory.put(item, inventory.getOrDefault(item, 0) + 1);
    }

    public HashMap<String, Integer> getInventory() {
        return inventory;
    }

    /* Returns the symbol that was on the current tile before the player stepped onto it. */
    public Character getCurrentTileItem() {
        return currentTileItem;
    }

    /* Records the symbol underneath the player’s current position. */
    public void setCurrentTileItem(Character currentTileItem) {
        this.currentTileItem = currentTileItem;
    }

    public int getCandleMovesRemaining() {
        return candleMovesRemaining;
    }

    /*
      Activates or refreshes the candle effect for the given number of moves.
      Also marks the candle as active so look commands can use the larger view.
     */
    public void setCandleMovesRemaining(int candleMovesRemaining) {
        this.candleMovesRemaining = candleMovesRemaining;
        this.candleActive = true;
    }

    /*
      Decrements remaining candle moves and prints messages as it starts to fade
      and when it finally expires.
     */
    public void decrementCandleMoves() {
        if (candleMovesRemaining > 0) {
            candleMovesRemaining--;
        }

        if (candleMovesRemaining == 3) {
            System.out.println("The candle starts to dim...");
        }

        if (candleActive && candleMovesRemaining == 0) {
            System.out.println("The candle goes out...");
            this.candleActive = false;
        }
    }
}
