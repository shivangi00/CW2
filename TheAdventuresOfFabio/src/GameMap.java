public class GameMap {
    /* This class executes functions related to the char[][]
    without allowing other classes access to manipulate the raw grid
    */
    private final int width;
    private final int height;
    private final char[][] grid;

    public GameMap(char[][] grid) {
        this.height = grid.length;
        this.width = grid[0].length;
        this.grid = grid;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    // check if the actor is withing the boundary of the map
    public boolean isInside(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    // get symbol at current position
    public char getSymbol(int x, int y) {
        return grid[y][x];
    }
    // update the symbol at current position
    public void setSymbol(int x, int y, char symbol) {
        grid[y][x] = symbol;
    }
    // check if the position is a wall or not
    public boolean isWalkable(int x, int y) {
        if (!isInside(x, y)) {
            return false;
        }
        char c = getSymbol(x, y);
        return c != '#';
    }
    // check if candle view is active or not
    public boolean isCandleView(boolean candleView) {
        if (candleView) {
            return true;
        }
        return false;
    }
    // get view based on the size of grid (5*5 for Look, 9*9 for candle)
    private char[][] getView(int cx, int cy, int size) {
        int radius = size / 2;
        char[][] view = new char[size][size];

        for (int vy = 0; vy < size; vy++) {
            for (int vx = 0; vx < size; vx++) {
                int mx = cx + (vx - radius);
                int my = cy + (vy - radius);
                if (isInside(mx, my)) {
                    view[vy][vx] = getSymbol(mx, my);
                } else {
                    view[vy][vx] = '#';
                }
            }
        }
        return view;
    }

    public char[][] getLookView(int cx, int cy) {
        int size = 5;
        return getView(cx, cy, size);
    }

    public char[][] getCandleView(int cx, int cy) {
        int size = 9;
        return getView(cx, cy, size);
    }
    // display the view requested
    public void printView(char[][] view) {
        int h = view.length;
        int w = view[0].length;
        int cy = h / 2;
        int cx = w / 2;

        for (int y = 0; y < h; y++) {
            StringBuilder sb = new StringBuilder();
            for (int x = 0; x < w; x++) {
                if (x == cx && y == cy) {
                    sb.append('P');
                } else {
                    sb.append(view[y][x]);
                }
            }
            System.out.println(sb.toString());
        }
    }
}
